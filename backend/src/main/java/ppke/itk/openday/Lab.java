package ppke.itk.openday;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.apache.logging.log4j.util.Strings;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "lab")
public class Lab {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String location;

    private String description;

    public Lab(String location, String description) {
        if(Strings.isBlank(location)) {
            throw new IllegalArgumentException("Lab description cannot be blank!");
        }
        this.location = location;
        this.description = description;
    }
}
