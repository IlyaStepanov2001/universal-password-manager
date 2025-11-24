import {Component, Input, OnInit} from '@angular/core';
import {IWebsite} from '../../models/website';
import {CommonModule} from '@angular/common';
import {PasswordService} from '../../services/password.service';
import {Router} from '@angular/router';
import {FormsModule} from '@angular/forms';
import {FilterWebsitesPipe} from '../../pipes/filter-websites.pipe';
import {ModalService} from '../../services/modal.service';
import {CreatePasswordComponent} from '../create-password/create-password.component';
import {ModalComponent} from '../modal/modal.component';

@Component({
  selector: 'app-website',
  standalone: true,
  imports: [CommonModule, FormsModule, FilterWebsitesPipe, CreatePasswordComponent, ModalComponent],
  templateUrl: 'website.component.html',
  styleUrl: 'website.component.scss'
})

export class WebsiteComponent  {
  // websites: IWebsite[] = []
  // term = ''
  //
  // constructor(
  //   public passwordService: PasswordService,
  //   private router: Router,
  //   public modalService: ModalService
  // ) {}
  //
  // ngOnInit(): void {
  //   this.passwordService.getWebsites().subscribe(() => {
  //     // this.websites = websites
  //   })
  // }
  //
  // navigateToPasswords(url:string) {
  //   this.router.navigate(['universal-password-manager/passwords/', url])
  // }
}
