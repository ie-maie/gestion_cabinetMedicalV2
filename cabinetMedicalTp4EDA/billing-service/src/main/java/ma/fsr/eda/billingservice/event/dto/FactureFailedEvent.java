package ma.fsr.eda.billingservice.event.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FactureFailedEvent {
    private String eventId;
    private String consultationId;
    private String reason;
    private LocalDateTime dateFailure;
}
