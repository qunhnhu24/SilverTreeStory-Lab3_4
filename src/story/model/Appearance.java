package story.model;

import java.util.Objects;

public record Appearance(int beautyScore, int facialBeauty, String hairColor, String eyeColor) {

    public Appearance {
        if (beautyScore < 0 || beautyScore > 100) {
            throw new IllegalArgumentException(
                "Beauty score must be between 0 and 100"
            );
        }

        if (facialBeauty < 0 || facialBeauty > 100) {
            throw new IllegalArgumentException(
                "Facial beauty must be between 0 and 100"
            );
        }

        Objects.requireNonNull(hairColor, "Hair color cannot be null");
        Objects.requireNonNull(eyeColor, "Eye color cannot be null");

        if (hairColor.isBlank() || eyeColor.isBlank()) {
            throw new IllegalArgumentException(
                "Hair color and eye color cannot be empty"
            );
        }
    }
}
