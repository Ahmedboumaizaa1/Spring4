import { Component, OnInit } from '@angular/core';
import { Watch } from '../model/watch.model';
import { WatchService } from '../services/watchservice';
import { Auth } from '../services/authservice';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-recherche-par-nom',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './recherche-par-nom.html',
  styleUrl: './recherche-par-nom.css'
})
export class RechercheParNom implements OnInit {
  nomWatch!: string;
  Watch: Watch[] = [];
  allTels: Watch[] = [];
  searchTerm!: string;

  constructor(private WatchService: WatchService, public auth: Auth) { }

  ngOnInit(): void {
    this.WatchService.listeWatches().subscribe((tels: Watch[]) => {
      this.allTels = tels;
      this.Watch = [...tels];
      console.log(tels);
    });
  }

  onKeyUp(filterText: string) {
    this.Watch = this.allTels.filter(item =>
      item.nomWatch?.toLowerCase().includes(filterText.toLowerCase())
    );
  }

  trackById(index: number, item: Watch) {
    return item.idwatch;
  }

  supprimerWatch(tel: Watch): void {
    const conf = confirm("Etes-vous sûr ?");
    if (!conf) return;

    this.WatchService.supprimerWatch(tel.idwatch!).subscribe(() => {
      this.Watch = this.Watch.filter(t => t.idwatch !== tel.idwatch);
      this.allTels = this.allTels.filter(t => t.idwatch !== tel.idwatch);
      console.log("Watch supprimé");
    });
  }
}
