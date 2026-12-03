package story.model;

import java.util.ArrayList;
import java.util.Objects;

import story.characters.Mother;
import story.characters.Queen;
import story.characters.StoryCharacter;
import story.exceptions.MarriageException;

public class RoyalFamily {

    private final ArrayList<StoryCharacter> members;
    private Mother mother;
    private Queen queen;

    public RoyalFamily() {
        this.members = new ArrayList<>();
        this.mother = null;
        this.queen = null;
    }

    public void addMember(StoryCharacter character) {
        Objects.requireNonNull(
            character,
            "Character cannot be null"
        );

        if (character instanceof Mother m && !m.isAlive()) {
            throw new IllegalStateException(
                "Cannot add a deceased mother"
            );
        }

        if (!members.contains(character)) {
            members.add(character);
        }
    }

    public void registerMother(Mother mother) {
        Objects.requireNonNull(
            mother,
            "Mother cannot be null"
        );

        if (this.mother != null) {
            throw new IllegalStateException(
                "Mother is already registered"
            );
        }

        if (queen != null) {
            throw new IllegalStateException(
                "The family already has a queen"
            );
        }

        if (!mother.isAlive()) {
            throw new IllegalStateException(
                "Cannot register a deceased mother"
            );
        }

        this.mother = mother;
        this.queen = mother;

        addMember(mother);
    }

    public void recordMotherDeath() {
        if (mother == null) {
            throw new IllegalStateException(
                "Mother has not been registered"
            );
        }

        if (!mother.isAlive()) {
            throw new IllegalStateException(
                "Mother is already deceased"
            );
        }

        mother.die();

        members.remove(mother);

        if (queen == mother) {
            queen = null;
        }
    }

    public void appointQueen(Queen newQueen)
            throws MarriageException {

        if (newQueen == null) {
            throw new MarriageException(
                "New queen cannot be null"
            );
        }

        if (mother == null) {
            throw new MarriageException(
                "The first queen has not been registered"
            );
        }

        if (mother.isAlive()) {
            throw new MarriageException(
                "The king already has a living wife"
            );
        }

        if (queen != null) {
            throw new MarriageException(
                "The king is already married"
            );
        }

        if (newQueen == mother) {
            throw new MarriageException(
                "Cannot remarry the deceased mother"
            );
        }

        this.queen = newQueen;
        addMember(newQueen);
    }

    public boolean isMarried() {
        return queen != null;
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj;
    }

    @Override
    public int hashCode() {
        return System.identityHashCode(this);
    }

    @Override
    public String toString() {
        return "RoyalFamily{"
                + "membersCount=" + members.size()
                + ", mother="
                + (mother == null ? "none" : mother.getName())
                + ", queen="
                + (queen == null ? "none" : queen.getName())
                + ", married=" + isMarried()
                + "}";
    }
}
