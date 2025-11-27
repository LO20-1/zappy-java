package id.zappy.server.model.request;


import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import id.zappy.server.model.dto.CameraCoordinateLineDto;
import id.zappy.server.model.dto.CameraCoordinatePolygonDto;
import id.zappy.server.model.dto.CameraParamsDto;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class UpdateCameraRequestValidationTest {
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            validator = factory.getValidator();
        }
    }

    @Test
    void whenAllFieldsCorrect_ThenValidationSucceeds() {
        UpdateCameraRequest request = updateCameraRequest();
        Set<ConstraintViolation<UpdateCameraRequest>> violations = validator.validate(request);
        assertThat(violations).isEmpty();
    }

    @Test
    void whenCameraCoordinatePolygonNameIsBlank_ThenValidationFails() {
        UpdateCameraRequest request = updateCameraRequest();
        request.getOcParam().getPolygon().get(0).setName("");

        Set<ConstraintViolation<UpdateCameraRequest>> violations = validator.validate(request);
        assertThat(violations).hasSize(1);

        List<String> violationMessages = violations.stream()
            .map(ConstraintViolation::getMessage).collect(Collectors.toList());
        assertThat(violationMessages).contains("must not be blank");
    }

    @Test
    void whenPolygonPointOutOfRange_ThenValidationFails() {
        UpdateCameraRequest request = updateCameraRequest();
        request.getOcParam().getPolygon().get(0).setCoordinates(List.of(List.of(-0.1, 1.1)));

        Set<ConstraintViolation<UpdateCameraRequest>> violations = validator.validate(request);
        assertThat(violations).hasSize(1);

        List<String> violationMessages = violations.stream()
            .map(ConstraintViolation::getMessage).collect(Collectors.toList());
        assertThat(violationMessages).contains("Point values must be between 0 and 1");
    }

    @Test
    void whenLinePointOutOfRange_ThenValidationFails() {
        UpdateCameraRequest request = updateCameraRequest();
        request.getOcParam().getLine().get(0).setCoordinates(List.of(List.of(List.of(0.5, 1.5))));

        Set<ConstraintViolation<UpdateCameraRequest>> violations = validator.validate(request);
        assertThat(violations).hasSize(1);

        List<String> violationMessages = violations.stream()
            .map(ConstraintViolation::getMessage).collect(Collectors.toList());
        assertThat(violationMessages).contains("Point values must be between 0 and 1");
    }

    @Test
    void whenNoPointsInPolygon_ThenValidationFails() {
        UpdateCameraRequest request = updateCameraRequest();
        request.getOcParam().getPolygon().get(0).setCoordinates(new ArrayList<>());

        Set<ConstraintViolation<UpdateCameraRequest>> violations = validator.validate(request);
        assertThat(violations).hasSize(1);

        List<String> violationMessages = violations.stream()
            .map(ConstraintViolation::getMessage).collect(Collectors.toList());
        assertThat(violationMessages).contains("must not be empty");
    }

    @Test
    void whenNoPointsInLine_ThenValidationFails() {
        UpdateCameraRequest request = updateCameraRequest();
        request.getOcParam().getLine().get(0).setCoordinates(new ArrayList<>());

        Set<ConstraintViolation<UpdateCameraRequest>> violations = validator.validate(request);
        assertThat(violations).hasSize(1);

        List<String> violationMessages = violations.stream()
            .map(ConstraintViolation::getMessage).collect(Collectors.toList());
        assertThat(violationMessages).contains("must not be empty");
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