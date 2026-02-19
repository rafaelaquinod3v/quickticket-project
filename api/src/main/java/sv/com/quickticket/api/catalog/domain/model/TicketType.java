package sv.com.quickticket.api.catalog.domain.model;

import lombok.*;
import org.jmolecules.ddd.annotation.Entity;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class TicketType {
    private UUID id;
    private UUID showTimeId;
    private String name;
    private BigDecimal price;
    private Integer capacity;
}
