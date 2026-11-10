package ppke.itk.openday;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Objects;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(
        name = "tour_stop",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"lab_tour_id", "stop_order"}
                )
        }
)
public class TourStop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "lab_tour_id", nullable = false)
    private LabTour labTour;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "lab_id", nullable = false)
    private Lab lab;

    @Column(name = "stop_order", nullable = false)
    private int stopOrder;

    public TourStop(LabTour labTour, Lab lab, int stopOrder) {
        this.labTour = Objects.requireNonNull(labTour, "TourStop must belong to a LabTour!");
        this.lab = Objects.requireNonNull(lab, "TourStop must be at a Lab!");

        if (stopOrder < 1) {
            throw new IllegalArgumentException("Stop order must be positive");
        }

        this.stopOrder = stopOrder;
    }
}