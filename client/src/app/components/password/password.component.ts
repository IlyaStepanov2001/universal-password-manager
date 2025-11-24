import {Component, Input, OnInit} from '@angular/core';
import {IWebsite} from '../../models/website';
import {IPassword} from '../../models/password';
import {ActivatedRoute} from '@angular/router';
import {PasswordService} from '../../services/password.service';
import {CommonModule} from '@angular/common';
import {ModalService} from '../../services/modal.service';

@Component({
  selector: 'app-password',
  standalone: true,
  imports: [CommonModule],
  templateUrl: 'password.component.html',
  styleUrl: 'password.component.scss'
})
export class PasswordComponent {
  @Input() password: IPassword
  showPassword = false;

  constructor(
    public passwordService: PasswordService,
    public modalService: ModalService
  ) {}

  editBtnClick(password: IPassword) {
    this.passwordService.setPasswordToEdit(password)
    this.modalService.isEdit = true
  }

  deleteBtnClick(password: IPassword) {
    this.passwordService.deletePassword(password)
  }

  togglePassword() {
    this.showPassword = !this.showPassword;
  }
}


