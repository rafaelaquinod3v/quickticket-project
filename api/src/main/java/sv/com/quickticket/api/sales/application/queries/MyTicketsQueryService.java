package sv.com.quickticket.api.sales.application.queries;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sv.com.quickticket.api.sales.infrastructure.persistence.mapper.OrderMapper;
import sv.com.quickticket.api.sales.web.TicketResponse;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MyTicketsQueryService {

    private final OrderMapper orderMapper;

    public List<TicketResponse> getActiveTicketsByUser(UUID userId) {
        // Consultamos directamente la proyección para el frontend
        return orderMapper.findTicketsByUserId(userId);
    }
}
