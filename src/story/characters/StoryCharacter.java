package story.characters;

import java.util.Objects;
import java.util.UUID;

import story.model.Appearance;
import story.model.Emotion;
import story.model.FamilyEvent;

public abstract class StoryCharacter {

    private final UUID id;
    private final String name;
    private final Appearance appearance;
    private Emotion emotion;

    protected StoryCharacter(String name, Appearance appearance, Emotion emotion) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                "Character name cannot be empty"
            );
        }

        this.id = UUID.randomUUID();
        this.name = name;
        this.appearance = Objects.requireNonNull(
            appearance,
            "Appearance cannot be null"
        );
        this.emotion = Objects.requireNonNull(
            emotion,
            "Emotion cannot be null"
        );
    }

    public String getName() {
        return name;
    }

    public Appearance getAppearance() {
        return appearance;
    }

    public Emotion getEmotion() {
        return emotion;
    }

    protected void setEmotion(Emotion emotion) {
        this.emotion = Objects.requireNonNull(
            emotion,
            "Emotion cannot be null"
        );
    }

    public abstract void reactTo(FamilyEvent event);

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof StoryCharacter other)) {
            return false;
        }

        return id.equals(other.id);
    }

    @Override
    public final int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
            + "{name='" + name
            + "', emotion=" + emotion
            + ", appearance=" + appearance;
    }
}
