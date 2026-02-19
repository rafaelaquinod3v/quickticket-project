package sv.com.quickticket.api.catalog;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.UUID;

@Mapper
public interface VenueMapper {
    Venue findByIdWithSeats(@Param("id") UUID id);
    List<SeatAvailability> findSeatsWithAvailability(@Param("venueId") UUID venueId, @Param("showTimeId") UUID showTimeId);
}
