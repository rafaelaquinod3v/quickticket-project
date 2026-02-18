package sv.com.quickticket.api.venue;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.UUID;

@Mapper
public interface VenueMapper {
    Venue findByIdWithSeats(@Param("id") UUID id);
}
