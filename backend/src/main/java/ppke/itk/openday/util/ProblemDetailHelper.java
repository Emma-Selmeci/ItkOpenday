package ppke.itk.openday.util;

import org.apache.logging.log4j.util.Strings;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

import java.util.Objects;

public class ProblemDetailHelper {
    private ProblemDetailHelper() {}

    public static ProblemDetail makeProblemDetail(
            HttpStatus httpStatus,
            String title,
            String detail
    ) {
        Objects.requireNonNull(httpStatus);
        Strings.isNotBlank(title);
        Strings.isNotBlank(detail);

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
               httpStatus,
               detail
        );
        problem.setTitle(title);
        return problem;
    }

    public static ProblemDetail makeProblemDetail(
            HttpStatus httpStatus,
            String title
    ) {
        Objects.requireNonNull(httpStatus);
        Strings.isNotBlank(title);

        ProblemDetail problem = ProblemDetail.forStatus(
                httpStatus
        );
        problem.setTitle(title);
        return problem;
    }
}
