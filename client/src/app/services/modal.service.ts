import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class ModalService {

  isCreate = false
  isEdit = false

  open() {
    this.isCreate = true
  }

  close() {
    this.isCreate = false
    this.isEdit = false
  }

}
