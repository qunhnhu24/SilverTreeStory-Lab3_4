package story.characters;

import story.model.Appearance;
import story.model.Emotion;
import story.model.FamilyEvent;

public abstract class Queen extends StoryCharacter {

    private final int reignYears;

    protected Queen(String name, Appearance appearance, Emotion emotion, int reignYears) {

        super(name, appearance, emotion);

        if (reignYears < 0) {
            throw new IllegalArgumentException(
                "Reign years cannot be negative"
            );
        }

        this.reignYears = reignYears;
    }

    public int getReignYears() {
        return reignYears;
    }

    @Override
    public abstract void reactTo(FamilyEvent event);

    @Override
    public String toString() {
        return super.toString()
            + ", reignYears=" + reignYears;
    }
}
