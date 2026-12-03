
package story;

import java.util.Random;

import story.model.RoyalFamily;
import story.scenario.StoryScenario;

public class Main {

    public static void main(String[] args) {

        RoyalFamily family = new RoyalFamily();

        Random random = new Random();

        StoryScenario scenario = new StoryScenario(
            family,
            random
        );

        scenario.play();
    }
}
