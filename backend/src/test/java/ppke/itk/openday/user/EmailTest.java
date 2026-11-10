package ppke.itk.openday.user;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class EmailTest {

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t", "\n"})
    public void rejectsBlankEmail(String email) {
        assertThatThrownBy(() -> Email.of(email))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    public void rejectsEmailExceedingMaximumLength() {
        int count = 255;
        String end = "@example.com";
        count -= end.length();
        StringBuilder emailString = new StringBuilder();
        while(count > 0) {
            emailString.append('a');
            count--;
        }
        emailString.append(end);

        assertThatThrownBy(() -> Email.of(emailString.toString()))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "firstname lastname@example.com",
            "firstname@lastname@example.com",
            "firstname.lastname",
            "firstname.lastname@",
            "firstname.lastname@example",
            "@example.com",
            "[]@example.com",
            "firstname.lastname@$%/.com",
            "firstname.lastname@example.$%/",
            "firstname@-example.com",
            "firstname@example-.com"
    })
    public void rejectsMalformedEmail(String email) {
        assertThatThrownBy(() -> Email.of(email))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    public void acceptsValidEmail() {
        String email = "firstname.lastname@example.com";
        assertThat(Email.of(email).getValue())
                .isEqualTo(email);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            " firstname.lastname@example.com",
            "firstname.lastname@example.com ",
            " firstname.lastname@example.com "
    })
    public void trimsEmail(String email) {
        assertThat(Email.of(email).getValue())
                .isEqualTo(email.trim());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "FIRSTNAME.LASTNAME@example.com",
            "firstname.lastname@EXAMPLE.COM",
            "FIRSTNAME.LASTNAME@EXAMPLE.COM"
    })
    public void normalizesEmailToLowercase(String email) {
        assertThat(Email.of(email).getValue())
                .isEqualTo(email.toLowerCase());
    }

    @Test
    public void normalizesEmailAddress() {
        assertThat(Email.of(" FIRSTNAME.LASTNAME@EXAMPLE.COM ").getValue())
                .isEqualTo("firstname.lastname@example.com");
    }

    @ParameterizedTest
    @CsvSource({
            "firstname.lastname@example.com, firstname.lastname@example.com",
            "' FIRSTNAME.LASTNAME@EXAMPLE.COM ', firstname.lastname@example.com"
    })
    public void normalizesEmailsConsistentlyForEqualityAndHashCode(String raw, String normalized) {
        Email rawEmail = Email.of(raw);
        Email normalizedEmail = Email.of(normalized);

        assertThat(rawEmail)
                .isEqualTo(normalizedEmail)
                .hasSameHashCodeAs(normalizedEmail);
    }
}
