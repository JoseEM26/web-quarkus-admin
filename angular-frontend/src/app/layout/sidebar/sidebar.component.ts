import { Component, Input, inject } from '@angular/core';
import { RouterLink, RouterLinkActive } from '@angular/router';
import { CommonModule } from '@angular/common';
import { MatIconModule } from '@angular/material/icon';
import { MatRippleModule } from '@angular/material/core';
import { AuthService } from '../../core/services/auth.service';

interface NavItem {
  label: string;
  icon: string;
  route: string;
  adminOnly?: boolean;
}

@Component({
  selector: 'app-sidebar',
  standalone: true,
  imports: [CommonModule, RouterLink, RouterLinkActive, MatIconModule, MatRippleModule],
  templateUrl: './sidebar.component.html',
  styleUrls: ['./sidebar.component.scss']
})
export class SidebarComponent {
  @Input() open = true;

  auth = inject(AuthService);

  navItems: NavItem[] = [
    { label: 'Dashboard',  icon: 'dashboard',   route: '/dashboard' },
    { label: 'Productos',  icon: 'inventory_2', route: '/products'  },
    { label: 'Usuarios',   icon: 'group',       route: '/users', adminOnly: true },
    { label: 'Mi Perfil',  icon: 'account_circle', route: '/profile' },
  ];

  get visibleItems() {
    return this.navItems.filter(i => !i.adminOnly || this.auth.isAdmin());
  }
}
