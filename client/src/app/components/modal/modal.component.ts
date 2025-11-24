import {Component, Input} from '@angular/core';
import {TitleCasePipe} from '@angular/common';
import {ModalService} from '../../services/modal.service';

@Component({
  selector: 'app-modal',
  imports: [
    TitleCasePipe
  ],
  templateUrl: './modal.component.html',
  standalone: true,
  styleUrl: './modal.component.scss'
})
export class ModalComponent {

  @Input() title: string

  constructor(public modalService: ModalService) {}

}
