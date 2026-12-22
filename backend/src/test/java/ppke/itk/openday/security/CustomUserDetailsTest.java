package ppke.itk.openday.security;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.security.core.GrantedAuthority;
import ppke.itk.openday.user.Email;
import ppke.itk.openday.user.User;
import ppke.itk.openday.user.UserRole;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

public class CustomUserDetailsTest {
    private static final Email EXAMPLE_EMAIL = Email.of("firstname.lastname@example.com");
    private static final String EXAMPLE_PASSWORD_HASH = "HASH";

    private static Stream<Arguments> getUsersWithGrants() {
        return Stream.of(
                Arguments.of(createUser(UserRole.CANDIDATE), List.of("ROLE_CANDIDATE")),
                Arguments.of(createUser(UserRole.ADMIN), List.of("ROLE_ADMIN")),
                Arguments.of(createUser(UserRole.SUPERUSER), List.of("ROLE_ADMIN", "ROLE_SUPERUSER"))
        );
    }

    @ParameterizedTest
    @MethodSource("getUsersWithGrants")
    void assignsCorrectAuthoritiesToRoles(User user, List<String> authorities) {
        CustomUserDetails userDetails = new CustomUserDetails(user);

        assertThat(userDetails.getAuthorities())
                .extracting(GrantedAuthority::getAuthority)
                .containsExactlyInAnyOrderElementsOf(authorities);
    }

    private static User createUser(UserRole role) {
        return new User(
                EXAMPLE_EMAIL,
                EXAMPLE_PASSWORD_HASH,
                role
        );
    }

    @Test
    void returnsEmailAsUsername() {
        CustomUserDetails userDetails = new CustomUserDetails(new User(
                EXAMPLE_EMAIL,
                EXAMPLE_PASSWORD_HASH,
                UserRole.CANDIDATE
        ));

        assertThat(userDetails.getUsername())
                .isEqualTo(EXAMPLE_EMAIL.getValue());
    }

    @Test
    void returnsPassword() {
        CustomUserDetails userDetails = new CustomUserDetails(new User(
                EXAMPLE_EMAIL,
                EXAMPLE_PASSWORD_HASH,
                UserRole.CANDIDATE
        ));

        assertThat(userDetails.getPassword())
                .isEqualTo(EXAMPLE_PASSWORD_HASH);
    }
}
