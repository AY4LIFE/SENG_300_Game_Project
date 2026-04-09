package ca.ucalgary.seng300;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.util.Duration;

import java.util.List;

/**
 * Compact lobby chat with polling. Shows system lines (forfeit) and user/opponent bubbles.
 */
public class LobbyChatPanelController extends BaseController {

    @FXML
    private ScrollPane chatScroll;

    @FXML
    private VBox messagesBox;

    @FXML
    private TextField messageField;

    private Timeline pollTimeline;
    private int lobbyId = -1;
    private int displayedUpToIndex = 0;

    public void attach(ScreenManager sm, Player currentPlayer, int lobbyId) {
        setScreenManager(sm);
        setPlayer(currentPlayer);
        startLobbyChat(lobbyId);
    }

    public void startLobbyChat(int lobbyId) {
        stop();
        this.lobbyId = lobbyId;
        displayedUpToIndex = 0;
        messagesBox.getChildren().clear();
        ClientHandler ch = screenManager != null ? screenManager.getClientHandler() : null;
        if (ch == null) {
            return;
        }
        new Thread(() -> {
            List<String> lines = ch.requestLobbyChatLines(lobbyId);
            Platform.runLater(() -> {
                applyLines(lines, false);
                displayedUpToIndex = lines != null ? lines.size() : 0;
                beginPolling();
            });
        }).start();
    }

    private void beginPolling() {
        pollTimeline = new Timeline(new KeyFrame(Duration.millis(750), e -> poll()));
        pollTimeline.setCycleCount(Timeline.INDEFINITE);
        pollTimeline.play();
        poll();
    }

    public void stop() {
        if (pollTimeline != null) {
            pollTimeline.stop();
            pollTimeline = null;
        }
        lobbyId = -1;
    }

    @FXML
    void sendPressed() {
        if (screenManager == null || messageField == null) {
            return;
        }
        String text = messageField.getText().trim();
        if (text.isEmpty() || lobbyId < 0) {
            return;
        }
        ClientHandler ch = screenManager.getClientHandler();
        if (ch == null) {
            return;
        }
        messageField.clear();
        new Thread(() -> ch.sendLobbyChatMessage(lobbyId, text)).start();
    }

    private void poll() {
        if (screenManager == null || lobbyId < 0) {
            return;
        }
        ClientHandler ch = screenManager.getClientHandler();
        if (ch == null) {
            return;
        }
        new Thread(() -> {
            List<String> lines = ch.requestLobbyChatLines(lobbyId);
            Platform.runLater(() -> applyLines(lines, true));
        }).start();
    }

    /**
     * @param allowForfeitNavigation when false (initial history), GAME_FORFEIT is shown but does not navigate away
     *                                — avoids a feedback loop when re-opening the lobby after a forfeit.
     */
    private void applyLines(List<String> lines, boolean allowForfeitNavigation) {
        if (lines == null) {
            return;
        }
        String myName = screenManager.getCurrentPlayer() != null ? screenManager.getCurrentPlayer().getUsername() : "";

        for (int i = displayedUpToIndex; i < lines.size(); i++) {
            String line = lines.get(i);
            String[] up = line.split("\\|", 2);
            if (up.length < 2) {
                continue;
            }
            String user = up[0];
            String msg = up[1];

            if ("__SYSTEM__".equals(user) && msg.startsWith("GAME_FORFEIT;")) {
                String[] parts = msg.split(";", 3);
                if (parts.length >= 3) {
                    String winner = parts[1];
                    String loser = parts[2];
                    appendSystemLine("Match ended: " + loser + " forfeited. " + winner + " wins.");
                    if (allowForfeitNavigation) {
                        displayedUpToIndex = lines.size();
                        onForfeitChatLine(winner, loser);
                        return;
                    }
                    continue;
                }
            }

            boolean isUser = user.equals(myName);
            boolean system = "__SYSTEM__".equals(user);
            if (system) {
                appendSystemLine(msg);
            } else {
                displayBubble(user + ": " + msg, isUser);
            }
        }
        displayedUpToIndex = lines.size();
        if (chatScroll != null) {
            chatScroll.setVvalue(1.0);
        }
    }

    private void onForfeitChatLine(String winner, String loser) {
        final int lid = lobbyId;
        stop();
        ClientHandler ch = screenManager.getClientHandler();
        Player p = screenManager.getCurrentPlayer();
        if (ch != null && p != null) {
            new Thread(() -> {
                ch.syncPlayerStats(p);
                Platform.runLater(() -> screenManager.switchTo("MatchmakingRoom", Integer.valueOf(lid)));
            }).start();
        } else {
            screenManager.switchTo("MatchmakingRoom", Integer.valueOf(lid));
        }
    }

    private void appendSystemLine(String text) {
        Label lab = new Label(text);
        lab.setWrapText(true);
        lab.setMaxWidth(360);
        lab.setFont(Font.font("Comic Sans MS", 13));
        lab.setTextFill(Color.web("#aed581"));
        HBox row = new HBox(lab);
        row.setAlignment(Pos.CENTER);
        messagesBox.getChildren().add(row);
    }

    private void displayBubble(String text, boolean userOrSystem) {
        HBox row = new HBox();
        row.setMaxWidth(Double.MAX_VALUE);
        Label lab = new Label(text);
        lab.setWrapText(true);
        lab.setMaxWidth(280);
        lab.setFont(Font.font("Comic Sans MS", 12));
        if (userOrSystem) {
            row.setAlignment(Pos.CENTER_RIGHT);
            lab.setStyle("-fx-background-color: #ff7aa8; -fx-padding: 6 10; -fx-background-radius: 10;");
            lab.setTextFill(Color.WHITE);
        } else {
            row.setAlignment(Pos.CENTER_LEFT);
            lab.setStyle("-fx-background-color: #ffdf00; -fx-padding: 6 10; -fx-background-radius: 10;");
            lab.setTextFill(Color.BLACK);
        }
        row.getChildren().add(lab);
        messagesBox.getChildren().add(row);
    }
}
