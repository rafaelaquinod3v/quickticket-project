import { Injectable, signal } from '@angular/core';
import { EventSummary, ShowTime, SeatAvailability, TicketType } from '../models/ticket.model';

@Injectable({
  providedIn: 'root',
})
export class BookingStateService {
  // Guardamos la selección temporalmente
  private selection = signal<{
    event: EventSummary,
    showTime: ShowTime,
    seat: SeatAvailability | null,
    ticketType: TicketType
  } | null>(null);

  setSelection(data: any) { this.selection.set(data); }
  getSelection() { return this.selection(); }  
}
