package org.example.reservationsystem.reservations.availability;

import org.springframework.boot.availability.AvailabilityState;

public record CheckAvailabilityResponse(
        String message,
        AvailabilityStatus status
) {
}
