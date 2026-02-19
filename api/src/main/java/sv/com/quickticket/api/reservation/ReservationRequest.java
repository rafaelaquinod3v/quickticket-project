package sv.com.quickticket.api.reservation;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReservationRequest {
    // El evento/horario específico
    private UUID showTimeId;

    // El asiento físico (puede ser null si es entrada general)
    private UUID seatId;

    // El tipo de ticket (VIP, General, Preventa) para saber el precio
    private UUID ticketTypeId;

    // El precio que el cliente vió al momento de seleccionar (para validar)
    private BigDecimal price;
}
