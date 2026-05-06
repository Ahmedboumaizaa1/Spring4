import { Routes } from '@angular/router';
import { AddWatch } from './add-watch/add-watch';
import { updateWatch as UpdateWatch } from './update-watch/update-watch';
import { Watches } from './watch/watch';
import { Forbidden } from './forbidden/forbidden';
import { RechercheParNom } from './recherche-par-nom/recherche-par-nom';
import { ListModel } from './list-model/list-model';
import { RechercheParModel } from './recherche-par-model/recherche-par-model';
import { canActivateAuthRole } from './guards/auth-role.guard';
import { UserProfileComponent } from './user-profile/user-profile';

export const routes: Routes = [
  { path: 'watches', component: Watches, canActivate: [canActivateAuthRole], data: { role: 'ADMIN' } },
  { path: 'add_watch', component: AddWatch, canActivate: [canActivateAuthRole], data: { role: 'ADMIN' } },
  { path: 'updateWatch/:id', component: UpdateWatch, canActivate: [canActivateAuthRole], data: { role: 'ADMIN' } },
  { path: 'listS', component: ListModel, canActivate: [canActivateAuthRole], data: { role: 'ADMIN' } },
  { path: 'rechercheParNom', component: RechercheParNom },
  { path: 'rechercheparModel', component: RechercheParModel },
  { path: 'profile', component: UserProfileComponent },
  { path: 'forbidden', component: Forbidden },
  { path: '', pathMatch: 'full', redirectTo: '' },
];
