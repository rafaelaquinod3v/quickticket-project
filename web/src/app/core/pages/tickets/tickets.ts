import { Component, OnInit, inject, signal } from '@angular/core';
import { MyTicket } from '../../models/ticket.model';
import { TicketService } from '../../services/ticket-service';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-tickets',
  imports: [CommonModule, RouterModule],
  templateUrl: './tickets.html',
  styleUrl: './tickets.css',
})
export class Tickets {
  private ticketService = inject(TicketService);
  tickets = signal<MyTicket[]>([]);

  ngOnInit() {
    this.ticketService.getMyTickets().subscribe(data => {
      this.tickets.set(data);
    });
  }

  downloadTicket(ticket: MyTicket) {
    // Lógica para descargar: En el MVP usamos el print del navegador
    // optimizado con CSS de impresión.
    window.print();
  }
}
