import { Pipe, PipeTransform } from '@angular/core';
import {IWebsite} from '../models/website';

@Pipe({
  standalone: true,
  name: 'filterWebsites'
})
export class FilterWebsitesPipe implements PipeTransform {

  transform(websites: IWebsite[], search: string): IWebsite[] {
    if (search.length === 0)
      return websites
    const cleanSearch = search.toLowerCase().replace(/\s/g, '')
    return websites.filter(w => w.url.toLowerCase().replace(/\s/g, '').includes(cleanSearch))
  }
}
