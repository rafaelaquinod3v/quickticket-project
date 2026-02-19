package sv.com.quickticket.api.sales.web;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sv.com.quickticket.api.sales.application.queries.MyTicketsQueryService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/my-tickets")
@RequiredArgsConstructor
public class UserTicketsController {

    private final MyTicketsQueryService queryService;

    @GetMapping
    public ResponseEntity<List<TicketResponse>> getMyTickets() {
        // En producción, el ID vendría del SecurityContext (Auth)
        UUID mockUserId = UUID.fromString("bdfa737e-a849-4909-8ea2-d6a020a183ee");
        return ResponseEntity.ok(queryService.getActiveTicketsByUser(mockUserId));
    }
}
