import { Component, OnInit, inject, signal } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { TicketService } from '../../services/ticket-service';

@Component({
  selector: 'app-payment',
  imports: [],
  templateUrl: './payment.html',
  styleUrl: './payment.css',
})
export class Payment implements OnInit {

  private route = inject(ActivatedRoute);
  private router = inject(Router);
  private ticketService = inject(TicketService);

  bookingId = signal<string | null>(null);
  isProcessing = signal(false);

  ngOnInit() {
    // Obtenemos el ID del booking que viene del paso de Checkout
    const id = this.route.snapshot.queryParamMap.get('bookingId');
    if (id) {
      this.bookingId.set(id);
    } else {
      this.router.navigate(['/']); // Si no hay ID, volvemos al inicio
    }
  }

  processPayment() {
    const id = this.bookingId();
    if (!id) return;

    this.isProcessing.set(true);

    // Llamamos al comando de confirmación de pago
    this.ticketService.confirmPayment(id).subscribe({
      next: () => {
        // El backend ya generó la Order y los Tickets via Modulith
        /* this.router.navigate(['/tickets']); */
        console.log('Pago confirmado, navegando...');
        // USA RUTA ABSOLUTA CON "/"
        this.router.navigate(['/tickets']); 
      },
      error: (err) => {
        this.isProcessing.set(false);
        // El interceptor mostrará si el booking expiró (10 min)
      }
    });
  }
}
