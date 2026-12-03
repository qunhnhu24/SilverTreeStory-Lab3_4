
package story.scenario;

import java.util.Objects;
import java.util.Random;

import story.characters.King;
import story.characters.Mother;
import story.characters.Princess;
import story.characters.StepMother;
import story.exceptions.MarriageException;
import story.model.Appearance;
import story.model.EventType;
import story.model.FamilyEvent;
import story.model.RoyalFamily;
import story.model.RoyalGift;

public class StoryScenario {

    private final RoyalFamily family;
    private final Random random;

    public StoryScenario(RoyalFamily family, Random random) {
        this.family = Objects.requireNonNull(family);
        this.random = Objects.requireNonNull(random);
    }

    private FamilyEvent createFamilyEvent(
            EventType type, int intensity) {

        return new FamilyEvent(type, intensity);
    }

    public void play() {

        // 1. Create characters

        King king = new King(
            "King",
            new Appearance(65, 70, "Brown", "Blue"),
            85,
            95
        );

        Princess princess = new Princess(
            "Golden Tree",
            new Appearance(95, 98, "Golden", "Blue"),
            70
        );

        Mother mother = new Mother(
            "First Queen",
            new Appearance(80, 85, "Brown", "Blue"),
            10
        );

        StepMother stepMother = new StepMother(
            "Silver Tree",
            new Appearance(75, 80, "Silver", "Green"),
            0,
            65
        );

        // 2. Register the royal family

        family.addMember(king);
        family.addMember(princess);
        family.registerMother(mother);

        System.out.println("=== INITIAL FAMILY ===");
        System.out.println(family);

        // 3. The princess's mother dies

        System.out.println("\n=== MOTHER DEATH ===");

        family.recordMotherDeath();

        FamilyEvent deathEvent = createFamilyEvent(
            EventType.MOTHER_DEATH,
            30
        );

        king.reactTo(deathEvent);
        princess.reactTo(deathEvent);

        System.out.println(
            "The princess's mother has died."
        );

        printPrincessState(princess);

        // 4. The king cares for his daughter

        System.out.println("\n=== FATHER'S CARE ===");

        int careAmount = 20 + random.nextInt(21);

        king.careFor(princess, careAmount);

        FamilyEvent careEvent = createFamilyEvent(
            EventType.CARE,
            careAmount
        );

        king.reactTo(careEvent);

        System.out.println(
            "The king cares for his daughter."
        );

        printPrincessState(princess);

        // 5. The king gives her a gift

        System.out.println("\n=== ROYAL GIFT ===");

        RoyalGift gift = new RoyalGift(
            "Golden Necklace",
            20
        );

        king.giveGift(princess, gift);
        princess.openGift(gift);

        FamilyEvent giftEvent = createFamilyEvent(
            EventType.GIFT,
            gift.getHappinessBonus()
        );

        king.reactTo(giftEvent);

        System.out.println(
            "The princess opens " + gift.getTitle()
        );

        System.out.println(
            "Gift opened: " + gift.isOpened()
        );

        printPrincessState(princess);

        // 6. The king decides to remarry

        System.out.println("\n=== REMARRIAGE DECISION ===");

        FamilyEvent decisionEvent = createFamilyEvent(
            EventType.REMARRIAGE_DECISION,
            40
        );

        king.reactTo(decisionEvent);

        System.out.println(
            "The king decides to remarry."
        );

        // 7. The king marries Silver Tree

        System.out.println("\n=== REMARRIAGE ===");

        try {
            king.remarry(stepMother, family);

            FamilyEvent remarriageEvent = createFamilyEvent(
                EventType.REMARRIAGE,
                20
            );

            princess.reactTo(remarriageEvent);
            stepMother.reactTo(remarriageEvent);

            System.out.println(
                "Silver Tree becomes the new queen."
            );

        } catch (MarriageException e) {
            System.out.println(e.getMessage());
            return;
        }

        System.out.println(family);
        printPrincessState(princess);

        // 8. The stepmother compares beauty

        System.out.println("\n=== BEAUTY COMPARISON ===");

        stepMother.compareWith(princess, random);

        FamilyEvent beautyEvent = createFamilyEvent(
            EventType.BEAUTY_COMPARISON,
            30
        );

        stepMother.reactTo(beautyEvent);

        System.out.println(
            "Silver Tree compares her beauty with Golden Tree."
        );

        // 9. Fear and dislike

        System.out.println("\n=== FEAR AND DISLIKE ===");

        stepMother.fearRival(princess);

        stepMother.reactTo(createFamilyEvent(
            EventType.FEAR_OF_RIVAL,
            10
        ));

        stepMother.dislike(princess);

        stepMother.reactTo(createFamilyEvent(
            EventType.DISLIKE,
            10
        ));

        stepMother.questionBeauty(princess);

        System.out.println(
            "Silver Tree fears and dislikes the princess."
        );

        // 10. Repeated mistreatment

        System.out.println("\n=== DIFFICULT DAYS ===");

        int repetitions = 3 + random.nextInt(3);

        for (int i = 0; i < repetitions; i++) {

            stepMother.mistreat(princess);

            FamilyEvent humiliationEvent = createFamilyEvent(
                EventType.HUMILIATION,
                10 + random.nextInt(11)
            );

            stepMother.reactTo(humiliationEvent);

            System.out.println(
                "Mistreatment attempt " + (i + 1)
            );

            printPrincessState(princess);
        }

        // 11. Final state

        System.out.println("\n=== FINAL STATE ===");

        System.out.println(king);
        System.out.println(mother);
        System.out.println(stepMother);
        System.out.println(princess);
        System.out.println(family);
    }

    private void printPrincessState(Princess princess) {
        System.out.println(
            "Happiness: " + princess.getHappiness()
        );

        System.out.println(
            "Hardship: " + princess.getHardshipLevel()
        );

        System.out.println(
            "Emotion: " + princess.getEmotion()
        );
    }
}
