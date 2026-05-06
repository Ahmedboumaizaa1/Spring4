import { Component, EventEmitter, Input, Output } from '@angular/core';
import { Model } from '../model/model.model';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-update-model',
  imports: [CommonModule, FormsModule],
  templateUrl: './update-model.html',
  styleUrl: './update-model.css'
})
export class UpdateModel {
  @Input() Model!: Model;
  @Input() ajout!: boolean;
  @Output() ModelUpdated = new EventEmitter<Model>();

  ngOnInit(): void {
    console.log("ngOnInit du composant UpdateModel ", this.Model);
  }

  saveModel() {
    this.ModelUpdated.emit(this.Model);
  }
}
