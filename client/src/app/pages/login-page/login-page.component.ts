import { Component } from '@angular/core';
import {FormBuilder, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {AuthService} from '../../services/auth.service';
import {NgIf} from '@angular/common';

@Component({
  selector: 'app-login-page',
  imports: [
    ReactiveFormsModule,
    NgIf
  ],
  templateUrl: './login-page.component.html',
  standalone: true,
  styleUrl: './login-page.component.scss'
})
export class LoginPageComponent {
  isLogin: boolean = true;
  loginForm: FormGroup;
  registerForm: FormGroup;
  loginError: string | null = null;

  constructor(private fb: FormBuilder, private authService: AuthService) {
    this.loginForm = this.fb.group({
      username: ['', [Validators.required, Validators.minLength(6)]],
      password: ['', [Validators.required, Validators.minLength(8)]]
    });

    this.registerForm = this.fb.group({
      username: ['', [Validators.required, Validators.minLength(6)]],
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.minLength(8)]],
      confirmPassword: ['', [Validators.required, Validators.minLength(8)]]
    }, {
      validator: this.passwordMatchValidator
    });
  }

  onLogin() {
    if (this.loginForm.valid) {
      console.log('Авторизация...', this.loginForm.value);
      const credentials = this.loginForm.value;
      this.authService.signin(credentials).subscribe(
        (response) => {
          console.log('Авторизация прошла успешно', response);
        },
        (error) => {
          console.error('Ошибка авторизации', error);
          if (error.status === 404 || error.status === 401) {
            this.loginError = 'Неверный логин или пароль';
          } else {
            this.loginError = 'Произошла непредвиденная ошибка. Пожалуйста, повторите попытку позже.';
          }
        }
      );
    }
  }

  onRegister() {
    if (this.registerForm.valid) {
      console.log('Регистрация', this.registerForm.value);
      const credentials = this.registerForm.value;

      this.authService.signup(credentials).subscribe({
        next: (response) => {
          console.log('Регистрация успешна', response);

          // Добавляем небольшую задержку перед входом (опционально)
          setTimeout(() => {
            const username = credentials.username
            const password = credentials.password
            this.authService.signin({username, password}).subscribe({
              next: (signinResponse) => {
                console.log('Авторизация успешна', signinResponse);
                // Здесь можно добавить перенаправление пользователя
                // this.router.navigate(['/dashboard']);
              },
              error: (signinError) => {
                console.error('Ошибка авторизации', signinError);
                // Можно показать сообщение пользователю
              }
            });
          }, 300); // Задержка 300мс
        },
        error: (error) => {
          console.error('Ошибка регистрации', error);
          // Можно показать сообщение пользователю
        }
      });
    }
  }

  private passwordMatchValidator(group: FormGroup) {
    const password = group.get('password')?.value;
    const confirmPassword = group.get('confirmPassword')?.value;
    return password === confirmPassword ? null : { mismatch: true };
  }
}
