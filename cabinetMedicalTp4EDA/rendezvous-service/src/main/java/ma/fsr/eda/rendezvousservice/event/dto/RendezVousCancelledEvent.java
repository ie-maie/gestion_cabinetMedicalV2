package ma.fsr.eda.rendezvousservice.event.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RendezVousCancelledEvent {
    private String eventId;
    private String rendezVousId;
    private String reason;
    private LocalDateTime dateCancellation;
}
