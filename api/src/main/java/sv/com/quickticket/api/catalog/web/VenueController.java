package sv.com.quickticket.api.catalog.web;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sv.com.quickticket.api.catalog.application.queries.SeatAvailability;
import sv.com.quickticket.api.catalog.application.queries.VenueQueryService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/venues")
@RequiredArgsConstructor
public class VenueController {

    private final VenueQueryService venueQueryService;

    @GetMapping("/{id}/availability")
    public ResponseEntity<List<SeatAvailability>> getAvailability(
            @PathVariable UUID id,
            @RequestParam UUID showTime) {

        return ResponseEntity.ok(venueQueryService.getSeatsAvailability(id, showTime));
    }
}
