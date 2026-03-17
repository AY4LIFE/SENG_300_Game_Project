package ca.ucalgary.seng300;

// The base class every screen controller extends
// Gives all controllers the same structure and shared references
public abstract class BaseController {

    // Access to ScreenManager so any controller can switch screens or show alerts
    protected ScreenManager screenManager;

    // Access to the logged in player so any controller can show or use their info
    // Placeholder: protected Player player;

    // Called by ScreenManager when the screen is loaded
    public void setScreenManager(ScreenManager screenManager) {
        this.screenManager = screenManager;
    }

    // Uncomment once platform team implements Player
    // Placeholder: public void setPlayer(Player player) { this.player = player; }

    // JavaFX calls this automatically once the .fxml file finishes loading
    // Override this to set up any default UI state when the screen first builds
    public void initialize() {
        // override in each controller if needed
    }

    // ScreenManager calls this every time the screen becomes active
    // Override this to clear old data and load fresh data each visit
    public void onNavigatedTo(Object data) {
        // override in each controller if needed
    }
}
