import { Component, inject, OnInit, PLATFORM_ID, AfterViewInit, ViewChild, ElementRef } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { RouterModule } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { ApplicationService } from '../../services/application.service';
import { NotificationService } from '../../services/notification.service';
import { User } from '../../models/user.model';
import { Application, ApplicationStatus } from '../../models/application.model';
import { Notification } from '../../models/notification.model';
import { Chart, ChartConfiguration, registerables } from 'chart.js';

Chart.register(...registerables);

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.scss']
})
export class DashboardComponent implements OnInit, AfterViewInit {
  private authService = inject(AuthService);
  private applicationService = inject(ApplicationService);
  private notificationService = inject(NotificationService);
  private platformId = inject(PLATFORM_ID);

  @ViewChild('statusChart') statusChartRef!: ElementRef<HTMLCanvasElement>;
  @ViewChild('trendChart') trendChartRef!: ElementRef<HTMLCanvasElement>;

  currentUser: User | null = null;
  applications: Application[] = [];
  notifications: Notification[] = [];
  loading = false;

  stats = {
    totalApplications: 0,
    pendingApplications: 0,
    approvedApplications: 0,
    rejectedApplications: 0,
    prevalidatedApplications: 0,
    completionRate: 0,
    averageProcessingTime: 0
  };

  recentActivity: Array<{icon: string, text: string, time: string, color: string}> = [];

  statusChart: Chart | null = null;
  trendChart: Chart | null = null;

  ngOnInit(): void {
    this.currentUser = this.authService.getCurrentUser();
    this.loadData();
  }

  ngAfterViewInit(): void {
    if (isPlatformBrowser(this.platformId)) {
      // Wait for data to load before creating charts
      setTimeout(() => this.createCharts(), 500);
    }
  }

  loadData(): void {
    this.loading = true;

    // Load applications
    this.applicationService.getAllApplications().subscribe({
      next: (response) => {
        if (response.success && response.data) {
          this.applications = response.data;
          this.calculateStats(response.data);
          this.generateRecentActivity(response.data.slice(0, 5));
          
          // Update charts after data is loaded
          if (isPlatformBrowser(this.platformId)) {
            setTimeout(() => this.createCharts(), 100);
          }
        }
        this.loading = false;
      },
      error: (err) => {
        console.error('Error loading applications:', err);
        this.loading = false;
      }
    });

    // Load notifications if user is available
    if (this.currentUser) {
      this.notificationService.getUserNotifications(this.currentUser.id).subscribe({
        next: (response) => {
          if (response.success && response.data) {
            this.notifications = response.data.slice(0, 5);
          }
        },
        error: (err) => {
          console.error('Error loading notifications:', err);
        }
      });
    }

    // Real-time updates every 30 seconds
    setInterval(() => this.refreshData(), 30000);
  }

  refreshData(): void {
    this.applicationService.getAllApplications().subscribe({
      next: (response) => {
        if (response.success && response.data) {
          this.applications = response.data;
          this.calculateStats(response.data);
          this.updateCharts();
        }
      }
    });
  }

  calculateStats(applications: Application[]): void {
    this.stats.totalApplications = applications.length;
    this.stats.pendingApplications = applications.filter(
      app => app.status === ApplicationStatus.DRAFT || app.status === ApplicationStatus.IN_REVIEW
    ).length;
    this.stats.approvedApplications = applications.filter(
      app => app.status === ApplicationStatus.APPROVED
    ).length;
    this.stats.rejectedApplications = applications.filter(
      app => app.status === ApplicationStatus.REJECTED
    ).length;
    this.stats.prevalidatedApplications = applications.filter(
      app => app.status === ApplicationStatus.PREVALIDATED
    ).length;

    // Completion rate
    if (this.stats.totalApplications > 0) {
      this.stats.completionRate = Math.round(
        ((this.stats.approvedApplications + this.stats.rejectedApplications) / this.stats.totalApplications) * 100
      );
    }

    // Average processing time (mock data for now)
    this.stats.averageProcessingTime = 48; // hours
  }

  generateRecentActivity(recentApps: Application[]): void {
    this.recentActivity = recentApps.map(app => {
      const statusConfig = this.getStatusConfig(app.status);
      return {
        icon: statusConfig.icon,
        text: `Candidature #${app.id} - ${statusConfig.label}`,
        time: this.getTimeAgo(app.updatedAt || app.createdAt),
        color: statusConfig.color
      };
    });
  }

  getStatusConfig(status: ApplicationStatus): {icon: string, label: string, color: string} {
    const configs: Record<ApplicationStatus, {icon: string, label: string, color: string}> = {
      [ApplicationStatus.DRAFT]: { icon: '📝', label: 'Brouillon', color: 'text-gray-600' },
      [ApplicationStatus.PREVALIDATED]: { icon: '⏳', label: 'Pré-validée', color: 'text-blue-600' },
      [ApplicationStatus.IN_REVIEW]: { icon: '🔍', label: 'En révision', color: 'text-yellow-600' },
      [ApplicationStatus.APPROVED]: { icon: '✅', label: 'Approuvée', color: 'text-green-600' },
      [ApplicationStatus.REJECTED]: { icon: '❌', label: 'Rejetée', color: 'text-red-600' }
    };
    return configs[status];
  }

