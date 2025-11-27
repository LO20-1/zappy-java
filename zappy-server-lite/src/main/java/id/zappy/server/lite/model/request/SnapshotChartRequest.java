package id.zappy.server.lite.model.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import id.zappy.server.lite.model.enums.ChartType;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.Data;


/**
 * The type Snapshot chart request.
 */
@Data
public class SnapshotChartRequest {

    @NotNull
    private String query;

    @NotNull
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate datetime;
    private Integer timezoneOffset;

    @NotNull
    private ChartType chartType;

}
