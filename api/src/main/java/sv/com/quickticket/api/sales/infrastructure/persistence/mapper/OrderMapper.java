package sv.com.quickticket.api.sales.infrastructure.persistence.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import sv.com.quickticket.api.sales.web.TicketResponse;
import sv.com.quickticket.api.sales.domain.model.Order;
import sv.com.quickticket.api.sales.domain.model.Ticket;

import java.util.List;
import java.util.UUID;

@Mapper
public interface OrderMapper {
    void insertOrder(Order order);
    void insertTicket(Ticket ticket);
    List<TicketResponse> findTicketsByUserId(@Param("userId") UUID userId);
}
