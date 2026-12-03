package story.model;

import java.util.Objects;

public record FamilyEvent(EventType type, int intensity) {

    public FamilyEvent {
        Objects.requireNonNull(type, "Event type cannot be null");

        if (intensity < 0 || intensity > 100) {
            throw new IllegalArgumentException(
                "Intensity must be between 0 and 100"
            );
        }
    }
}
