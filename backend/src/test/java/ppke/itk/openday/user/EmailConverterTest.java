package ppke.itk.openday.user;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class EmailConverterTest {

    private final EmailConverter emailConverter = new EmailConverter();

    @Test
    public void convertsNullToNull() {
        assertThat(emailConverter.convertToDatabaseColumn(null)).isNull();
        assertThat(emailConverter.convertToEntityAttribute(null)).isNull();
    }

    @Test
    public void convertsEmailToString() {
        String exampleString = "firstname.lastname@example.com";
        assertThat(emailConverter.convertToDatabaseColumn(Email.of(exampleString)))
                .isEqualTo(exampleString);
    }

    @Test
    public void convertsStringToEmail() {
        String exampleString = "firstname.lastname@example.com";
        Email exampleEmail = Email.of(exampleString);
        assertThat(emailConverter.convertToEntityAttribute(exampleString))
                .isEqualTo(exampleEmail);
    }
}
