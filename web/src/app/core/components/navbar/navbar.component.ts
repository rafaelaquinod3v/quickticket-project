import { Component } from '@angular/core';
import { RouterLink, RouterLinkActive } from '@angular/router';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [RouterLink, RouterLinkActive],
  template: `
    <nav class="navbar">
      <div class="logo" routerLink="/">QuickTicket 🎫</div>
      <div class="links">
        <a routerLink="/" routerLinkActive="active" [routerLinkActiveOptions]="{exact: true}">Cartelera</a>
        <a routerLink="/tickets" routerLinkActive="active">Mis Tickets</a>
      </div>
    </nav>
  `,
  styles: [`
    .navbar { display: flex; justify-content: space-between; padding: 1rem 2rem; background: #2c3e50; color: white; align-items: center; }
    .logo { font-size: 1.5rem; font-weight: bold; cursor: pointer; }
    .links a { color: white; text-decoration: none; margin-left: 20px; padding: 5px 10px; }
    .active { border-bottom: 2px solid #2ecc71; color: #2ecc71 !important; }
  `]
})
export class NavbarComponent {}