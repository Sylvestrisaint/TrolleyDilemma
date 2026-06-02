import javafx.scene.layout.BorderPane;

public class PaneOrganizer {
    private BorderPane root;

    public PaneOrganizer() {
        this.root = new BorderPane();
        new Game(this);
    }

    public BorderPane getRoot() { return this.root; }
    
    public void showScreen(BorderPane pane) { this.root.setCenter(pane);}
}
