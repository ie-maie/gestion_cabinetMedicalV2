package ma.fsr.eda.rendezvousservice.event.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RendezVousRejectedEvent {
    private String eventId;
    private String patientId;
    private String medecinId;
    private LocalDateTime dateRendezVous;
    private String reason;
}
