import { Component, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatProgressBarModule } from '@angular/material/progress-bar';
import { UserService } from '../../core/services/user.service';
import { AppUser } from '../../core/models/user.model';

@Component({
  selector: 'app-profile',
  standalone: true,
  imports: [CommonModule, MatIconModule, MatButtonModule, MatProgressBarModule],
  templateUrl: './profile.component.html',
  styleUrls: ['./profile.component.scss']
})
export class ProfileComponent implements OnInit {
  private userSvc = inject(UserService);

  user    = signal<AppUser | null>(null);
  loading = signal(true);

  ngOnInit() {
    this.userSvc.getMe().subscribe({
      next: data => { this.user.set(data); this.loading.set(false); },
      error: () => this.loading.set(false)
    });
  }
}
