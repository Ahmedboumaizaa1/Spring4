import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Watch } from '../model/watch.model';
import { WatchService } from '../services/watchservice';
import { RouterLink } from '@angular/router';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { Auth } from '../services/authservice';

@Component({
  selector: 'app-watches',
  standalone: true,
  imports: [CommonModule, RouterLink, ReactiveFormsModule, FormsModule],
  templateUrl: './watch.html',
  styleUrl: './watch.css'
})
export class Watches implements OnInit {
  watches!: Watch[];

  constructor(private watchService: WatchService, public auth: Auth) { }

  ngOnInit(): void {
    this.chargerWatch();
  }

  chargerWatch() {
    this.watchService.listeWatches().subscribe(prods => {
      this.watches = prods;
      this.watches.forEach((prod) => {
        if (prod.images && prod.images.length > 0) {
          const img = prod.images[0];
          // Spring Boot serializes byte[] as Base64 string in JSON
          // img.image is already a Base64 string
          prod.imageStr = 'data:' + img.type + ';base64,' + img.image;
        }
      });
    });
  }

  supprimerWatch(tel: Watch) {
    let conf = confirm("Voulez-vous vraiment supprimer ce Watch ?");
    if (conf) {
      this.watchService.supprimerWatch(tel.idwatch!).subscribe(() => {
        this.chargerWatch();
      });
    }
  }
}
