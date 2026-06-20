export interface AppUser {
  id: number;
  username: string;
  email: string;
  role: 'USER' | 'ADMIN';
  active: boolean;
  createdAt: string;
}

export interface ChangeUserRoleRequest {
  role: 'USER' | 'ADMIN';
}

export interface ChangeUserStatusRequest {
  active: boolean;
}
