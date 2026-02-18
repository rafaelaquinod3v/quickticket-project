import { Component, inject, OnInit, signal  } from '@angular/core';
import { TicketService } from '../../services/ticket-service';
import { EventSummary } from '../../models/ticket.model';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-event-list',
  imports: [RouterLink],
  templateUrl: './event-list.html',
  styleUrl: './event-list.css',
})
export class EventList implements OnInit {
  private ticketService = inject(TicketService);
  events = signal<EventSummary[]>([]); 
  ngOnInit(): void {
    this.ticketService.getEvents().subscribe(data => {
      this.events.set(data);
    });
  }
}
