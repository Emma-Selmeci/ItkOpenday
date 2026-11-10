package ppke.itk.openday;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "lab_tour")
public class LabTour {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "open_day_id", nullable = false)
    private OpenDay openDay;

    @Column(name = "starts_at", nullable = false)
    private LocalDateTime startsAt;

    @Column(nullable = false)
    private int capacity;

    public LabTour(OpenDay openDay, LocalDateTime startsAt, int capacity) {
        this.openDay = Objects.requireNonNull(openDay, "LabTour must belong to an OpenDay");
        this.startsAt = Objects.requireNonNull(startsAt);
        this.capacity = capacity;
    }
}
