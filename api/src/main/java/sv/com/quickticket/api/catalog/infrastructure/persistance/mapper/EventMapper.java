package sv.com.quickticket.api.catalog.infrastructure.persistance.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import sv.com.quickticket.api.catalog.application.queries.EventSummary;
import sv.com.quickticket.api.catalog.domain.model.Event;

import java.util.List;
import java.util.UUID;

@Mapper
public interface EventMapper {
/*    // Para el catálogo de eventos
    @Select("SELECT * FROM events WHERE active = true")
    List<Event> findAllActive();

    // Para ver los horarios y precios de un evento
    @Select("SELECT st.*, tt.id as ticket_type_id, tt.name, tt.price " +
            "FROM show_times st " +
            "JOIN ticket_types tt ON st.id = tt.show_time_id " +
            "WHERE st.event_id = #{eventId}")
    List<ShowTimeDTO> findShowTimesByEvent(@Param("eventId") UUID eventId);*/

    Event findFullEventById(@Param("id") UUID id);
    List<EventSummary> findAllActive();
    /**
     * Descuenta un ticket del inventario general de forma atómica.
     * @return 1 si se descontó, 0 si no había tickets (available_tickets > 0 falló).
     */
    int decreaseAvailableTickets(@Param("showTimeId") UUID showTimeId);
}
