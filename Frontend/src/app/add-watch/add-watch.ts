import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { Watch } from '../model/watch.model';
import { WatchService } from '../services/watchservice';
import { Model } from '../model/model.model';
import { Image } from '../model/Image.model';
import { CommonModule } from '@angular/common';
import { NgForm } from '@angular/forms';

@Component({
  selector: 'app-add-watch',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './add-watch.html',
  styleUrls: ['./add-watch.css']
})
export class AddWatch implements OnInit {

  newWatch = new Watch();
  Models: Model[] = [];
  uploadedImage!: File;
  imagePath: any;

  constructor(
    private watchService: WatchService,
    private router: Router,
  ) { }

  ngOnInit() {
    this.watchService.listeModel().subscribe(cats => {
      this.Models = cats;
    });

    this.newWatch.model = null!;
    this.newWatch.images = [];
  }

  onImageUpload(event: any) {
    this.uploadedImage = event.target.files[0];
    var reader = new FileReader();
    reader.readAsDataURL(this.uploadedImage);
    reader.onload = (_event) => { this.imagePath = reader.result; }
  }

  addWatch(form: NgForm) {
    if (form.invalid) return;

    this.watchService.ajouterWatch(this.newWatch)
      .subscribe((tel) => {
        if (this.uploadedImage) {
          this.watchService
            .uploadImageWatch(this.uploadedImage, this.uploadedImage.name, tel.idwatch!)
            .subscribe(() => {
              this.router.navigate(['watches']);
            });
        } else {
          this.router.navigate(['watches']);
        }
      });
  }
}
