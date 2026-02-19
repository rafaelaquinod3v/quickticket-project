package sv.com.quickticket.api.payment.web;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sv.com.quickticket.api.payment.application.commands.ConfirmPaymentCommand;
import sv.com.quickticket.api.payment.application.commands.PaymentCommandHandler;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentCommandHandler paymentCommandHandler;

    /**
     * Endpoint para confirmar que el pago fue exitoso.
     * En un entorno real, esto podría ser llamado por un Webhook de Stripe/PayPal
     * o por el frontend tras recibir el OK de la pasarela.
     */
    @PostMapping("/confirm")
    public ResponseEntity<String> confirm(@RequestBody ConfirmPaymentCommand command) {
        try {
            paymentCommandHandler.handle(command);
            return ResponseEntity.ok("Pago procesado exitosamente. Sus tickets están siendo generados.");
        } catch (IllegalStateException e) {
            // Manejo de errores de negocio (ej: booking ya expirado)
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            // Errores técnicos inesperados
            return ResponseEntity.internalServerError().body("Error al procesar el pago: " + e.getMessage());
        }
    }
}
