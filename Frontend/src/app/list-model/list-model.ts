import { Component } from '@angular/core';
import { WatchService } from '../services/watchservice';
import { Model } from '../model/model.model';
import { UpdateModel } from '../update-model/update-model';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-list-model',
  imports: [UpdateModel, CommonModule],
  templateUrl: './list-model.html',
  styleUrl: './list-model.css'
})
export class ListModel {
  models!: Model[];
  selectedModel!: Model;
  ajout: boolean = true;
  updatedMod: Model = {
    nomMod: "",
  };

  constructor(private WatchService: WatchService) { }

  ngOnInit(): void {
    this.chargerModel();
  }

  chargerModel() {
    this.WatchService.listeModel().subscribe(deps => {
      this.models = deps;
      console.log(this.models);
    });
  }

  updatedModel(sat: Model) {
    this.WatchService.addModel(sat).subscribe(() => this.chargerModel());
  }

  updateMod(sat: Model) {
    this.updatedMod = { ...sat };
    this.ajout = false;
  }

  trackById(index: number, item: Model) {
    return item.idMod;
  }
}
