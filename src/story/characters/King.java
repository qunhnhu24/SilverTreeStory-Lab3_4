package story.characters;

import java.util.Objects;

import story.exceptions.MarriageException;
import story.model.Appearance;
import story.model.Emotion;
import story.model.FamilyEvent;
import story.model.RoyalFamily;
import story.model.RoyalGift;

public final class King extends StoryCharacter {

    private int careLevel;
    private int loveLevel;
    private boolean wantsToRemarry;

    public King(String name, Appearance appearance, int careLevel, int loveLevel) {

        super(name, appearance, Emotion.CALM);

        if (careLevel < 0 || careLevel > 100) {
            throw new IllegalArgumentException(
                "Care level must be between 0 and 100"
            );
        }

        if (loveLevel < 0 || loveLevel > 100) {
            throw new IllegalArgumentException(
                "Love level must be between 0 and 100"
            );
        }

        this.careLevel = careLevel;
        this.loveLevel = loveLevel;
        this.wantsToRemarry = false;
    }

    public void careFor(Princess princess, int amount) {
        Objects.requireNonNull(princess, "Princess cannot be null");

        if (amount < 0 || amount > 100) {
            throw new IllegalArgumentException(
                "Care amount must be between 0 and 100"
            );
        }

        int effectiveCare = amount * careLevel * loveLevel / 10000;

        princess.receiveCare(effectiveCare);
    }

    public void giveGift(Princess princess, RoyalGift gift) {
        Objects.requireNonNull(princess, "Princess cannot be null");
        Objects.requireNonNull(gift, "Gift cannot be null");

        princess.receiveGift(gift);
    }

    public void decideToRemarry() {
        wantsToRemarry = true;
    }

    public void remarry(Queen queen, RoyalFamily family)
            throws MarriageException {

        if (queen == null) {
            throw new MarriageException(
                "Queen cannot be null"
            );
        }

        if (family == null) {
            throw new MarriageException(
                "Royal family cannot be null"
            );
        }

        if (!wantsToRemarry) {
            throw new MarriageException(
                "The king has not decided to remarry"
            );
        }

        family.appointQueen(queen);

        wantsToRemarry = false;
        setEmotion(Emotion.HAPPY);
    }

    @Override
    public void reactTo(FamilyEvent event) {
        Objects.requireNonNull(event, "Event cannot be null");

        switch (event.type()) {
            case MOTHER_DEATH -> setEmotion(Emotion.SAD);

            case CARE, GIFT -> setEmotion(Emotion.HAPPY);

            case REMARRIAGE_DECISION -> decideToRemarry();

            case REMARRIAGE -> setEmotion(Emotion.HAPPY);

            case HUMILIATION -> setEmotion(Emotion.ANGRY);

            default -> {}
        }
    }

    @Override
    public String toString() {
        return super.toString()
            + ", careLevel=" + careLevel
            + ", loveLevel=" + loveLevel
            + ", wantsToRemarry=" + wantsToRemarry
            + "}";
    }
}
