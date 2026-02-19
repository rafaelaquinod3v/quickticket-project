package sv.com.quickticket.api.catalog.application.queries;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sv.com.quickticket.api.catalog.infrastructure.persistance.mapper.VenueMapper;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VenueQueryService {

    private final VenueMapper venueMapper;

    public List<SeatAvailability> getSeatsAvailability(UUID venueId, UUID showTimeId) {
        return venueMapper.findSeatsWithAvailability(venueId, showTimeId);
    }
}
