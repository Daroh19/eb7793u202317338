package com.coldchain.storage.platform.u202317338.storage.domain.model.events;
import com.coldchain.storage.platform.u202317338.shared.domain.model.ValueObjects.StorageCapacity;
import java.time.LocalDateTime;

public record StorageBookingCreatedEvent(
        Long roomId,
        Long bookingId,
        StorageCapacity requestedCapacity,
        LocalDateTime requestedAt

) {
}
