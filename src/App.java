import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        PaneOrganizer organizer = new PaneOrganizer();
        Scene scene = new Scene(organizer.getRoot(), Constants.PANE_WIDTH, Constants.PANE_HEIGHT);
        scene.getStylesheets().add(this.getClass().getResource("css/style.css").
                toExternalForm());
        stage.setMaxWidth(Constants.PANE_WIDTH);
        stage.setMaxHeight(Constants.PANE_HEIGHT);
        stage.setScene(scene);
        stage.setTitle("THE TROLLEY DILEMMA!");
        stage.show();
    }

    /*
     * Here is the mainline! No need to change this.
     */
    public static void main(String[] argv) {
        // launch is a method inherited from Application
        launch(argv);
    }
}
