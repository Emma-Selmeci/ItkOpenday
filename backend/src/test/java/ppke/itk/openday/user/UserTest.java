package ppke.itk.openday.user;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatNullPointerException;

public class UserTest {

    @Test
    void rejectsNullParameters() {
        Email email = Email.of("firstname.lastname@example.com");
        String passwordHash = "hash";
        UserRole role = UserRole.CANDIDATE;

        assertThatNullPointerException().isThrownBy(() -> new User(null, passwordHash, role));
        assertThatNullPointerException().isThrownBy(() -> new User(email, null, role));
        assertThatNullPointerException().isThrownBy(() -> new User(email, passwordHash, null));
    }
}
