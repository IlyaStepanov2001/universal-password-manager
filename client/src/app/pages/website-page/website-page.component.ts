import {Component, OnInit} from '@angular/core';
import {IWebsite} from '../../models/website';
import {PasswordService} from '../../services/password.service';
import {Router} from '@angular/router';
import {ModalService} from '../../services/modal.service';
import {CreatePasswordComponent} from '../../components/create-password/create-password.component';
import {ModalComponent} from '../../components/modal/modal.component';
import {FormsModule} from '@angular/forms';
import {FilterWebsitesPipe} from '../../pipes/filter-websites.pipe';
import {AsyncPipe, NgForOf, NgIf} from '@angular/common';

@Component({
  selector: 'app-website-page',
  imports: [
    CreatePasswordComponent,
    ModalComponent,
    FormsModule,
    FilterWebsitesPipe,
    AsyncPipe,
    NgForOf,
    NgIf
  ],
  templateUrl: './website-page.component.html',
  standalone: true,
  styleUrl: './website-page.component.scss'
})
export class WebsitePageComponent implements OnInit {

  constructor(
    public passwordService: PasswordService,
    private router: Router,
    public modalService: ModalService
  ) {}

  ngOnInit(): void {
    this.passwordService.getWebsites().subscribe(() => {})
  }

  navigateToPasswords(url:string) {
    this.router.navigate(['universal-password-manager/passwords/', url])
  }
}
