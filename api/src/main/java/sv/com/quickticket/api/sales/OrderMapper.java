package sv.com.quickticket.api.sales;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper {
    void insertOrder(Order order);
    void insertTicket(Ticket ticket);
}
