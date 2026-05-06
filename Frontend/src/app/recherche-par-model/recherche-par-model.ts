import { Component } from '@angular/core';
import { Watch } from '../model/watch.model';
import { Model } from '../model/model.model';
import { WatchService } from '../services/watchservice';
import { Auth } from '../services/authservice';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-recherche-par-model',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './recherche-par-model.html',
  styleUrl: './recherche-par-model.css'
})
export class RechercheParModel {
  watches: Watch[] = [];
  Models: Model[] = [];
  IdModel!: number;

  constructor(private WatchService: WatchService, public auth: Auth) { }

  ngOnInit(): void {
    this.WatchService.listeModel().subscribe(cats => {
      this.Models = cats;
      console.log('models:', this.Models);
    });
  }

  onChange(): void {
    if (!this.IdModel) return;

    this.WatchService.RechercheParModel(this.IdModel).subscribe(tels => {
      this.watches = tels;
      console.log('Watchs filtrés:', this.watches);
    });
  }

  supprimerWatch(tel: Watch): void {
    const conf = confirm("Voulez-vous vraiment supprimer ce Watch ?");
    if (!conf) return;

    this.WatchService.supprimerWatch(tel.idwatch!).subscribe(() => {
      this.watches = this.watches.filter(t => t.idwatch !== tel.idwatch);
      console.log("Watch supprimé :", tel.idwatch);
    });
  }

  trackById(index: number, item: Watch) {
    return item.idwatch;
  }
}
