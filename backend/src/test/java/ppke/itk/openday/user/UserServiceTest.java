package ppke.itk.openday.user;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import ppke.itk.openday.user.dto.RegistrationRequest;
import ppke.itk.openday.user.exception.MalformedEmailException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.verifyNoInteractions;

public class UserServiceTest {

    @Autowired
    UserService userService;

    @MockitoBean
    UserRepository userRepository;

    private static final String emailStringExample = "firstname.lastname@example.com";
    private static final String passwordStringExample = "examplePassword";

    @Test
    void throwsOnMalformedEmail() {
        RegistrationRequest request = new RegistrationRequest(
                "malformed email@example.com",
                passwordStringExample
        );

        assertThatThrownBy(() -> userService.registerCandidateUser(request))
                .isInstanceOf(MalformedEmailException.class);

        verifyNoInteractions(userRepository, passwordStringEx)
    }

    @Test
    void throwsOnDuplicateEmail() {

    }

    @Test
    void insertsUniqueEmail() {

    }
}
