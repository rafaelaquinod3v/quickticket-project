package sv.com.quickticket.api.booking.infrastructure.persistance.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import sv.com.quickticket.api.booking.domain.model.Booking;
import sv.com.quickticket.api.booking.domain.model.BookingItem;

import java.util.List;
import java.util.UUID;

@Mapper
public interface BookingMapper {
    void insertBooking(Booking booking);
    void insertBookingItems(@Param("items") List<BookingItem> items);
    void updateBooking(Booking booking);
    Booking findFullBookingById(@Param("id") UUID id);
    Booking findById(@Param("id") UUID id);
    void updateStatus(@Param("id") UUID id, @Param("status") String status);
    Integer cancelExpiredBookings();
}
