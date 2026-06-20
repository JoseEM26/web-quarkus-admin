import { Component, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatTableModule } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { MatProgressBarModule } from '@angular/material/progress-bar';
import { MatChipsModule } from '@angular/material/chips';
import { MatTooltipModule } from '@angular/material/tooltip';
import { MatMenuModule } from '@angular/material/menu';
import { MatDividerModule } from '@angular/material/divider';
import { UserService } from '../../../core/services/user.service';
import { AppUser } from '../../../core/models/user.model';

@Component({
  selector: 'app-users-list',
  standalone: true,
  imports: [
    CommonModule,
    MatTableModule, MatButtonModule, MatIconModule,
    MatSnackBarModule, MatProgressBarModule, MatChipsModule,
    MatTooltipModule, MatMenuModule, MatDividerModule
  ],
  templateUrl: './users-list.component.html',
  styleUrls: ['./users-list.component.scss']
})
export class UsersListComponent implements OnInit {
  private svc   = inject(UserService);
  private snack = inject(MatSnackBar);

  users   = signal<AppUser[]>([]);
  loading = signal(true);

  columns = ['id', 'username', 'email', 'role', 'status', 'createdAt', 'actions'];

  ngOnInit() { this.load(); }

  load() {
    this.loading.set(true);
    this.svc.getAll().subscribe({
      next: data => { this.users.set(data); this.loading.set(false); },
      error: () => this.loading.set(false)
    });
  }

  toggleRole(user: AppUser) {
    const newRole = user.role === 'ADMIN' ? 'USER' : 'ADMIN';
    this.svc.changeRole(user.id, { role: newRole }).subscribe({
      next: updated => {
        this.users.update(list => list.map(u => u.id === updated.id ? updated : u));
        this.snack.open(`Rol cambiado a ${newRole}`, '', { duration: 3000 });
      },
      error: (e: Error) => this.snack.open(e.message, 'Cerrar', { duration: 4000 })
    });
  }

  toggleStatus(user: AppUser) {
    this.svc.toggleStatus(user.id, { active: !user.active }).subscribe({
      next: updated => {
        this.users.update(list => list.map(u => u.id === updated.id ? updated : u));
        this.snack.open(updated.active ? 'Usuario activado' : 'Usuario desactivado', '', { duration: 3000 });
      },
      error: (e: Error) => this.snack.open(e.message, 'Cerrar', { duration: 4000 })
    });
  }

  delete(user: AppUser) {
    if (!confirm(`¿Eliminar al usuario "${user.username}"? Esta acción no se puede deshacer.`)) return;
    this.svc.delete(user.id).subscribe({
      next: () => {
        this.users.update(list => list.filter(u => u.id !== user.id));
        this.snack.open('Usuario eliminado', '', { duration: 3000 });
      },
      error: (e: Error) => this.snack.open(e.message, 'Cerrar', { duration: 4000 })
    });
  }
}
