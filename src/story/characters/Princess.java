package story.characters;

import java.util.ArrayList;
import java.util.Objects;

import story.model.Appearance;
import story.model.Emotion;
import story.model.FamilyEvent;
import story.model.RoyalGift;

public final class Princess extends StoryCharacter {

    private int happiness;
    private int hardshipLevel;
    private final ArrayList<RoyalGift> gifts;

    public Princess(String name, Appearance appearance, int happiness) {

        super(name, appearance, Emotion.CALM);

        if (happiness < 0 || happiness > 100) {
            throw new IllegalArgumentException(
                "Happiness must be between 0 and 100"
            );
        }

        this.happiness = happiness;
        this.hardshipLevel = 0;
        this.gifts = new ArrayList<>();

        updateEmotion();
    }

    private void updateEmotion() {
        if (happiness >= 70) {
            setEmotion(Emotion.HAPPY);
        } else if (happiness >= 40) {
            setEmotion(Emotion.CALM);
        } else {
            setEmotion(Emotion.SAD);
        }
    }

    public void receiveCare(int amount) {
        if (amount < 0 || amount > 100) {
            throw new IllegalArgumentException(
                "Care amount must be between 0 and 100"
            );
        }

        happiness = Math.min(100, happiness + amount);

        hardshipLevel = Math.max(0, hardshipLevel - amount / 2);

        updateEmotion();
    }

    public void receiveGift(RoyalGift gift) {
        Objects.requireNonNull(gift, "Gift cannot be null");

        if (!gifts.contains(gift)) {
            gifts.add(gift);
        }
    }

    public void openGift(RoyalGift gift) {
        Objects.requireNonNull(gift, "Gift cannot be null");

        if (!gifts.contains(gift)) {
            throw new IllegalArgumentException(
                "Princess does not own this gift"
            );
        }

        int bonus = gift.open();

        happiness = Math.min(100, happiness + bonus);

        updateEmotion();
    }

    public void sufferMistreatment(int amount) {
        if (amount < 0 || amount > 100) {
            throw new IllegalArgumentException(
                "Mistreatment amount must be between 0 and 100"
            );
        }

        happiness = Math.max(0, happiness - amount);

        hardshipLevel = Math.min(100, hardshipLevel + amount);

        updateEmotion();
    }

    @Override
    public void reactTo(FamilyEvent event) {
        Objects.requireNonNull(event, "Event cannot be null");

        switch (event.type()) {
            case MOTHER_DEATH -> {
                sufferMistreatment(event.intensity());
                setEmotion(Emotion.SAD);
            }
            case CARE ->
                receiveCare(event.intensity());

            case REMARRIAGE ->
                sufferMistreatment(event.intensity() / 2);

            case HUMILIATION ->
                sufferMistreatment(event.intensity());

            default -> {}
        }
    }

    public int getHappiness() {
        return happiness;
    }

    public int getHardshipLevel() {
        return hardshipLevel;
    }

    public ArrayList<RoyalGift> getGifts() {
        return new ArrayList<>(gifts);
    }

    @Override
    public String toString() {
        return super.toString()
            + ", happiness=" + happiness
            + ", hardshipLevel=" + hardshipLevel
            + ", giftsCount=" + gifts.size()
            + "}";
    }
}
