import { Pipe, PipeTransform } from '@angular/core';
import { IPassword } from '../models/password';

@Pipe({
  standalone: true,
  name: 'filterPasswords'
})
export class FilterPasswordsPipe implements PipeTransform {
  transform(passwords: IPassword[], search: string): IPassword[] {
    if (search.length === 0)
      return passwords
    const cleanSearch = search.toLowerCase().replace(/\s/g, '')
    return passwords.filter(p => p.login.toLowerCase().replace(/\s/g, '').includes(cleanSearch))
  }
}
