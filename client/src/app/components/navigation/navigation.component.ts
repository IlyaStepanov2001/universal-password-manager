import { Component } from '@angular/core';
import {Router, RouterLink, RouterLinkActive} from '@angular/router';
import {NgForOf, NgIf} from '@angular/common';
import {AuthService} from '../../services/auth.service';
import {PasswordService} from '../../services/password.service';

interface MenuItem {
  title: string
  link?: string
  icon?: string
  exact?: boolean
  action?: string
}

@Component({
  selector: 'app-navigation',
  imports: [
    RouterLink,
    RouterLinkActive,
    NgForOf,
    NgIf
  ],
  templateUrl: './navigation.component.html',
  standalone: true,
  styleUrl: './navigation.component.scss'
})

export class NavigationComponent {
  menuItems: MenuItem[] = [
    {
      title: 'Пароли',
      link: 'universal-password-manager/passwords',
      icon: 'assets/icons/passwords.png',
      exact: true
    },
    {
      title: 'Экспортировать Офлайн хранилище',
      action: 'download',
      icon: 'assets/icons/offline-vault.png'
    },
    {
      title: 'Настройки',
      link: 'universal-password-manager/settings',
      icon: 'assets/icons/settings.png'
    },
    {
      title: 'Выход',
      action: 'logout',
      icon: 'assets/icons/logout.png'
    }
  ];

  constructor(
    private authService: AuthService,
    private passwordService: PasswordService,
    private router: Router) {}

  handleAction(item: MenuItem) {
    if (item.action === 'logout') {
      this.authService.logout();
    }
    if (item.action === 'download') {
      this.passwordService.downloadOfflineVault()
    }
  }
}
