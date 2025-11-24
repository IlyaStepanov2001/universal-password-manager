import {Component, OnInit} from '@angular/core';
import {FormControl, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {ModalService} from '../../services/modal.service';
import {PasswordService} from '../../services/password.service';
import {IPassword} from '../../models/password';
import {NgIf} from '@angular/common';

@Component({
  selector: 'app-create-password',
  imports: [
    ReactiveFormsModule,
    NgIf
  ],
  templateUrl: './create-password.component.html',
  standalone: true,
  styleUrl: './create-password.component.scss'
})
export class CreatePasswordComponent implements OnInit {

  form = new FormGroup({
    url: new FormControl<string>('', Validators.required),
    login: new FormControl<string>('', Validators.required),
    password: new FormControl<string>('', Validators.required),
    note: new FormControl<string>('')
  })

  constructor(
    public modalService: ModalService,
    private passwordService: PasswordService
  ) {}

  ngOnInit(): void {
    if (this.modalService.isEdit) {
      const password = this.passwordService.getPasswordToEdit()
      this.form.patchValue({
        url: this.passwordService.getWebsiteUrl(),
        login: password.login,
        password: password.password,
        note: password.note
      })
    }
  }

  private submitAdd() {
    this.passwordService.addPassword({
        url: this.form.value.url as string,
        login: this.form.value.login as string,
        password: this.form.value.password as string,
        note: this.form.value.note as string
      }
    ).subscribe()
    this.modalService.close()
  }

  private submitEdit() {
    this.passwordService.editPassword(
      this.form.value.login as string,
      this.form.value.password as string,
      this.form.value.note as string
    ).subscribe(() => {})
  }

  public submit() {
    if (this.modalService.isEdit) {
      this.submitEdit()
      this.modalService.isEdit = false
    } else {
      this.submitAdd()
      this.modalService.isCreate = false
    }
  }

  private isPasswordExist(password: IPassword): boolean {
    const passwords = this.passwordService.getPasswordArray()
    return !!passwords.find(p => p.login === password.login);
  }
}
