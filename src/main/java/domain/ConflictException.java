package domain;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Se lanza cuando una reserva de sala entra en conflicto: por solapamiento
 * de horario o por superar la capacidad maxima de la sala.
 */
public class ConflictException extends RuntimeException {

    private final String roomId;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;

    public ConflictException(String roomId, LocalDateTime startTime, LocalDateTime endTime) {
        super(String.format("Room %s is already reserved from %s to %s", roomId, startTime, endTime));
        this.roomId = Objects.requireNonNull(roomId, "Room ID cannot be null");
        this.startTime = Objects.requireNonNull(startTime, "Start time cannot be null");
        this.endTime = Objects.requireNonNull(endTime, "End time cannot be null");
    }

    public ConflictException(String roomId, int maxCapacity) {
        super(String.format("Room %s exceeds maximum capacity of %d attendees", roomId, maxCapacity));
        this.roomId = Objects.requireNonNull(roomId, "Room ID cannot be null");
        this.startTime = null;
        this.endTime = null;
    }

    public String getRoomId() {
        return roomId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    /** Indica si el conflicto fue por solapamiento de horario. */
    public boolean isTimeConflict() {
        return startTime != null && endTime != null;
    }

    /** Indica si el conflicto fue por superar la capacidad maxima. */
    public boolean isCapacityConflict() {
        return !isTimeConflict();
    }
}