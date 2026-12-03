package story.characters;

import java.util.Objects;

import story.model.Appearance;
import story.model.Emotion;
import story.model.FamilyEvent;

public final class Mother extends Queen {

    private boolean alive;

    public Mother(String name, Appearance appearance, int reignYears) {

        super(name, appearance, Emotion.CALM, reignYears);

        this.alive = true;
    }

    public void die() {
        if (!alive) {
            throw new IllegalStateException(
                "Mother is already dead"
            );
        }

        alive = false;
        setEmotion(Emotion.SAD);
    }

    public boolean isAlive() {
        return alive;
    }

    @Override
    public void reactTo(FamilyEvent event) {
        Objects.requireNonNull(event, "Event cannot be null");

        if (!alive) {
            return;
        }

        switch (event.type()) {
            case CARE, GIFT -> setEmotion(Emotion.HAPPY);
            case HUMILIATION -> setEmotion(Emotion.SAD);
            default -> {}
        }
    }

    @Override
    public String toString() {
        return super.toString()
            + ", alive=" + alive
            + "}";
    }
}
