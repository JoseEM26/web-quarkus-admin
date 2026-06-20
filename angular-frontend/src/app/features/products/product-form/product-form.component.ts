import { Component, Inject, inject, signal, OnInit } from '@angular/core';
import { FormBuilder, Validators, ReactiveFormsModule } from '@angular/forms';
import { MAT_DIALOG_DATA, MatDialogModule, MatDialogRef } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { CommonModule } from '@angular/common';
import { ProductService } from '../../../core/services/product.service';
import { Product } from '../../../core/models/product.model';

@Component({
  selector: 'app-product-form-dialog',
  standalone: true,
  imports: [
    CommonModule, ReactiveFormsModule, MatDialogModule,
    MatFormFieldModule, MatInputModule, MatButtonModule,
    MatIconModule, MatProgressSpinnerModule, MatSnackBarModule
  ],
  templateUrl: './product-form.component.html',
  styleUrls: ['./product-form.component.scss']
})
export class ProductFormDialogComponent implements OnInit {
  private fb      = inject(FormBuilder);
  private svc     = inject(ProductService);
  private snack   = inject(MatSnackBar);
  private dialogRef = inject(MatDialogRef<ProductFormDialogComponent>);

  @Inject(MAT_DIALOG_DATA) data: Product | null = inject(MAT_DIALOG_DATA);

  loading = signal(false);
  isEdit  = signal(false);

  form = this.fb.group({
    name:        ['', [Validators.required, Validators.minLength(2), Validators.maxLength(100)]],
    description: ['', Validators.maxLength(500)],
    price:       [null as number | null, [Validators.required, Validators.min(0.01)]],
    quantity:    [0, [Validators.required, Validators.min(0)]]
  });

  ngOnInit() {
    if (this.data) {
      this.isEdit.set(true);
      this.form.patchValue({
        name:        this.data.name,
        description: this.data.description,
        price:       this.data.price,
        quantity:    this.data.quantity
      });
    }
  }

  submit() {
    if (this.form.invalid) return;
    this.loading.set(true);

    const body = {
      name:        this.form.value.name!,
      description: this.form.value.description || '',
      price:       this.form.value.price!,
      quantity:    this.form.value.quantity!
    };

    const req$ = this.isEdit()
      ? this.svc.update(this.data!.id, body)
      : this.svc.create(body);

    req$.subscribe({
      next: () => {
        this.snack.open(
          this.isEdit() ? 'Producto actualizado' : 'Producto creado',
          '', { duration: 3000 }
        );
        this.dialogRef.close(true);
      },
      error: (e: Error) => {
        this.snack.open(e.message, 'Cerrar', { duration: 4000 });
        this.loading.set(false);
      }
    });
  }
}
