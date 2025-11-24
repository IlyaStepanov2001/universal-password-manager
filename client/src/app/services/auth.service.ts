import { Injectable } from '@angular/core';
import {HttpClient, HttpErrorResponse, HttpHeaders} from '@angular/common/http';
import {map, Observable, throwError} from 'rxjs';
import { catchError } from 'rxjs/operators';
import {Router} from "@angular/router";

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private apiUrl = 'http://localhost:8080/universal-password-manager';
  private currentUser: { username: string, password: string } | null = null;

  constructor(private http: HttpClient, private router: Router) {
    const savedUser = sessionStorage.getItem('currentUser');
    if (savedUser) {
      this.currentUser = JSON.parse(savedUser);
    }
  }

  private createBasicAuthToken(username: string, password: string): string {
    return 'Basic ' + btoa(username + ':' + password);
  }

  signin(credentials: { username: string, password: string }): Observable<any> {
    const headers = new HttpHeaders({
      'Authorization': this.createBasicAuthToken(credentials.username, credentials.password)
    })

    return this.http.post(`${this.apiUrl}/login`, credentials, { headers }).pipe(
      map(() => {
        this.currentUser = credentials
        sessionStorage.setItem('currentUser', JSON.stringify(credentials));
        this.router.navigate(['universal-password-manager/passwords']);
        return true;
      }),
      catchError((error: HttpErrorResponse) => {
        console.error('Login error', error);
        this.currentUser = null;
        sessionStorage.removeItem('currentUser');
        return throwError(error);
      })
    );
  }

  signup(credentials: { username: string, email: string, password: string }): Observable<any> {
    return this.http.post(`${this.apiUrl}/register`, credentials).pipe(
      catchError(error => {
        console.error('Registration error', error);
        throw error;
      })
    );
  }

  getCurrentUser(): { username: string, password: string } | null {
    return this.currentUser;
  }

  getAuthHeaders(): HttpHeaders {
    if (!this.currentUser) {
      throw new Error('No user logged in');
    }
    return new HttpHeaders({
      'Authorization': this.createBasicAuthToken(this.currentUser.username, this.currentUser.password)
    });
  }

  logout(): void {
    this.currentUser = null;
    sessionStorage.removeItem('currentUser');
    this.router.navigate(['universal-password-manager/login']);
  }

  isAuthenticated(): boolean {
    return this.currentUser !== null;
  }
}
