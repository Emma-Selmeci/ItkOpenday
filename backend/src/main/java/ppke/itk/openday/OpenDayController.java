package ppke.itk.openday;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/open-days")
public class OpenDayController {
    private final OpenDayRepository openDayRepository;
    private final LabTourRepository labTourRepository;

    public OpenDayController(
            OpenDayRepository openDayRepository,
            LabTourRepository labTourRepository
    ) {
        this.openDayRepository = openDayRepository;
        this.labTourRepository = labTourRepository;
    }

    @GetMapping
    public List<OpenDayResponse> getOpenDays() {
        return openDayRepository.findAll().stream()
                .map(day -> new OpenDayResponse(
                        day.getId(),
                        day.getDate()
                )).toList();
    }

    @GetMapping("/{openDayId}/tours")
    public List<LabTourResponse> getToursByOpenDay(
            @PathVariable Long openDayId
    ) {
        if(!openDayRepository.existsById(openDayId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No such open day"
            );
        }

        return labTourRepository
                .findByOpenDayId(openDayId).stream()
                .map(tour -> new LabTourResponse(
                        tour.getId(),
                        tour.getStartsAt(),
                        tour.getCapacity()
                )).toList();
    }

    public record OpenDayResponse(
        Long id, LocalDate date
    ) {}

    public record LabTourResponse(
        Long id, LocalDateTime startsAt, int capacity
    ) {}
}
