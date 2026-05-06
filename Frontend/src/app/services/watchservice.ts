import { Injectable } from '@angular/core';
import { Watch } from '../model/watch.model';
import { Model } from '../model/model.model';
import { Observable } from 'rxjs';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Image } from '../model/Image.model';

const httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' })
};

@Injectable({
    providedIn: 'root'
})
export class WatchService {
    apiWatchURL: string = 'http://localhost:8080/Watches/api';
    apiModelURL: string = 'http://localhost:8080/Watches/api/models';

    constructor(private http: HttpClient) { }

    // ✅ Watches
    listeWatches(): Observable<Watch[]> {
        return this.http.get<Watch[]>(this.apiWatchURL + '/all');
    }

    consulterWatch(id: number): Observable<Watch> {
        return this.http.get<Watch>(this.apiWatchURL + '/getbyid/' + id);
    }

    ajouterWatch(tel: Watch): Observable<Watch> {
        return this.http.post<Watch>(this.apiWatchURL + '/addwatch', tel);
    }

    updateWatch(tel: Watch): Observable<Watch> {
        return this.http.put<Watch>(this.apiWatchURL + '/updatewatch', tel);
    }

    supprimerWatch(id: number): Observable<void> {
        return this.http.delete<void>(this.apiWatchURL + '/delwatch/' + id);
    }

    rechercherParNom(nom: string): Observable<Watch[]> {
        return this.http.get<Watch[]>(this.apiWatchURL + '/watchByName/' + nom);
    }

    RechercheParModel(idMod: number): Observable<Watch[]> {
        return this.http.get<Watch[]>(`${this.apiWatchURL}/watchStats/${idMod}`);
    }

    // ✅ Models
    listeModel(): Observable<Model[]> {
        return this.http.get<Model[]>(this.apiModelURL + '/all');
    }

    addModel(model: Model): Observable<Model> {
        return this.http.post<Model>(this.apiModelURL + '/addmodel', model);
    }

    // ✅ Images — upload image simple (PDF page 5)
    uploadImage(file: File, filename: string): Observable<Image> {
        const imageFormData = new FormData();
        imageFormData.append('image', file, filename);
        const url = `${this.apiWatchURL + '/image/upload'}`;
        return this.http.post<Image>(url, imageFormData);
    }

    // ✅ Images — charger les détails d'une image (PDF page 5)
    loadImage(id: number): Observable<Image> {
        const url = `${this.apiWatchURL + '/image/get/info'}/${id}`;
        return this.http.get<Image>(url);
    }

    // ✅ Images — upload image liée à une montre (plusieurs images) (PDF page 13)
    uploadImageWatch(file: File, filename: string, idWatch: number): Observable<Image> {
        const imageFormData = new FormData();
        imageFormData.append('image', file, filename);
        const url = `${this.apiWatchURL + '/image/uploadImageWatch'}/${idWatch}`;
        return this.http.post<Image>(url, imageFormData);
    }

    // ✅ Images — supprimer une image (PDF page 13)
    supprimerImage(id: number): Observable<void> {
        const url = `${this.apiWatchURL}/image/delete/${id}`;
        return this.http.delete<void>(url, httpOptions);
    }
}
