import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { CreateBookingCommand, EventDetail, EventSummary, MyTicket, SeatAvailability } from '../models/ticket.model';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root',
})
export class TicketService {
    private apiUrl = 'http://localhost:8080/api/v1';

  constructor(private http: HttpClient) {}

  // LECTURA (Queries)
  getEvents(): Observable<EventSummary[]> {
    return this.http.get<EventSummary[]>(`${this.apiUrl}/catalog/events`);
  }

  getSeatAvailability(venueId: string, showTimeId: string): Observable<SeatAvailability[]> {
    return this.http.get<SeatAvailability[]>(
      `${this.apiUrl}/venues/${venueId}/availability?showTime=${showTimeId}`
    );
  }

  // ESCRITURA (Commands)
  createBooking(command: CreateBookingCommand): Observable<string> {
    return this.http.post<string>(`${this.apiUrl}/bookings/checkout`, command);
  }

  confirmPayment(bookingId: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/payments/confirm`, {
      bookingId,
      paymentMethod: 'VIRTUAL_CARD',
      externalTransactionId: 'PAY-' + Math.random()
    }, { responseType: 'text' });
  }

  // src/app/services/ticket.service.ts
  getEventDetail(id: string): Observable<EventDetail> {
    return this.http.get<EventDetail>(`${this.apiUrl}/catalog/events/${id}`);
  }

  getMyTickets(): Observable<MyTicket[]> {
    return this.http.get<MyTicket[]>(`${this.apiUrl}/my-tickets`);
  }

}
