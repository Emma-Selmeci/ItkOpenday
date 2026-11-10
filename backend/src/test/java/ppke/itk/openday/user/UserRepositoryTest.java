package ppke.itk.openday.user;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.dao.DataIntegrityViolationException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class UserRepositoryTest {

    @Autowired
    UserRepository userRepository;

    private static final String exampleEmailString = "firstname.lastname@example.com";

    @Test
    void savesUser() {
        User user = new User(
                Email.of(exampleEmailString),
                "hash",
                UserRole.CANDIDATE
        );

        userRepository.saveAndFlush(user);
        User retrieved = userRepository.findById(user.getId()).orElseThrow();

        assertThat(retrieved)
                .usingRecursiveComparison()
                .isEqualTo(user);
    }

    @Test
    void rejectsDuplicateEmail() {
        User first = new User(
                Email.of(exampleEmailString),
                "hash1",
                UserRole.CANDIDATE
        );

        User second = new User(
                Email.of(exampleEmailString),
                "hash2",
                UserRole.CANDIDATE
        );

        userRepository.saveAndFlush(first);

        assertThatThrownBy(() -> userRepository.saveAndFlush(second))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void returnsFalseWhenNoUserWithEmailExists() {
        assertThat(userRepository.existsByEmail(Email.of(exampleEmailString))).isFalse();
    }

    @Test
    void returnsTrueWhenUserWithEmailExists() {
        Email email = Email.of(exampleEmailString);

        User user = new User(
                email,
                "hash1",
                UserRole.CANDIDATE
        );

        userRepository.saveAndFlush(user);

        assertThat(userRepository.existsByEmail(email)).isTrue();
    }

    @Test
    void returnsFalseWhenUserWithDifferentEmailExists() {
        Email email = Email.of(exampleEmailString);
        Email differentEmail = Email.of("firstname.lastname@other.com");

        User user = new User(
                email,
                "hash1",
                UserRole.CANDIDATE
        );

        userRepository.saveAndFlush(user);

        assertThat(userRepository.existsByEmail(differentEmail)).isFalse();
    }
}
