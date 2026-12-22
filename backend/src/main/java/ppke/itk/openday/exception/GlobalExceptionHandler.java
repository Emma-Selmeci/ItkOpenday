package ppke.itk.openday.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ppke.itk.openday.user.exception.EmailAlreadyRegisteredException;
import ppke.itk.openday.user.exception.MalformedEmailException;

import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static ppke.itk.openday.util.ProblemDetailHelper.makeProblemDetail;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationErrors(MethodArgumentNotValidException exception) {
        ProblemDetail problemDetail = makeProblemDetail(
                HttpStatus.BAD_REQUEST,
                "Validation failed",
                "One or more request fields are invalid."
        );

        Map<String, String> errors = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        error -> Objects.requireNonNullElse(
                                error.getDefaultMessage(),
                                "Invalid value"
                        ),
                        (first, second) -> first
                ));

        problemDetail.setProperty("errors", errors);

        return problemDetail;
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ProblemDetail handleMessageNotReadable(HttpMessageNotReadableException exception) {
        return makeProblemDetail(
                HttpStatus.BAD_REQUEST,
                "Invalid request body",
                "The request body is missing, malformed, or contains invalid values"
        );
    }

    @ExceptionHandler(EmailAlreadyRegisteredException.class)
    public ProblemDetail handleDuplicateEmail(EmailAlreadyRegisteredException exception) {
        return makeProblemDetail(
                HttpStatus.CONFLICT,
                "Duplicate email",
                "An account with this email already exists"
        );
    }

    @ExceptionHandler(MalformedEmailException.class)
    public ProblemDetail handleMalformedEmail(MalformedEmailException exception) {
        return makeProblemDetail(
                HttpStatus.BAD_REQUEST,
                "Malformed email",
                "Invalid email format"
        );
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnexpectedException(Exception exception) {
        log.error("An unexpected error occurred", exception);
        return makeProblemDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal server error"
        );
    }
}
