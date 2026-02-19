package sv.com.quickticket.api.catalog.application.queries;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sv.com.quickticket.api.catalog.domain.model.Event;
import sv.com.quickticket.api.catalog.infrastructure.persistance.mapper.EventMapper;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EventQueryService {

    private final EventMapper eventMapper; // Tu Mapper que hace el JOIN

    public Event getEventDetails(UUID eventId) {
        // Simplemente consulta y devuelve. Sin eventos, sin validaciones complejas.
        return eventMapper.findFullEventById(eventId);
    }

    public List<EventSummary> getAllActiveEvents() {
        return eventMapper.findAllActive();
    }
}
