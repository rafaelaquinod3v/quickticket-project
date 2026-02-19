package sv.com.quickticket.api.sales.application.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import sv.com.quickticket.api.booking.api.BookingApi;
import sv.com.quickticket.api.booking.api.BookingDTO;
import sv.com.quickticket.api.booking.api.BookingItemDTO;
import sv.com.quickticket.api.payment.domain.events.PaymentConfirmedEvent;
import sv.com.quickticket.api.sales.domain.model.Order;
import sv.com.quickticket.api.sales.domain.model.Ticket;
import sv.com.quickticket.api.sales.infrastructure.persistence.mapper.OrderMapper;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class SalesEventListener {

    private final OrderMapper orderMapper;
    private final BookingApi bookingApi;

    @ApplicationModuleListener
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void on(PaymentConfirmedEvent event) {
        log.info("Generando Orden y Tickets para el Booking: {}", event.bookingId());

        // 1. Recuperar la información completa del Booking y sus items

        BookingDTO bookingDTO = bookingApi.findByIdWithItems(event.bookingId());

        // 2. Crear la Orden (Cabecera contable)
        Order order = Order.builder()
                .id(UUID.randomUUID())
                .bookingId(bookingDTO.id())
                .userId(event.userId())
                .totalAmount(bookingDTO.totalAmount())
                .status("COMPLETED")
                .build();
        orderMapper.insertOrder(order);

        // 3. Generar un Ticket por cada item (asiento/reserva)
        for (BookingItemDTO item : bookingDTO.items()) {
            Ticket ticket = Ticket.builder()
                    .id(UUID.randomUUID())
                    .orderId(order.getId())
                    .reservationId(item.reservationId())
                    .ticketNumber("TK-" + System.currentTimeMillis()) // Generador simple
                    .qrCode(UUID.randomUUID().toString()) // Hash para el QR
                    .build();
            orderMapper.insertTicket(ticket);
        }

        log.info("Venta finalizada exitosamente para el usuario: {}", event.userId());
    }
}
