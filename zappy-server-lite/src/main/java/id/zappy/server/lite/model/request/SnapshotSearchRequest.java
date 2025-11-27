package id.zappy.server.lite.model.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;
import lombok.Data;


/**
 * The type Snapshot search request.
 */
@Data
public class SnapshotSearchRequest {

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate from;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate to;
    private Integer timezoneOffset;
    private String licensePlateValue;

}
