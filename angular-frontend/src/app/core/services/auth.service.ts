import { Injectable, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { tap } from 'rxjs/operators';
import { environment } from '../../../environments/environment';
import { AuthResponse, LoginRequest, RegisterRequest, UserInfo } from '../models/auth.model';
import { StorageService } from './storage.service';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private http    = inject(HttpClient);
  private router  = inject(Router);
  private storage = inject(StorageService);

  private readonly base = `${environment.apiUrl}/api/auth`;

  currentUser = signal<UserInfo | null>(this.storage.getUser());

  login(req: LoginRequest) {
    return this.http.post<AuthResponse>(`${this.base}/login`, req).pipe(
      tap(res => {
        this.storage.setToken(res.accessToken);
        this.storage.setUser(res.user);
        this.currentUser.set(res.user);
      })
    );
  }

  register(req: RegisterRequest) {
    return this.http.post<AuthResponse>(`${this.base}/register`, req).pipe(
      tap(res => {
        this.storage.setToken(res.accessToken);
        this.storage.setUser(res.user);
        this.currentUser.set(res.user);
      })
    );
  }

  logout(): void {
    this.storage.clear();
    this.currentUser.set(null);
    this.router.navigate(['/auth/login']);
  }

  isLoggedIn(): boolean { return this.storage.isLoggedIn(); }
  isAdmin(): boolean    { return this.storage.isAdmin(); }
}
