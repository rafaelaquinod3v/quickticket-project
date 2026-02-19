package sv.com.quickticket.api.catalog;

import java.util.UUID;

public record EventSummary(
    UUID id,
    String name,
    String category,
    String description
    // Podrías agregar una URL de imagen aquí más adelante
) {
}
