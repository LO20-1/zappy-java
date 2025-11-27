package id.zappy.server.lite.model.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import id.zappy.server.lite.model.enums.ChartType;
import java.time.LocalDate;
import java.util.List;
import lombok.Builder;
import lombok.Data;


/**
 * The type Snapshot chart response.
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SnapshotChartResponse {

    private String query;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate datetime;
    private ChartType chartType;
    private List<String> categories;
    private List<Integer> data;

}
