package org.example.reservationsystem.reservations.availability;

import org.example.reservationsystem.reservations.ReservationRepository;
import org.example.reservationsystem.reservations.ReservationStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.logging.Logger;

@Service
public class ReservationAvailabilityService {

    private final ReservationRepository repository;

    private static final Logger log = Logger.getLogger(ReservationAvailabilityService.class.getName());

    public ReservationAvailabilityService(ReservationRepository repository) {
        this.repository = repository;
    }

    public boolean isReservationAvailable(
            Long roomId,
            LocalDate startDate,
            LocalDate endDate
    ) {
        if (!endDate.isAfter(startDate)) {
            throw new IllegalArgumentException("End date must be after start date");
        }
        List<Long> conflictingIds = repository.findConflictReservationIds(
                roomId,
                startDate,
                endDate,
                ReservationStatus.APPROVED
        );
        if (conflictingIds.isEmpty()) {
            return true;
        }
        log.info("Conflict with: ids=" + conflictingIds);
        return false;
    }


}
