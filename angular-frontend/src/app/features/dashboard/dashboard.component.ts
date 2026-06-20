import { Component, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatProgressBarModule } from '@angular/material/progress-bar';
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
    this.productSvc.getAll().subscribe({
      next: (data) => {
        this.products.set(data);
        this.buildStats(data);
        this.loading.set(false);
      },
      error: () => this.loading.set(false)
    });
  }

  private buildStats(data: Product[]) {
    const inStock    = data.filter(p => p.inStock).length;
    const totalValue = data.reduce((s, p) => s + p.price * p.quantity, 0);

    this.stats.set([
      { label: 'Total Productos', value: data.length,       icon: 'inventory_2',   color: '#5C35C5', bg: '#EDE9FE' },
      { label: 'En Stock',        value: inStock,            icon: 'check_circle',  color: '#38A169', bg: '#F0FFF4' },
      { label: 'Sin Stock',       value: data.length - inStock, icon: 'cancel',     color: '#E53E3E', bg: '#FFF5F5' },
      { label: 'Valor Total',     value: `S/ ${totalValue.toLocaleString('es-PE', {minimumFractionDigits:2})}`, icon: 'payments', color: '#D69E2E', bg: '#FFFFF0' },
    ]);
  }

  get recentProducts() {
    return this.products().slice(0, 5);
  }
}
