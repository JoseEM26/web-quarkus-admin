import { Component, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';
import { MatTableModule } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatDialogModule, MatDialog } from '@angular/material/dialog';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { MatProgressBarModule } from '@angular/material/progress-bar';
import { MatChipsModule } from '@angular/material/chips';
import { MatTooltipModule } from '@angular/material/tooltip';
import { MatMenuModule } from '@angular/material/menu';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { ProductService } from '../../../core/services/product.service';
import { AuthService } from '../../../core/services/auth.service';
import { Product } from '../../../core/models/product.model';
import { ProductFormDialogComponent } from '../product-form/product-form.component';

@Component({
  selector: 'app-product-list',
  standalone: true,
  imports: [
    CommonModule, ReactiveFormsModule,
    MatTableModule, MatButtonModule, MatIconModule, MatDialogModule,
    MatSnackBarModule, MatProgressBarModule, MatChipsModule,
    MatTooltipModule, MatMenuModule, MatFormFieldModule, MatInputModule, MatSelectModule
  ],
  templateUrl: './product-list.component.html',
  styleUrls: ['./product-list.component.scss']
})
export class ProductListComponent implements OnInit {
  private svc    = inject(ProductService);
  private dialog = inject(MatDialog);
  private snack  = inject(MatSnackBar);
  auth           = inject(AuthService);

  products    = signal<Product[]>([]);
  filtered    = signal<Product[]>([]);
  loading     = signal(true);
  search      = signal('');

  columns = ['name', 'price', 'quantity', 'status', 'createdBy', 'actions'];

  ngOnInit() { this.load(); }

  load() {
    this.loading.set(true);
    this.svc.getAll().subscribe({
      next: data => { this.products.set(data); this.applyFilter(); this.loading.set(false); },
      error: () => this.loading.set(false)
    });
  }

  applyFilter() {
    const q = this.search().toLowerCase();
    this.filtered.set(
      q ? this.products().filter(p =>
        p.name.toLowerCase().includes(q) ||
        p.description?.toLowerCase().includes(q) ||
        p.createdBy.toLowerCase().includes(q)
      ) : this.products()
    );
  }

  onSearch(value: string) { this.search.set(value); this.applyFilter(); }

  openCreate() {
    this.dialog.open(ProductFormDialogComponent, { width: '500px', data: null })
      .afterClosed().subscribe(r => { if (r) this.load(); });
  }

  openEdit(product: Product) {
    this.dialog.open(ProductFormDialogComponent, { width: '500px', data: product })
      .afterClosed().subscribe(r => { if (r) this.load(); });
  }

  delete(product: Product) {
    if (!confirm(`¿Eliminar "${product.name}"?`)) return;
    this.svc.delete(product.id).subscribe({
      next: () => {
        this.snack.open('Producto eliminado', '', { duration: 3000 });
        this.load();
      },
      error: (e: Error) => this.snack.open(e.message, 'Cerrar', { duration: 4000 })
    });
  }

  get totalValue() {
    return this.products().reduce((s, p) => s + p.price * p.quantity, 0);
  }
}
