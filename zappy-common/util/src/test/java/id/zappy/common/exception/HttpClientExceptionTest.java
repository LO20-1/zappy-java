package id.zappy.common.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class HttpClientExceptionTest {

    @Test
    void testHttpClientRequestException_withMessage() {
        String message = "Request error occurred";
        HttpClientRequestException exception = new HttpClientRequestException(message);

        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testHttpClientRequestException_withCause() {
        Throwable cause = new RuntimeException("Root cause");
        HttpClientRequestException exception = new HttpClientRequestException(cause);

        assertEquals(cause, exception.getCause());
        assertEquals("java.lang.RuntimeException: Root cause", exception.getCause().toString());
    }

    @Test
    void testHttpClientRequestException_withMessageAndCause() {
        String message = "Request error occurred";
        Throwable cause = new RuntimeException("Root cause");
        HttpClientRequestException exception = new HttpClientRequestException(message, cause);

        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void testHttpClientResponseException_withMessage() {
        String message = "Response error occurred";
        HttpClientResponseException exception = new HttpClientResponseException(message);

        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testHttpClientResponseException_withCause() {
        Throwable cause = new RuntimeException("Root cause");
        HttpClientResponseException exception = new HttpClientResponseException(cause);

        assertEquals(cause, exception.getCause());
        assertEquals("java.lang.RuntimeException: Root cause", exception.getCause().toString());
    }

    @Test
    void testHttpClientResponseException_withMessageAndCause() {
        String message = "Response error occurred";
        Throwable cause = new RuntimeException("Root cause");
        HttpClientResponseException exception = new HttpClientResponseException(message, cause);

        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }
}