package domain;

import java.time.LocalDateTime;
import java.util.Objects;

public record Reservation(
    Long id,
    String roomId,
    String userId,
    LocalDateTime startTime,
    LocalDateTime endTime,
    int attendeesCount
) {
    public Reservation {
        Objects.requireNonNull(roomId, "Room ID cannot be null");
        Objects.requireNonNull(userId, "User ID cannot be null");
        Objects.requireNonNull(startTime, "Start time cannot be null");
        Objects.requireNonNull(endTime, "End time cannot be null");

        if (attendeesCount <= 0 || attendeesCount > 10) {
            throw new IllegalArgumentException("Attendees count must be between 1 and 10");
        }

        if (startTime.isAfter(endTime) || startTime.isEqual(endTime)) {
            throw new IllegalArgumentException("Start time must be before end time");
        }
    }

    public boolean overlapsWith(Reservation other) {
        return this.startTime.isBefore(other.endTime) && other.startTime.isBefore(this.endTime);
    }
}