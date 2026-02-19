package sv.com.quickticket.api.catalog.infrastructure.persistance.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import sv.com.quickticket.api.catalog.application.queries.SeatAvailability;
import sv.com.quickticket.api.catalog.domain.model.Venue;

import java.util.List;
import java.util.UUID;

@Mapper
public interface VenueMapper {
    Venue findByIdWithSeats(@Param("id") UUID id);
    List<SeatAvailability> findSeatsWithAvailability(@Param("venueId") UUID venueId, @Param("showTimeId") UUID showTimeId);
}
