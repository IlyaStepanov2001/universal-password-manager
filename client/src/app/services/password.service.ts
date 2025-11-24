import {Injectable} from '@angular/core';
import {HttpClient, HttpHeaders} from '@angular/common/http';
import {Observable, tap} from 'rxjs';
import {IWebsite} from '../models/website';
import {IPassword} from '../models/password';
import {Router} from '@angular/router';
import {AuthService} from './auth.service';

@Injectable({
  providedIn:'root'
})
export class PasswordService {

  private apiUrl = 'http://localhost:8080/universal-password-manager';
  private passwordToEdit: IPassword
  websites: IWebsite[] = []
  passwords: IPassword[] = []
  termForSearch = ''
  private websiteUrl: string = ''

  constructor(
    private authService: AuthService,
    private http: HttpClient,
    private router: Router
  ) {}

  getWebsites(): Observable<IWebsite[]> {
    return this.http.get<IWebsite[]>(`${this.apiUrl}/passwords`, {
      headers: this.authService.getAuthHeaders()
    }).pipe(
      tap(websites => this.websites = websites)
    )
  }

  getPasswords(url: string): Observable<IPassword[]> {
    return this.http.get<IPassword[]>(`${this.apiUrl}/passwords/${url}`, {
      headers: this.authService.getAuthHeaders()
    }).pipe(
      tap(passwords => this.passwords = passwords)
    )
  }

  addPassword(password: {url: string, login: string, password: string, note: string}): Observable<IWebsite> {
    return this.http.post<IWebsite>(`${this.apiUrl}/passwords`, password, {
      headers: this.authService.getAuthHeaders()
    }).pipe(
      tap(
        website => {
          if (!this.websites.find(w => w.url === website.url)) {
            this.websites.push(website)
          }
        }
      )
    )
  }

  deletePassword(password: IPassword): void {
    const index = this.passwords.indexOf(password)
    this.passwords.splice(index, 1)
    this.http.delete(`${this.apiUrl}/passwords/${password.id}`, {
      headers: this.authService.getAuthHeaders()
    }).subscribe({
      next: (response) => {
        console.log("Пароль удалён:", response);
        if (this.passwords.length === 0) {
          this.router.navigate(['universal-password-manager/passwords'])
          this.getWebsites()
        }
      },
      error: (error) => {
        console.error("Ошибка при удалении пароля:", error);
      }
    })
  }

  editPassword(login: string, password: string, note: string): Observable<IPassword> {
    const index = this.passwords.findIndex(p => p.login === this.passwordToEdit.login)

    this.passwordToEdit.login = login
    this.passwordToEdit.password = password
    this.passwordToEdit.note = note

    this.passwords[index] = this.passwordToEdit

    return this.http.put<IPassword>(`${this.apiUrl}/passwords`, this.passwordToEdit, {
      headers: this.authService.getAuthHeaders()
    })
  }

  downloadOfflineVault(): void {
    const masterPassword = window.prompt('Введите мастер-пароль для экспорта:');
    if (!masterPassword) {
      return
    }
    if (masterPassword.length < 8) {
      alert('Пароль должен иметь не менее 8 символов')
      return
    }

    const headers = this.authService.getAuthHeaders();
    const body = { password: masterPassword }

    this.http.post(`${this.apiUrl}/offline-vault`, body, {
      headers: headers,
      responseType: 'text'
    }).subscribe(html => {
      const blob = new Blob([html], { type: 'text/html' })
      const url = window.URL.createObjectURL(blob)
      const a = document.createElement('a')
      a.href = url
      a.download = 'offline-vault.html'
      a.click()
      window.URL.revokeObjectURL(url)
    }, error => {
      console.error('Ошибка при экспорте офлайн-хранилища:', error)
      alert('Ошибка при экспорте. Возможно, введён неверный пароль.')
    })
  }

  setPasswordToEdit(password: IPassword): void {
    this.passwordToEdit = password
  }

  getPasswordToEdit(): IPassword {
    return this.passwordToEdit
  }

  setWebsiteUrl(websiteUrl: string): void {
    this.websiteUrl = websiteUrl
  }

  getWebsiteUrl(): string {
    return this.websiteUrl
  }

  getPasswordArray(): IPassword[] {
    return this.passwords
  }
}
