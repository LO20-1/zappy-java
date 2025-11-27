package id.zappy.server.model.request;

import java.time.LocalDateTime;
import lombok.Data;

/**
 * Request class for FR history.
 */
@Data
public class FrHistoryRequest {

    private LocalDateTime startDate;

    private LocalDateTime endDate;
}
