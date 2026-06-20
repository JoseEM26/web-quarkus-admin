import { Injectable } from '@angular/core';
import { UserInfo } from '../models/auth.model';

const TOKEN_KEY = 'qk_token';
const USER_KEY  = 'qk_user';

@Injectable({ providedIn: 'root' })
export class StorageService {
  getToken(): string | null      { return localStorage.getItem(TOKEN_KEY); }
  setToken(token: string): void  { localStorage.setItem(TOKEN_KEY, token); }
  removeToken(): void            { localStorage.removeItem(TOKEN_KEY); }

  getUser(): UserInfo | null {
    const raw = localStorage.getItem(USER_KEY);
    return raw ? JSON.parse(raw) : null;
  }
  setUser(user: UserInfo): void  { localStorage.setItem(USER_KEY, JSON.stringify(user)); }
  removeUser(): void             { localStorage.removeItem(USER_KEY); }

  clear(): void { this.removeToken(); this.removeUser(); }

  isLoggedIn(): boolean { return !!this.getToken(); }
  isAdmin(): boolean    { return this.getUser()?.role === 'ADMIN'; }
}