  getTimeAgo(dateString: string | undefined): string {
    if (!dateString) return 'Récemment';
    
    const date = new Date(dateString);
    const now = new Date();
    const diffMs = now.getTime() - date.getTime();
    const diffMins = Math.floor(diffMs / 60000);
    const diffHours = Math.floor(diffMs / 3600000);
    const diffDays = Math.floor(diffMs / 86400000);

    if (diffMins < 1) return 'À l\'instant';
    if (diffMins < 60) return `Il y a ${diffMins} min`;
    if (diffHours < 24) return `Il y a ${diffHours}h`;
    return `Il y a ${diffDays}j`;
  }

  createCharts(): void {
    this.createStatusChart();
    this.createTrendChart();
  }

  createStatusChart(): void {
    if (!this.statusChartRef) return;

    const ctx = this.statusChartRef.nativeElement.getContext('2d');
    if (!ctx) return;

    // Destroy existing chart
    if (this.statusChart) {
      this.statusChart.destroy();
    }

    const config: ChartConfiguration = {
      type: 'doughnut',
      data: {
        labels: ['Brouillon', 'Pré-validée', 'En révision', 'Approuvée', 'Rejetée'],
        datasets: [{
          data: [
            this.applications.filter(a => a.status === ApplicationStatus.DRAFT).length,
            this.stats.prevalidatedApplications,
            this.applications.filter(a => a.status === ApplicationStatus.IN_REVIEW).length,
            this.stats.approvedApplications,
            this.stats.rejectedApplications
          ],
          backgroundColor: [
            '#9CA3AF', // Gray
            '#3B82F6', // Blue
            '#F59E0B', // Yellow
            '#10B981', // Green
            '#EF4444'  // Red
          ],
          borderWidth: 2,
          borderColor: '#ffffff'
        }]
      },
      options: {
        responsive: true,
        maintainAspectRatio: false,
        plugins: {
          legend: {
            position: 'bottom',
            labels: {
              padding: 15,
              font: { size: 12 }
            }
          },
          tooltip: {
            callbacks: {
              label: (context: any) => {
                const label = context.label || '';
                const value = context.parsed;
                const total = (context.dataset.data as number[]).reduce((a, b) => a + b, 0);
                const percentage = total > 0 ? Math.round((value / total) * 100) : 0;
                return `${label}: ${value} (${percentage}%)`;
              }
            }
          }
        }
      }
    };

    this.statusChart = new Chart(ctx, config);
  }

  createTrendChart(): void {
    if (!this.trendChartRef) return;

    const ctx = this.trendChartRef.nativeElement.getContext('2d');
    if (!ctx) return;

    // Destroy existing chart
    if (this.trendChart) {
      this.trendChart.destroy();
    }

    // Mock trend data (last 7 days)
    const labels = ['Lun', 'Mar', 'Mer', 'Jeu', 'Ven', 'Sam', 'Dim'];
    const submittedData = [5, 8, 12, 15, 10, 7, 14];
    const approvedData = [3, 5, 8, 10, 7, 5, 9];

    const config: ChartConfiguration = {
      type: 'line',
      data: {
        labels,
        datasets: [
          {
            label: 'Soumises',
            data: submittedData,
            borderColor: '#3B82F6',
            backgroundColor: 'rgba(59, 130, 246, 0.1)',
            tension: 0.4,
            fill: true
          },
          {
            label: 'Approuvées',
            data: approvedData,
            borderColor: '#10B981',
            backgroundColor: 'rgba(16, 185, 129, 0.1)',
            tension: 0.4,
            fill: true
          }
        ]
      },
      options: {
        responsive: true,
        maintainAspectRatio: false,
        plugins: {
          legend: {
            position: 'top',
          }
        },
        scales: {
          y: {
            beginAtZero: true,
            ticks: {
              stepSize: 5
            }
          }
        }
      }
    };

    this.trendChart = new Chart(ctx, config);
  }

  updateCharts(): void {
    if (this.statusChart) {
      this.statusChart.data.datasets[0].data = [
        this.applications.filter(a => a.status === ApplicationStatus.DRAFT).length,
        this.stats.prevalidatedApplications,
        this.applications.filter(a => a.status === ApplicationStatus.IN_REVIEW).length,
        this.stats.approvedApplications,
        this.stats.rejectedApplications
      ];
      this.statusChart.update();
    }
  }

  getStatusBadgeClass(status: ApplicationStatus): string {
    const classes: Record<ApplicationStatus, string> = {
      [ApplicationStatus.DRAFT]: 'badge-secondary',
      [ApplicationStatus.PREVALIDATED]: 'badge-info',
      [ApplicationStatus.IN_REVIEW]: 'badge-warning',
      [ApplicationStatus.APPROVED]: 'badge-success',
      [ApplicationStatus.REJECTED]: 'badge-danger'
    };
    return classes[status];
  }

  getStatusLabel(status: ApplicationStatus): string {
    const labels: Record<ApplicationStatus, string> = {
      [ApplicationStatus.DRAFT]: 'Brouillon',
      [ApplicationStatus.PREVALIDATED]: 'Pré-validée',
      [ApplicationStatus.IN_REVIEW]: 'En révision',
      [ApplicationStatus.APPROVED]: 'Approuvée',
      [ApplicationStatus.REJECTED]: 'Rejetée'
    };
    return labels[status];
  }
}

