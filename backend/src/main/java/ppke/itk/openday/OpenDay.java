package ppke.itk.openday;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "open_day")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OpenDay {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "event_date", nullable = false)
    private LocalDate date;

    public OpenDay(LocalDate date) {
        this.date = date;
    }
}
