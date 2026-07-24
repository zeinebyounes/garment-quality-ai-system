import { Component, OnInit } from '@angular/core';
import { Router, RouterModule } from '@angular/router';
import { QualityService } from '../../services/quality';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css'
})
export class DashboardComponent implements OnInit {
  historyData: any[] = [];
  stats = { total: 0, accepted: 0, rejected: 0 };
  loading = true;

  constructor(private qualityService: QualityService, private router: Router) {}

  ngOnInit(): void {
    this.loadHistory();
  }

  loadHistory() {
    this.qualityService.getHistory().subscribe({
      next: (data: any[]) => {
        this.historyData = data;
        this.calculateStats();
        this.loading = false;
      },
      error: (err: any) => {
        console.error("Erreur lors du chargement de l'historique", err);
        // Simulation de données ken backend mezel m7abess bch l-interface dima tekhdem
        this.historyData = [
          { id: 1, date: '2026-07-08', targetSize: 'M', waist: 40.2, length: 102.1, status: 'ACCEPTED', imageUrl: 'assets/jeans1.jpg' },
          { id: 2, date: '2026-07-08', targetSize: 'L', waist: 44.5, length: 101.0, status: 'REJECTED', imageUrl: 'assets/jeans2.jpg' }
        ];
        this.calculateStats();
        this.loading = false;
      }
    });
  }

  calculateStats() {
    this.stats.total = this.historyData.length;
    this.stats.accepted = this.historyData.filter(item => item.status === 'ACCEPTED').length;
    this.stats.rejected = this.historyData.filter(item => item.status === 'REJECTED').length;
  }

  logout() {
    localStorage.clear();
    this.router.navigate(['/login']);
  }
}