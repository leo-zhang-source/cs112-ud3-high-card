package cs112.ud3;

/** Provides the deck, players, and round entry point for a card game. */
public abstract class CardGame {
    private final Deck deck;
    private final Player player;
    private final Player computer;

    /** Starts a game with two players and a shuffled deck. */
    protected CardGame(String playerName) {
        player = new Player(playerName, 0);
        computer = new Player("Computer", 0);
        deck = new Deck();
    }

    /** Runs the next round using the rules of this game. */
    public boolean playRound() {
        if (isGameOver()) {
            return false;
        }
        playNextRound();
        return true;
    }

    /** Carries out a round according to the subclass's rules. */
    protected abstract void playNextRound();

    /** Returns whether the game can no longer play a round. */
    public abstract boolean isGameOver();

    /** Deals the next card from the deck. */
    protected Card dealCard() {
        return deck.dealCard();
    }

    /** Returns the number of cards still in the deck. */
    protected int getRemainingCards() {
        return deck.getRemainingCards();
    }

    /** Adds one point to the player's score. */
    protected void awardPlayerPoint() {
        player.addPoint();
    }

    /** Adds one point to the computer's score. */
    protected void awardComputerPoint() {
        computer.addPoint();
    }

    /** Returns a copy of the player's current name and score. */
    public Player getPlayer() {
        return new Player(player);
    }

    /** Returns a copy of the computer's current name and score. */
    public Player getComputer() {
        return new Player(computer);
    }
}
