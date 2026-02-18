package sv.com.quickticket.api.booking;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<Booking> checkout(@RequestBody List<ReservationRequest> requests) {
        // En una app real, el userId vendría del token JWT (Spring Security)
        UUID mockUserId = UUID.fromString("00000000-0000-0000-0000-000000000000");
        return ResponseEntity.ok(bookingService.createBooking(mockUserId, requests));
    }
}
