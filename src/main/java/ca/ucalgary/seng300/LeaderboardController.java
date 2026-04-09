package ca.ucalgary.seng300;

import javafx.application.Platform;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.util.Callback;

import java.util.List;

public class LeaderboardController extends BaseController {

    public static class LeaderboardEntry {
        private final SimpleIntegerProperty position;
        private final SimpleStringProperty username;
        private final SimpleIntegerProperty wins;
        private final SimpleIntegerProperty losses;
        private final SimpleIntegerProperty matchesPlayed;
        private final SimpleDoubleProperty winRate;

        public LeaderboardEntry(int position, String username, int wins, int losses, int matchesPlayed, double winRate) {
            this.position = new SimpleIntegerProperty(position);
            this.username = new SimpleStringProperty(username);
            this.wins = new SimpleIntegerProperty(wins);
            this.losses = new SimpleIntegerProperty(losses);
            this.matchesPlayed = new SimpleIntegerProperty(matchesPlayed);
            this.winRate = new SimpleDoubleProperty(winRate);
        }

        public int getPosition() { return position.get(); }
        public String getUsername() { return username.get(); }
        public int getWins() { return wins.get(); }
        public int getLosses() { return losses.get(); }
        public int getMatchesPlayed() { return matchesPlayed.get(); }
        public double getWinRate() { return winRate.get(); }
    }

    @FXML
    private Button HomeButton;

    @FXML
    private Button LogoutButton;

    @FXML
    private TableColumn<LeaderboardEntry, Integer> LossesColumn;

    @FXML
    private TableColumn<LeaderboardEntry, Integer> MatchesPlayedColumn;

    @FXML
    private TableColumn<LeaderboardEntry, Integer> PositionColumn;

    @FXML
    private Button ProfileButton;

    @FXML
    private Button RefreshButton;

    @FXML
    private Button SettingsButton;

    @FXML
    private TableView<LeaderboardEntry> TableView;

    @FXML
    private TableColumn<LeaderboardEntry, String> UsernameColumn;

    @FXML
    private TableColumn<LeaderboardEntry, Double> WinRateColumn;

    @FXML
    private TableColumn<LeaderboardEntry, Integer> WinsColumn;

    @Override
    public void initialize() {
        PositionColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getPosition()).asObject());
        UsernameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getUsername()));
        WinsColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getWins()).asObject());
        LossesColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getLosses()).asObject());
        MatchesPlayedColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getMatchesPlayed()).asObject());
        WinRateColumn.setCellValueFactory(data ->
                new SimpleDoubleProperty(data.getValue().getWinRate()).asObject());
        WinRateColumn.setCellFactory(winRatePercentCellFactory());
    }

    private static Callback<TableColumn<LeaderboardEntry, Double>, TableCell<LeaderboardEntry, Double>> winRatePercentCellFactory() {
        return col -> new TableCell<>() {
            @Override
            protected void updateItem(Double rate, boolean empty) {
                super.updateItem(rate, empty);
                if (empty || rate == null) {
                    setText(null);
                } else {
                    setText(String.format("%.1f%%", rate * 100.0));
                }
            }
        };
    }

    @Override
    public void onNavigatedTo(Object data) {
        loadLeaderboard();
    }

    private void loadLeaderboard() {
        ClientHandler clientHandler = screenManager.getClientHandler();
        if (clientHandler == null) return;

        new Thread(() -> {
            List<String[]> entries = clientHandler.requestLeaderboard();
            Platform.runLater(() -> {
                if (entries == null) {
                    screenManager.showErrorAlert("Leaderboard", "Could not load leaderboard data.");
                    return;
                }
                ObservableList<LeaderboardEntry> rows = FXCollections.observableArrayList();
                for (int i = 0; i < entries.size(); i++) {
                    String[] e = entries.get(i);
                    if (e.length < 5) continue;
                    try {
                        rows.add(new LeaderboardEntry(
                                i + 1,
                                e[0],
                                Integer.parseInt(e[1]),
                                Integer.parseInt(e[2]),
                                Integer.parseInt(e[3]),
                                Double.parseDouble(e[4])
                        ));
                    } catch (NumberFormatException ex) {
                        System.out.println("[Leaderboard] Could not parse entry: " + ex.getMessage());
                    }
                }
                TableView.setItems(rows);
            });
        }).start();
    }

    @FXML
    void HomeButtonPressed(ActionEvent event) {
        screenManager.switchTo("Homepage");
    }

    @FXML
    void LogoutButtonPressed(ActionEvent event) {
        ClientHandler clientHandler = screenManager.getClientHandler();
        if (clientHandler != null) {
            clientHandler.disconnect();
        }
        screenManager.setClientHandler(null);
        screenManager.setCurrentPlayer(null);
        screenManager.switchTo("mainLogin");
    }

    @FXML
    void ProfileButtonPressed(ActionEvent event) {
        screenManager.switchTo("Profile");
    }

    @FXML
    void RefreshButtonPressed(ActionEvent event) {
        loadLeaderboard();
    }

    @FXML
    void SettingsButtonPressed(ActionEvent event) {
        screenManager.switchTo("settings");
    }

}
