package sv.com.quickticket.api.booking.web;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sv.com.quickticket.api.booking.application.commands.BookingCommandHandler;
import sv.com.quickticket.api.booking.application.commands.CreateBookingCommand;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingCommandHandler commandHandler;

    @PostMapping("/checkout")
    public ResponseEntity<UUID> checkoutRequest(@RequestBody CreateBookingCommand command) {
        // En un flujo real, el userId se extraería del SecurityContext (JWT)
        // Por ahora lo recibimos en el body para probar con el Data Seed
        UUID bookingId = commandHandler.handle(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingId);
    }
}
