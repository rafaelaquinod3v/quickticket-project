import { Component, inject, OnInit, signal } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { TicketService } from '../../services/ticket-service';
import { SeatAvailability, ShowTime, EventDetail as Detail } from '../../models/ticket.model';
import { CommonModule, Location } from '@angular/common';
import { BookingStateService } from '../../services/booking-state-service';

@Component({
  selector: 'app-event-detail',
  imports: [CommonModule],
  templateUrl: './event-detail.html',
  styleUrl: './event-detail.css',
})
export class EventDetail implements OnInit {

  protected location = inject(Location);
  private route = inject(ActivatedRoute);
  private ticketService = inject(TicketService);
  private router = inject(Router);
  private bookingState = inject(BookingStateService);

  event = signal<Detail | null>(null);
  seats = signal<SeatAvailability[]>([]);
  selectedShowTime = signal<ShowTime | null>(null);


  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if(id) {
      this.ticketService.getEventDetail(id).subscribe(data => {
        this.event.set(data);
        if(data.showTimes?.length > 0) {
          this.onShowTimeChange("0");
        }
      });
    }
  }

  onShowTimeChange(index: string) {
    const eventData = this.event();
    if (eventData && eventData.showTimes[+index]) {
      const selectedSt = eventData.showTimes[+index];
      this.selectedShowTime.set(selectedSt);
      
      this.ticketService.getSeatAvailability(selectedSt.venueId, selectedSt.id)
        .subscribe(data => this.seats.set(data));
    }
  }


  selectSeat(seat: SeatAvailability) {
    if(!seat.isAvailable || seat.isBlocked) return;
    this.bookingState.setSelection({
      event: this.event(),
      showTime: this.selectedShowTime(),
      seat: seat,
      ticketType: this.selectedShowTime()?.ticketTypes[0] // Ejemplo: primer tipo
    });

    // 2. Navegamos a la ruta limpia de checkout
    this.router.navigate(['/checkout']);
  }
}
