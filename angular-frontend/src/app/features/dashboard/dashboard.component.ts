import { Component, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatProgressBarModule } from '@angular/material/progress-bar';
import { forkJoin } from 'rxjs';
import { ProductService } from '../../core/services/product.service';
import { AuthService } from '../../core/services/auth.service';
import { Product } from '../../core/models/product.model';

interface StatCard {
  label: string;
  value: string | number;
  icon: string;
  color: string;
  bg: string;
}

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterLink, MatIconModule, MatButtonModule, MatProgressBarModule],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.scss']
})
export class DashboardComponent implements OnInit {
  private productSvc = inject(ProductService);
  auth               = inject(AuthService);

  products  = signal<Product[]>([]);
  loading   = signal(true);
  stats     = signal<StatCard[]>([]);

  ngOnInit() {
    forkJoin({
      products: this.productSvc.getAll(),
      stats:    this.productSvc.getStats()
    }).subscribe({
      next: ({ products, stats }) => {
        this.products.set(products);
        this.stats.set([
          { label: 'Total Productos', value: stats.total,    icon: 'inventory_2',  color: '#5C35C5', bg: '#EDE9FE' },
          { label: 'En Stock',        value: stats.inStock,  icon: 'check_circle', color: '#38A169', bg: '#F0FFF4' },
          { label: 'Sin Stock',       value: stats.outOfStock, icon: 'cancel',     color: '#E53E3E', bg: '#FFF5F5' },
          {
            label: 'Valor Total',
            value: `S/ ${stats.totalValue.toLocaleString('es-PE', { minimumFractionDigits: 2 })}`,
            icon: 'payments', color: '#D69E2E', bg: '#FFFFF0'
          },
        ]);
        this.loading.set(false);
      },
      error: () => this.loading.set(false)
    });
  }

  get recentProducts() {
    return this.products().slice(0, 5);
  }
}
