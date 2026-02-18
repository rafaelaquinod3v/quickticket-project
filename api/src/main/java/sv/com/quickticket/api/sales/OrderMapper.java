package sv.com.quickticket.api.sales;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.UUID;

@Mapper
public interface OrderMapper {
    void insertOrder(Order order);
    void insertTicket(Ticket ticket);
    List<TicketResponse> findTicketsByUserId(@Param("userId") UUID userId);
}
