import {Component, OnInit} from '@angular/core';
import { RouterOutlet } from '@angular/router';
import {PasswordComponent} from './components/password/password.component';
import {WebsiteComponent} from './components/website/website.component';
import {AsyncPipe, NgFor, NgIf} from '@angular/common';
import {ModalComponent} from './components/modal/modal.component';
import {CreatePasswordComponent} from './components/create-password/create-password.component';
import {ModalService} from './services/modal.service';
import {NavigationComponent} from './components/navigation/navigation.component';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, PasswordComponent, WebsiteComponent, NgFor, ModalComponent, CreatePasswordComponent, AsyncPipe, NgIf, NavigationComponent],
  templateUrl: './app.component.html',
  standalone: true,
  styleUrl: './app.component.scss'
})
export class AppComponent {

}
