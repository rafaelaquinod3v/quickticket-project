import { Component, inject, signal } from '@angular/core';
import { BookingStateService } from '../../services/booking-state-service';
import { TicketService } from '../../services/ticket-service';
import { Router } from '@angular/router';
import { CreateBookingCommand } from '../../models/ticket.model';
import { CommonModule, Location } from '@angular/common';

@Component({
  selector: 'app-checkout',
  imports: [CommonModule],
  templateUrl: './checkout.html',
  styleUrl: './checkout.css',
})
export class Checkout {
  protected location = inject(Location);
  private state = inject(BookingStateService);
  private ticketService = inject(TicketService);
  private router = inject(Router);

  selection = this.state.getSelection();
  loading = signal(false);

  confirmReservation() {
    if (!this.selection) return;

    this.loading.set(true);
    const command: CreateBookingCommand = {
      userId: 'bdfa737e-a849-4909-8ea2-d6a020a183ee', // Mock por ahora customer
      showTimeId: this.selection.showTime.id,
      seatId: this.selection.seat?.seatId || null,
      ticketTypeId: this.selection.ticketType.id,
      price: this.selection.ticketType.price
    };

    this.ticketService.createBooking(command).subscribe({
      next: (bookingId) => {
        // Navegamos al pago con el ID del booking generado en el backend
        this.router.navigate(['/payment'], { queryParams: { bookingId } });
      },
      error: (err) => this.loading.set(false) // El interceptor muestra el alert si el asiento se ocupó
    });
  }
}
