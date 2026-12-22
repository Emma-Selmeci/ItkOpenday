package ppke.itk.openday.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.csrf.InvalidCsrfTokenException;
import org.springframework.security.web.csrf.MissingCsrfTokenException;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

import static ppke.itk.openday.util.ProblemDetailHelper.makeProblemDetail;

@NullMarked
@RequiredArgsConstructor
@Component
public class RestAccessDeniedHandler implements AccessDeniedHandler {

    private final ObjectMapper objectMapper;

    @Override
    public void handle(
            HttpServletRequest request,
            HttpServletResponse response,
            AccessDeniedException exception
    ) throws IOException {
        ProblemDetail problem = getProblemDetail(exception);

        response.setStatus(problem.getStatus());
        response.setContentType(MediaType.APPLICATION_PROBLEM_JSON_VALUE);

        objectMapper.writeValue(response.getOutputStream(), problem);
    }

    private ProblemDetail getProblemDetail(AccessDeniedException exception) {
        return switch (exception) {
            case InvalidCsrfTokenException ignored -> getProblemDetailForInvalidCsrfTokenException();
            case MissingCsrfTokenException ignored -> getProblemDetailForMissingCsrfTokenException();
            default -> getDefaultProblemDetail();
        };
    }

    private ProblemDetail getProblemDetailForInvalidCsrfTokenException() {
        return makeProblemDetail(
                HttpStatus.FORBIDDEN,
                "CSRF validation failed",
                "The CSRF token is invalid"
        );
    }

    private ProblemDetail getProblemDetailForMissingCsrfTokenException() {
        return makeProblemDetail(
                HttpStatus.FORBIDDEN,
                "CSRF token missing",
                "The CSRF token is missing"
        );
    }

    private ProblemDetail getDefaultProblemDetail() {
        return makeProblemDetail(
                HttpStatus.FORBIDDEN,
                "Access denied",
                "You are not allowed to perform this operation"
        );
    }
}