package sv.com.quickticket.api.catalog.web;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sv.com.quickticket.api.catalog.domain.model.Event;
import sv.com.quickticket.api.catalog.application.queries.EventQueryService;
import sv.com.quickticket.api.catalog.application.queries.EventSummary;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/catalog")
@RequiredArgsConstructor
public class EventController {

    private final EventQueryService eventQueryService;

    @GetMapping("/events")
    public ResponseEntity<List<EventSummary>> listEvents() {
        return ResponseEntity.ok(eventQueryService.getAllActiveEvents());
    }

    @GetMapping("/events/{id}")
    public ResponseEntity<Event> getEventDetails(@PathVariable UUID id) {
        Event event = eventQueryService.getEventDetails(id);

        if (event == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(event);
    }
}
