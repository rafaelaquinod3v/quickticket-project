package sv.com.quickticket.api.sales.domain.model;

import lombok.*;
import org.jmolecules.ddd.annotation.Entity;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Ticket {
    private UUID id;
    private UUID orderId;
    private UUID reservationId;
    private String ticketNumber;
    private String qrCode;
    private Boolean isValidated;
}
