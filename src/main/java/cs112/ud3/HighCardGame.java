package cs112.ud3;

/** Runs High Card rounds and scores the higher of two cards. */
public class HighCardGame extends CardGame {
    private Card playerCard;
    private Card computerCard;
    private int roundsPlayed;
    private String roundMessage = "";

    /** Starts a High Card game with the given player name. */
    public HighCardGame(String playerName) {
        super(playerName);
    }

    /** Deals a card to each side and awards a point to the round winner. */
    @Override
    protected void playNextRound() {
        playerCard = dealCard();
        computerCard = dealCard();
        roundsPlayed++;

        int result = compareCards(playerCard, computerCard);
        if (result > 0) {
            awardPlayerPoint();
            roundMessage = "You win the round!";
        } else if (result < 0) {
            awardComputerPoint();
            roundMessage = "Computer wins the round.";
        } else {
            roundMessage = "Tie. No points this round.";
        }
    }

    /** Checks whether the deck can supply another pair of cards. */
    @Override
    public boolean isGameOver() {
        return getRemainingCards() < 2;
    }

    /** Compares the two ranks without considering their suits. */
    protected int compareCards(Card first, Card second) {
        return Integer.compare(rank(first), rank(second));
    }

    /** Converts the saved ace value to a rank above king. */
    private int rank(Card card) {
        int value = card.getValue();
        return value == 1 ? 14 : value;
    }

    /** Returns a copy of the player's last dealt card, or null before the first round. */
    public Card getPlayerCard() {
        return playerCard == null ? null : new Card(playerCard);
    }

    /** Returns a copy of the computer's last dealt card, or null before the first round. */
    public Card getComputerCard() {
        return computerCard == null ? null : new Card(computerCard);
    }

    /** Returns the number of completed rounds. */
    public int getRoundsPlayed() {
        return roundsPlayed;
    }

    /** Returns the outcome of the most recent round. */
    public String getRoundMessage() {
        return roundMessage;
    }

    /** Returns the final result, or an empty string while the game can continue. */
    public String getFinalResult() {
        if (!isGameOver()) {
            return "";
        }

        int playerScore = getPlayer().getScore();
        int computerScore = getComputer().getScore();
        if (playerScore > computerScore) {
            return "Final result: You win the game!";
        }
        if (playerScore < computerScore) {
            return "Final result: Computer wins the game.";
        }
        return "Final result: Tie game.";
    }
}
