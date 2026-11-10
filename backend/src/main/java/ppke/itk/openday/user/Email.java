package ppke.itk.openday.user;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.apache.logging.log4j.util.Strings;

import java.util.Locale;
import java.util.regex.Pattern;

@EqualsAndHashCode(of = "value")
public class Email {
    public static final int MAX_LENGTH = 254;
    public static final Pattern emailPattern = Pattern.compile(
            "^[A-Za-z0-9.!#$%&'*+/=?^_`{|}~-]+@[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?(?:\\.[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?)+$"
    );

    @Getter
    private final String value;

    private Email(String value) {
        this.value = value;
    }

    public static Email of(String value) {
        String normalizedValue = validateAndNormalizeValue(value);
        return new Email(normalizedValue);
    }

    private static String validateAndNormalizeValue(String value) {
        if(Strings.isBlank(value)) {
            throw new IllegalArgumentException("Email address cannot be blank");
        }
        String normalizedValue = value.trim().toLowerCase(Locale.ROOT);
        if(normalizedValue.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("Email cannot be longer than " + MAX_LENGTH + " characters");
        }
        if(!emailPattern.matcher(normalizedValue).matches()) {
            throw new IllegalArgumentException("Invalid email pattern");
        }
        return normalizedValue;
    }
}
