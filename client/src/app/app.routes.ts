import { Routes } from '@angular/router';
import {WebsitePageComponent} from './pages/website-page/website-page.component';
import {PasswordPageComponent} from './pages/password-page/password-page.component';
import {SettingsPageComponent} from './pages/settings-page/settings-page.component';
import {LoginPageComponent} from './pages/login-page/login-page.component';
import {MainPageComponent} from './pages/main-page/main-page.component';
import {authGuard} from './auth/auth.guard';

export const routes: Routes = [
  { path: 'universal-password-manager/login', component: LoginPageComponent},
  { path: '',
    component: MainPageComponent,
    children: [
      { path: 'universal-password-manager/passwords', component: WebsitePageComponent, canActivate: [authGuard]  },
      { path: 'universal-password-manager/settings', component: SettingsPageComponent, canActivate: [authGuard]  },
      { path: 'universal-password-manager/passwords/:url', component: PasswordPageComponent, canActivate: [authGuard]  }
    ],
    canActivate: [authGuard]
  },
  { path: '', redirectTo: 'universal-password-manager/login', pathMatch: 'full' }
]
