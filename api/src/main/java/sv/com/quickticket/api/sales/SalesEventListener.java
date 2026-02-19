package sv.com.quickticket.api.sales;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import sv.com.quickticket.api.booking.domain.model.Booking;
import sv.com.quickticket.api.booking.domain.model.BookingItem;
import sv.com.quickticket.api.booking.infrastructure.persistance.mapper.BookingMapper;
import sv.com.quickticket.api.payment.PaymentConfirmedEvent;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class SalesEventListener {

    private final OrderMapper orderMapper;
    private final BookingMapper bookingMapper;

    @ApplicationModuleListener
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void on(PaymentConfirmedEvent event) {
        log.info("Generando Orden y Tickets para el Booking: {}", event.bookingId());

        // 1. Recuperar la información completa del Booking y sus items
        Booking booking = bookingMapper.findFullBookingById(event.bookingId());

        // 2. Crear la Orden (Cabecera contable)
        Order order = Order.builder()
                .id(UUID.randomUUID())
                .bookingId(booking.getId())
                .userId(event.userId())
                .totalAmount(booking.getTotalAmount())
                .status("COMPLETED")
                .build();
        orderMapper.insertOrder(order);

        // 3. Generar un Ticket por cada item (asiento/reserva)
        for (BookingItem item : booking.getItems()) {
            Ticket ticket = Ticket.builder()
                    .id(UUID.randomUUID())
                    .orderId(order.getId())
                    .reservationId(item.getReservationId())
                    .ticketNumber("TK-" + System.currentTimeMillis()) // Generador simple
                    .qrCode(UUID.randomUUID().toString()) // Hash para el QR
                    .build();
            orderMapper.insertTicket(ticket);
        }

        log.info("Venta finalizada exitosamente para el usuario: {}", event.userId());
    }
}
