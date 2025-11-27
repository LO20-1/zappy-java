package id.zappy.server.lite.model.request;

import lombok.Data;

/**
 * The type Report search request.
 */
@Data
public class ReportSearchRequest {

    private String cameraName;
    private String licensePlateValue;
    private String description;
    private String officer;
    private String globalSearch;

}
