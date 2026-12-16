package az.goalland.exception;

import az.goalland.controller.ReservationController;
import az.goalland.dto.CreateReservationRequest;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.MessageSource;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.lang.reflect.Method;
import java.util.Locale;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GlobalExceptionHandlerTest {

    @Mock
    private MessageSource messageSource;

    @Mock
    private HttpServletRequest request;

    private GlobalExceptionHandler handler;

    @BeforeEach
    void setUp() {
        handler = new GlobalExceptionHandler(messageSource);
    }

    @Test
    void handleMethodArgumentNotValid_invalidFields_returnsBadRequestWithFieldErrors() throws Exception {
        when(messageSource.getMessage("error.validation", null, Locale.ENGLISH))
                .thenReturn("Validation failed");
        when(request.getRequestURI()).thenReturn("/api/v1/reservation/reservation");

        BeanPropertyBindingResult bindingResult =
                new BeanPropertyBindingResult(new Object(), "createReservationRequest");
        bindingResult.addError(new org.springframework.validation.FieldError(
                "createReservationRequest", "customerName", "must not be blank"));
        bindingResult.addError(new org.springframework.validation.FieldError(
                "createReservationRequest", "customerPhone", "must match pattern"));

        Method method = ReservationController.class.getDeclaredMethod("create", CreateReservationRequest.class);
        MethodArgumentNotValidException ex =
                new MethodArgumentNotValidException(new MethodParameter(method, 0), bindingResult);

        ResponseEntity<ApiError> response = handler.handleMethodArgumentNotValid(ex, request);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        ApiError body = response.getBody();
        assertThat(body).isNotNull();
        assertThat(body.status()).isEqualTo(400);
        assertThat(body.code()).isEqualTo("VALIDATION_ERROR");
        assertThat(body.message()).isEqualTo("Validation failed");
        assertThat(body.path()).isEqualTo("/api/v1/reservation/reservation");
        assertThat(body.fieldErrors()).containsExactly(
                new FieldError("customerName", "must not be blank"),
                new FieldError("customerPhone", "must match pattern"));
    }
}
