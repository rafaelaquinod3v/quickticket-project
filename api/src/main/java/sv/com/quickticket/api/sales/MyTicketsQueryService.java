package sv.com.quickticket.api.sales;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
