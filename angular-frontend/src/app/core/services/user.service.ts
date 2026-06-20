import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';
import { AppUser, ChangeUserRoleRequest, ChangeUserStatusRequest } from '../models/user.model';

@Injectable({ providedIn: 'root' })
export class UserService {
  private http = inject(HttpClient);
  private base = `${environment.apiUrl}/api/users`;

  getAll()                                          { return this.http.get<AppUser[]>(this.base); }
  getMe()                                           { return this.http.get<AppUser>(`${this.base}/me`); }
  getById(id: number)                               { return this.http.get<AppUser>(`${this.base}/${id}`); }
  changeRole(id: number, req: ChangeUserRoleRequest)    { return this.http.put<AppUser>(`${this.base}/${id}/role`, req); }
  toggleStatus(id: number, req: ChangeUserStatusRequest){ return this.http.put<AppUser>(`${this.base}/${id}/status`, req); }
  delete(id: number)                                { return this.http.delete<void>(`${this.base}/${id}`); }
}
