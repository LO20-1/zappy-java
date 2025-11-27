package id.zappy.server.model.request;


import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import id.zappy.server.model.dto.CameraCoordinateLineDto;
import id.zappy.server.model.dto.CameraCoordinatePolygonDto;
import id.zappy.server.model.dto.CameraParamsDto;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.boot.test.json.JsonContent;

@JsonTest
class UpdateCameraRequestJsonTest {

    @Autowired
    private JacksonTester<UpdateCameraRequest> json;

    @Test
    void testSerialize() throws Exception {
        UpdateCameraRequest request = updateCameraRequest();
        JsonContent<UpdateCameraRequest> jsonContent = json.write(request);

        assertThat(jsonContent).extractingJsonPathStringValue("@.name")
            .isEqualTo(request.getName());
        assertThat(jsonContent).extractingJsonPathStringValue("@.cameraTags")
            .isEqualTo(request.getCameraTags());
        assertThat(jsonContent).extractingJsonPathStringValue("@.rtspUrl")
            .isEqualTo(request.getRtspUrl());
        assertThat(jsonContent).extractingJsonPathBooleanValue("@.enabled")
            .isEqualTo(request.getEnabled());
        assertThat(jsonContent).extractingJsonPathArrayValue(
            "@.ocParam.polygon[0].coordinates[0]")
            .containsExactly(1.0, 1.0);
    }

    @Test
    void testDeserialize() throws Exception {
        String content = """
            {
                "name": "Camera1",
                "cameraTags": "Tag1",
                "rtspUrl": "rtsp://example.com/stream",
                "aiEngines": "OC",
                "enabled": true,
                "ocParam": {
                    "polygon": [{
                        "name": "Polygon1",
                        "color": "#ED6237",
                        "classes": ["Class1"],
                        "coordinates": [[1.0, 1.0]]
                    }],
                    "line": [{
                        "name": "Line1",
                        "color": "#ED6237",
                        "classes": ["Class1"],
                        "coordinates": [[[1.0, 1.0]]]
                    }]
                }
            }
            """;

        UpdateCameraRequest expectedRequest = updateCameraRequest();
        assertThat(json.parse(content)).usingRecursiveComparison().isEqualTo(expectedRequest);
    }

    private UpdateCameraRequest updateCameraRequest() {

        CameraParamsDto ocParam = new CameraParamsDto();
        ocParam.getPolygon().add(new CameraCoordinatePolygonDto(
            "Polygon1", "#ED6237", List.of("Class1"), List.of(List.of(1.0, 1.0))));
        ocParam.getLine().add(new CameraCoordinateLineDto(
            "Line1", "#ED6237", List.of("Class1"), List.of(List.of(List.of(1.0, 1.0)))));

        UpdateCameraRequest request = new UpdateCameraRequest();
        request.setName("Camera1");
        request.setCameraTags("Tag1");
        request.setRtspUrl("rtsp://example.com/stream");
        request.setAiEngines("OC");
        request.setEnabled(true);
        request.setOcParam(ocParam);

        return request;
    }
}