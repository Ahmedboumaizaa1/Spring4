import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import Keycloak from 'keycloak-js';
import { UserKeycloak } from '../model/user-keycloak.model';

@Component({
  selector: 'app-user-profile',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './user-profile.html',
})
export class UserProfileComponent implements OnInit {
  user: UserKeycloak | undefined;

  constructor(private readonly keycloak: Keycloak) {}

  async ngOnInit() {
    if (this.keycloak?.authenticated) {
      const profile = await this.keycloak.loadUserProfile();
      this.user = {
        name: `${profile?.firstName} ${profile?.lastName}`,
        email: profile?.email,
        username: profile?.username
      };
    }
  }
}
