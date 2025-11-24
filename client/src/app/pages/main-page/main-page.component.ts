import { Component } from '@angular/core';
import {NavigationComponent} from '../../components/navigation/navigation.component';
import {RouterOutlet} from '@angular/router';
import {FormsModule, ReactiveFormsModule} from '@angular/forms';
import {PasswordService} from '../../services/password.service';

@Component({
  selector: 'app-main-page',
  imports: [NavigationComponent, RouterOutlet, ReactiveFormsModule, FormsModule],
  templateUrl: './main-page.component.html',
  standalone: true,
  styleUrl: './main-page.component.scss'
})
export class MainPageComponent {
  constructor(
    public passwordService: PasswordService
  ) {
  }

}
