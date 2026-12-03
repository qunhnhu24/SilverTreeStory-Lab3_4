
package story.characters;

import java.util.Objects;
import java.util.Random;

import story.interfaces.BeautyEvaluator;
import story.model.Appearance;
import story.model.Emotion;
import story.model.FamilyEvent;

public final class StepMother extends Queen
        implements BeautyEvaluator {

    private int jealousy;
    private int fearLevel;
    private int dislikeLevel;
    private boolean perceivedPublicOpinion;
    private boolean believesPrincessPrettier;
    private int mistreatmentCount;

    public StepMother(String name, Appearance appearance, int reignYears, int jealousy) {

        super(name, appearance, Emotion.CALM, reignYears);

        if (jealousy < 0 || jealousy > 100) {
            throw new IllegalArgumentException(
                "Jealousy must be between 0 and 100"
            );
        }

        this.jealousy = jealousy;
        this.fearLevel = 0;
        this.dislikeLevel = 0;
        this.perceivedPublicOpinion = false;
        this.believesPrincessPrettier = false;
        this.mistreatmentCount = 0;

        updateEmotion();
    }

    private void updateEmotion() {
        if (jealousy >= 80) {
            setEmotion(Emotion.ANGRY);
        } else if (jealousy >= 30) {
            setEmotion(Emotion.JEALOUS);
        } else {
            setEmotion(Emotion.CALM);
        }
    }

    @Override
    public int evaluateBeauty(StoryCharacter character) {
        Objects.requireNonNull(character);

        return character.getAppearance().beautyScore();
    }

    public void compareWith(Princess princess, Random random) {
        Objects.requireNonNull(princess);
        Objects.requireNonNull(random);

        int myBeauty = evaluateBeauty(this);
        int princessBeauty = evaluateBeauty(princess);

        int change;

        if (princessBeauty > myBeauty) {
            change = 10 + random.nextInt(11);
        } 
        else if (princessBeauty == myBeauty) {
            change = random.nextInt(6);
        } 
        else {
            change = -(5 + random.nextInt(6));
        }

        jealousy = Math.max(0, Math.min(100, jealousy + change));

        updateEmotion();
    }

    public void fearRival(Princess princess) {
        Objects.requireNonNull(princess);

        int myBeauty = evaluateBeauty(this);
        int princessBeauty = evaluateBeauty(princess);

        if (princessBeauty > myBeauty) {
            fearLevel = Math.min(100, fearLevel + 25);
        } 
        else {
            fearLevel = Math.min(100, fearLevel + 5);
        }
    }

    public void dislike(Princess princess) {
        Objects.requireNonNull(princess);

        int facialBeauty = princess.getAppearance().facialBeauty();

        int change = 10 + facialBeauty / 10;

        dislikeLevel = Math.min(100, dislikeLevel + change);
    }

    public void questionBeauty(Princess princess) {
        Objects.requireNonNull(princess);

        int myBeauty = evaluateBeauty(this);
        int princessBeauty = evaluateBeauty(princess);

        believesPrincessPrettier = princessBeauty > myBeauty;

        perceivedPublicOpinion = believesPrincessPrettier || fearLevel >= 60;

        if (believesPrincessPrettier) {
            jealousy = Math.min(100, jealousy + 5);
            updateEmotion();
        }
    }

    public void mistreat(Princess princess) {
        Objects.requireNonNull(princess);

        if (jealousy >= 60 || dislikeLevel >= 40) {
            int amount = Math.max(1, (jealousy + dislikeLevel) / 10);

            princess.sufferMistreatment(amount);
            mistreatmentCount++;
        }
    }

    @Override
    public void reactTo(FamilyEvent event) {
        Objects.requireNonNull(event);

        switch (event.type()) {
            case REMARRIAGE ->
                setEmotion(Emotion.HAPPY);

            case BEAUTY_COMPARISON ->
                updateEmotion();

            case FEAR_OF_RIVAL ->
                fearLevel = Math.min(100, fearLevel + event.intensity());

            case DISLIKE ->
                dislikeLevel = Math.min(100, dislikeLevel + event.intensity());

            case HUMILIATION -> {
                jealousy = Math.min(100, jealousy + event.intensity() / 4);
                updateEmotion();
            }

            default -> {}
        }
    }

    @Override
    public String toString() {
        return super.toString()
            + ", jealousy=" + jealousy
            + ", fearLevel=" + fearLevel
            + ", dislikeLevel=" + dislikeLevel
            + ", perceivedPublicOpinion="
            + perceivedPublicOpinion
            + ", believesPrincessPrettier="
            + believesPrincessPrettier
            + ", mistreatmentCount=" + mistreatmentCount
            + "}";
    }
}

