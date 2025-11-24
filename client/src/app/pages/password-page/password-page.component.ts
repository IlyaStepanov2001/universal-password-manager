import {Component, OnInit} from '@angular/core';
import {IPassword} from '../../models/password';
import {ActivatedRoute, Router} from '@angular/router';
import {PasswordService} from '../../services/password.service';
import {NgForOf, NgIf} from '@angular/common';
import {PasswordComponent} from '../../components/password/password.component';
import {CreatePasswordComponent} from '../../components/create-password/create-password.component';
import {ModalComponent} from '../../components/modal/modal.component';
import {ModalService} from '../../services/modal.service';
import {FormsModule, ReactiveFormsModule} from '@angular/forms';
import {FilterWebsitesPipe} from '../../pipes/filter-websites.pipe';
import {FilterPasswordsPipe} from '../../pipes/filter-passwords.pipe';

@Component({
  selector: 'app-password-page',
  imports: [
    NgForOf,
    PasswordComponent,
    CreatePasswordComponent,
    ModalComponent,
    NgIf,
    ReactiveFormsModule,
    FormsModule,
    FilterWebsitesPipe,
    FilterPasswordsPipe
  ],
  templateUrl: './password-page.component.html',
  standalone: true,
  styleUrl: './password-page.component.scss'
})
export class PasswordPageComponent implements OnInit {
  passwords: IPassword[] = []

  constructor(
    private route: ActivatedRoute,
    public passwordService: PasswordService,
    public modalService: ModalService,
    private router: Router,

  ) {}

  ngOnInit() {
    this.passwordService.setWebsiteUrl(this.route.snapshot.paramMap.get('url') || '')
    this.passwordService.getPasswords(this.passwordService.getWebsiteUrl()).subscribe(() => {})
  }

  backToWebsites(): void {
    this.router.navigate(['universal-password-manager/passwords'])
  }
}
