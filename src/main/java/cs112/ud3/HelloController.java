package cs112.ud3;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/** Connects the High Card controls to the game model. */
public class HelloController {
    @FXML
    private TextField playerNameField;
    @FXML
    private Label playerNameLabel;
    @FXML
    private Label playerCardLabel;
    @FXML
    private Label computerCardLabel;
    @FXML
    private Label playerScoreLabel;
    @FXML
    private Label computerScoreLabel;
    @FXML
    private Label statusLabel;
    @FXML
    private Button dealButton;

    private HighCardGame game;

    /** Starts a fresh game when the name is valid. */
    @FXML
    private void onNewGame() {
        try {
            game = new HighCardGame(playerNameField.getText());
        } catch (IllegalArgumentException exception) {
            statusLabel.setText(exception.getMessage());
            return;
        }

        playerNameLabel.setText(game.getPlayer().getName());
        playerCardLabel.setText("?");
        computerCardLabel.setText("?");
        updateScores();
        statusLabel.setText("New game started. Ready to deal.");
        dealButton.setDisable(false);
    }

    /** Plays a round and displays its outcome and the overall result on the last deal. */
    @FXML
    private void onDeal() {
        if (game == null || !game.playRound()) {
            return;
        }

        playerCardLabel.setText(game.getPlayerCard().toString());
        computerCardLabel.setText(game.getComputerCard().toString());
        updateScores();

        String message = "Round " + game.getRoundsPlayed() + ": " + game.getRoundMessage();
        if (game.isGameOver()) {
            message += "\n" + game.getFinalResult();
            dealButton.setDisable(true);
        }
        statusLabel.setText(message);
    }

    /** Updates the two score labels from the game. */
    private void updateScores() {
        playerScoreLabel.setText("Score: " + game.getPlayer().getScore());
        computerScoreLabel.setText("Score: " + game.getComputer().getScore());
    }
}
