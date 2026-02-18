package sv.com.quickticket.api.booking;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.UUID;

@Mapper
public interface BookingMapper {
    void insertBooking(Booking booking);
    void insertBookingItems(@Param("items") List<BookingItem> items, @Param("bookingId")UUID bookingId);
    void updateBooking(Booking booking);
    Booking findById(@Param("id") UUID id);
    void updateStatus(@Param("id") UUID id, @Param("status") String status);
    Integer cancelExpiredBookings();
}
