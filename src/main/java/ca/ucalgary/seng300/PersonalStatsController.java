package ca.ucalgary.seng300;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class PersonalStatsController extends BaseController {

    @FXML
    private Button BacktoHomeButton;

    @FXML
    private Button LeaderboardButton;

    @FXML
    private Button LogoutButton;

    @FXML
    private TableColumn<PersonalStatsEntry, Integer> LossesColumn;


    @FXML
    private TableColumn<PersonalStatsEntry, Integer> MatchesPlayedColumn;

    @FXML
    private Button ProfileButton;

    @FXML
    private Button SettingsButton;

    @FXML
    private Button RefreshButton;

    @FXML
    private TableView<PersonalStatsEntry> TableView;

    @FXML
    private TableColumn<PersonalStatsEntry, Double> WinRateColumn;

    @FXML
    private TableColumn<PersonalStatsEntry, Integer> WinsColumn;

    public static class PersonalStatsEntry {
        private final SimpleStringProperty username;
        private final SimpleIntegerProperty wins;
        private final SimpleIntegerProperty losses;
        private final SimpleIntegerProperty matchesPlayed;
        private final SimpleDoubleProperty winRate;

        public PersonalStatsEntry(int position, String username,int wins, int losses, int matchesPlayed, double winRate) {
            this.username = new SimpleStringProperty(username);
            this.wins = new SimpleIntegerProperty(wins);
            this.losses = new SimpleIntegerProperty(losses);
            this.matchesPlayed = new SimpleIntegerProperty(matchesPlayed);
            this.winRate = new SimpleDoubleProperty(winRate);
        }

        public String getUsername() { return username.get(); }
        public int getWins() { return wins.get(); }
        public int getLosses() { return losses.get(); }
        public int getMatchesPlayed() { return matchesPlayed.get(); }
        public double getWinRate() { return winRate.get(); }
    }

    @Override
    public void initialize() {
        WinsColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getWins()).asObject());
        LossesColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getLosses()).asObject());
        WinRateColumn.setCellValueFactory(data ->
                new SimpleDoubleProperty(data.getValue().getWinRate()).asObject());
        MatchesPlayedColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getMatchesPlayed()).asObject());
    }

    @Override
    public void onNavigatedTo(Object data) {
        loadPersonalStats();
    }

    //TODO(Integration): finish coding extracting data from the database and displaying it onto the GUI. Should be similar logic to loading stats from LeaderboardController
    private void loadPersonalStats() {
        //request stats from the database and try to load it
        new Thread(() -> {
            ObservableList<PersonalStatsController.PersonalStatsEntry> rows = FXCollections.observableArrayList(); //define the rows that will contain each of the data points

            TableView.setItems(rows);
        }).start();
    }

    @FXML
    void RefreshButtonPressed(ActionEvent event) {
        loadPersonalStats();
    }

    @FXML
    void BacktoHomeButtonPressed(ActionEvent event) {
        screenManager.switchTo("Homepage");
    }

    @FXML
    void LeaderboardButton(ActionEvent event) {
        screenManager.switchTo("Leaderboard");
    }

    @FXML
    void LogoutButtonPressed(ActionEvent event) {
        screenManager.switchTo("mainLogin");
    }

    @FXML
    void ProfileButtonPressed(ActionEvent event) {
        screenManager.switchTo("Profile");
    }

    @FXML
    void SettingsButtonPressed(ActionEvent event) {
        screenManager.switchTo("settings");
    }

}

