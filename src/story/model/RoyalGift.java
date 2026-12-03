package story.model;

import java.util.UUID;

public final class RoyalGift {

    private final UUID id;
    private final String title;
    private final int happinessBonus;
    private boolean opened;

    public RoyalGift(String title, int happinessBonus) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException(
                "Gift title cannot be empty"
            );
        }

        if (happinessBonus < 0 || happinessBonus > 100) {
            throw new IllegalArgumentException(
                "Happiness bonus must be between 0 and 100"
            );
        }

        this.id = UUID.randomUUID();
        this.title = title;
        this.happinessBonus = happinessBonus;
        this.opened = false;
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getHappinessBonus() {
        return happinessBonus;
    }

    public boolean isOpened() {
        return opened;
    }

    public int open() {
        if (opened) {
            return 0;
        }

        opened = true;
        return happinessBonus;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof RoyalGift other)) {
            return false;
        }

        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "RoyalGift{"
                + "id=" + id
                + ", title='" + title + "'"
                + ", happinessBonus=" + happinessBonus
                + ", opened=" + opened
                + "}";
    }
}
