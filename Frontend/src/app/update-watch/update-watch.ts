import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule, FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { Watch } from '../model/watch.model';
import { WatchService } from '../services/watchservice';
import { Model } from '../model/model.model';
import { Image } from '../model/Image.model';

@Component({
  selector: 'app-update-watch',
  standalone: true,
  imports: [FormsModule, CommonModule, ReactiveFormsModule],
  templateUrl: './update-watch.html',
  styles: ``
})
export class updateWatch implements OnInit {
  currentWatch = new Watch();
  Models: Model[] = [];
  myForm!: FormGroup;
  uploadedImage!: File;
  myImage!: string;
  imagePath: any;

  constructor(
    private activatedRoute: ActivatedRoute,
    private router: Router,
    private watchService: WatchService,
    private formBuilder: FormBuilder
  ) { }

  ngOnInit() {
    this.watchService.listeModel().subscribe(cats => {
      this.Models = cats;
    });

    this.watchService.consulterWatch(this.activatedRoute.snapshot.params['id'])
      .subscribe(prod => {
        this.currentWatch = prod;
        console.log('=== Watch loaded:', this.currentWatch.idwatch, this.currentWatch.nomWatch);
        console.log('=== Images count:', this.currentWatch.images?.length);

        if (!this.currentWatch.images) {
          this.currentWatch.images = [];
        }

        // Pre-compute imageStr for existing images so they display immediately
        this.currentWatch.images.forEach(img => {
          if (img.image) {
            img.imageStr = 'data:' + img.type + ';base64,' + img.image;
          }
        });

        let formattedDate = '';
        if (this.currentWatch.dateCreation) {
          const date = new Date(this.currentWatch.dateCreation);
          if (!isNaN(date.getTime())) {
            formattedDate = date.toISOString().substring(0, 10);
          }
        }

        this.myForm = this.formBuilder.group({
          idwatch: [this.currentWatch.idwatch],
          nomWatch: [this.currentWatch.nomWatch, [Validators.required, Validators.minLength(6)]],
          desWatch: [this.currentWatch.desWatch, Validators.required],
          prixWatch: [this.currentWatch.prixWatch, [Validators.required, Validators.min(0)]],
          dateCreation: [formattedDate, Validators.required],
          Model: [this.currentWatch.model?.idMod || null, Validators.required],
          emailwatch: [this.currentWatch.emailwatch, [Validators.required, Validators.email]],
        });
      });
  }

  updateWatch() {
    if (this.myForm.invalid) return;

    const formValues = this.myForm.getRawValue();
    this.currentWatch.nomWatch = formValues.nomWatch;
    this.currentWatch.desWatch = formValues.desWatch;
    this.currentWatch.prixWatch = formValues.prixWatch;
    this.currentWatch.dateCreation = formValues.dateCreation;
    this.currentWatch.emailwatch = formValues.emailwatch;
    this.currentWatch.model = { idMod: formValues.Model, nomMod: '' };

    // Don't send images in update — backend preserves them
    const watchToSend = { ...this.currentWatch, images: [] };

    this.watchService.updateWatch(watchToSend as any).subscribe(() => {
      this.router.navigate(['watches']);
    });
  }

  onImageUpload(event: any) {
    if (event.target.files && event.target.files.length) {
      this.uploadedImage = event.target.files[0];
      const reader = new FileReader();
      reader.readAsDataURL(this.uploadedImage);
      reader.onload = () => { this.myImage = reader.result as string; };
    }
  }

  onAddImageWatch() {
    if (!this.uploadedImage) {
      alert("Veuillez sélectionner une image d'abord.");
      return;
    }
    if (!this.currentWatch.idwatch) {
      alert("Erreur: ID de la montre introuvable.");
      return;
    }
    console.log('=== onAddImageWatch called, idwatch =', this.currentWatch.idwatch);
    this.watchService
      .uploadImageWatch(this.uploadedImage, this.uploadedImage.name, this.currentWatch.idwatch)
      .subscribe({
        next: (img: Image) => {
          console.log('=== Image uploaded successfully:', img);
          // img.image comes as Base64 string from Spring Boot
          img.imageStr = 'data:' + img.type + ';base64,' + img.image;
          if (!this.currentWatch.images) {
            this.currentWatch.images = [];
          }
          this.currentWatch.images.push(img);
          this.myImage = ''; // clear preview
          this.uploadedImage = null!;
        },
        error: (err) => {
          console.error('=== Image upload error:', err);
          alert('Erreur lors de l\'upload: ' + err.status + ' ' + err.message);
        }
      });
  }

  supprimerImage(img: Image) {
    let conf = confirm("Etes-vous sûr ?");
    if (conf)
      this.watchService.supprimerImage(img.idImage).subscribe(() => {
        const index = this.currentWatch.images.indexOf(img, 0);
        if (index > -1) {
          this.currentWatch.images.splice(index, 1);
        }
      });
  }
}
