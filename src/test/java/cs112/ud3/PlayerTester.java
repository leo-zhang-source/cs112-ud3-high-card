package cs112.ud3;

/**
 * Tests Player constructors, validation, copying, scoring, and string output.
 *
 * @author Leo Zhang
 * @version 1.0
 */
public class PlayerTester {
    private static int passed;
    private static int failed;

    /**
     * Runs all Player checks and exits with status 1 if any check fails.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        passed = 0;
        failed = 0;

        System.out.println("PlayerTester");

        // Default and full constructors.
        Player defaultPlayer = new Player();
        check("Default name", defaultPlayer.getName().equals("Player"));
        check("Default score", defaultPlayer.getScore() == 0);

        Player player = new Player("Leo", 3);
        check("Full constructor name", player.getName().equals("Leo"));
        check("Full constructor score", player.getScore() == 3);

        Player trimmed = new Player("  Leo  ", 0);
        check("Full constructor trims name", trimmed.getName().equals("Leo"));
        check("Full constructor accepts zero", trimmed.getScore() == 0);

        rejects("Constructor rejects null name", () -> new Player(null, 5));
        rejects("Constructor rejects empty name", () -> new Player("", 5));
        rejects("Constructor rejects blank name", () -> new Player(" \t\n ", 5));
        rejects("Constructor rejects negative score", () -> new Player("Leo", -1));

        // Copy constructor and independent objects.
        Player original = new Player("Leo", 4);
        Player copy = new Player(original);
        check("Copy is a separate object", copy != original);
        check("Copy name", copy.getName().equals("Leo"));
        check("Copy score", copy.getScore() == 4);
        original.setAll("Computer", 7);
        check("Copy survives original changes",
                copy.getName().equals("Leo") && copy.getScore() == 4);
        copy.setAll("Guest", 2);
        check("Original survives copy changes",
                original.getName().equals("Computer") && original.getScore() == 7);
        rejects("Copy constructor rejects null", () -> new Player((Player) null));

        // Name setter and preservation of previous state.
        player = new Player("Leo", 3);
        check("Name setter accepts a name", player.setName("  Alex  "));
        check("Name setter trims and keeps score",
                player.getName().equals("Alex") && player.getScore() == 3);
        check("Name setter rejects null", !player.setName(null));
        check("Null name leaves state unchanged",
                player.getName().equals("Alex") && player.getScore() == 3);
        check("Name setter rejects empty string", !player.setName(""));
        check("Empty name leaves state unchanged",
                player.getName().equals("Alex") && player.getScore() == 3);
        check("Name setter rejects whitespace", !player.setName(" \t\n "));
        check("Blank name leaves state unchanged",
                player.getName().equals("Alex") && player.getScore() == 3);

        // Score setter, including the allowed boundaries.
        check("Score setter accepts zero", player.setScore(0));
        check("Zero score keeps name",
                player.getScore() == 0 && player.getName().equals("Alex"));
        check("Score setter accepts positive value", player.setScore(8));
        check("Score getter shows the new value", player.getScore() == 8);
        check("Score setter rejects negative value", !player.setScore(-1));
        check("Negative score leaves state unchanged",
                player.getScore() == 8 && player.getName().equals("Alex"));
        check("Score setter rejects smallest int", !player.setScore(Integer.MIN_VALUE));
        check("Smallest int leaves score unchanged", player.getScore() == 8);
        check("Score setter accepts largest int", player.setScore(Integer.MAX_VALUE));
        check("Largest int is stored", player.getScore() == Integer.MAX_VALUE);

        // setAll must validate everything before changing either field.
        check("setAll accepts valid inputs", player.setAll("  Leo  ", 6));
        check("setAll stores trimmed name and score",
                player.getName().equals("Leo") && player.getScore() == 6);
        check("setAll rejects null name", !player.setAll(null, 9));
        check("Null setAll name preserves both fields",
                player.getName().equals("Leo") && player.getScore() == 6);
        check("setAll rejects empty name", !player.setAll("", 9));
        check("Empty setAll name preserves both fields",
                player.getName().equals("Leo") && player.getScore() == 6);
        check("setAll rejects whitespace name", !player.setAll(" \t ", 9));
        check("Blank setAll name preserves both fields",
                player.getName().equals("Leo") && player.getScore() == 6);
        check("setAll rejects negative score", !player.setAll("Changed", -1));
        check("Negative setAll score preserves both fields",
                player.getName().equals("Leo") && player.getScore() == 6);
        check("setAll rejects two invalid inputs", !player.setAll(null, -1));
        check("Two invalid inputs preserve both fields",
                player.getName().equals("Leo") && player.getScore() == 6);

        // Adding and resetting points, including integer overflow protection.
        player = new Player("Leo", 0);
        check("First point succeeds", player.addPoint());
        check("First point updates score", player.getScore() == 1);
        check("Second point succeeds", player.addPoint());
        check("Repeated points accumulate and keep name",
                player.getScore() == 2 && player.getName().equals("Leo"));
        player.resetScore();
        check("Reset clears score and keeps name",
                player.getScore() == 0 && player.getName().equals("Leo"));
        player.resetScore();
        check("Resetting zero keeps zero", player.getScore() == 0);
        player.setScore(Integer.MAX_VALUE - 1);
        check("Point up to largest int succeeds", player.addPoint());
        check("Score reaches largest int", player.getScore() == Integer.MAX_VALUE);
        check("Point beyond largest int is rejected", !player.addPoint());
        check("Overflow rejection preserves state",
                player.getScore() == Integer.MAX_VALUE && player.getName().equals("Leo"));
        player.resetScore();
        check("Reset works at largest int", player.getScore() == 0);

        // Value equality also works through Object references.
        Player first = new Player("Leo", 3);
        Player same = new Player("Leo", 3);
        check("Player equals itself", first.equals(first));
        check("Separate equal players", first.equals(same));
        check("Equality works in reverse", same.equals(first));
        check("Copy equals original", first.equals(new Player(first)));
        check("Different name is unequal", !first.equals(new Player("Alex", 3)));
        check("Different score is unequal", !first.equals(new Player("Leo", 4)));
        check("Different name and score are unequal", !first.equals(new Player("Alex", 4)));
        check("Name comparison is case-sensitive", !first.equals(new Player("leo", 3)));
        check("Null is unequal", !first.equals(null));
        Object firstAsObject = first;
        Object sameAsObject = same;
        check("Object reference uses Player equality", firstAsObject.equals(sameAsObject));
        check("Object equality works in reverse", sameAsObject.equals(firstAsObject));
        check("Object comparison rejects null", !firstAsObject.equals(null));
        check("Different object type is unequal", !first.equals("Leo"));
        check("Plain Object is unequal", !first.equals(new Object()));
        Player third = new Player("Leo", 3);
        check("Equality is transitive", first.equals(same)
                && same.equals(third) && first.equals(third));
        check("Equal players have equal hash codes", first.hashCode() == same.hashCode());
        same.addPoint();
        check("Equality reflects a score change", !first.equals(same));
        check("Object equality reflects a score change", !firstAsObject.equals(sameAsObject));

        // Exact string format.
        check("toString shows name and score", first.toString().equals("Leo: 3 points"));
        check("toString handles defaults",
                new Player().toString().equals("Player: 0 points"));

        System.out.println("RESULT: " + passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }

    /** Checks that an invalid constructor argument is rejected. */
    private static void rejects(String description, Runnable constructor) {
        try {
            constructor.run();
            check(description, false);
        } catch (IllegalArgumentException exception) {
            check(description, true);
        }
    }

    /**
     * Prints one check result and updates the appropriate counter.
     * @param description the behavior being checked
     * @param condition whether that behavior was correct
     */
    private static void check(String description, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + description);
        } else {
            failed++;
            System.out.println("FAIL: " + description);
        }
    }
}
