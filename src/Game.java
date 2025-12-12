import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class Game {
    private int level;
    private PaneOrganizer paneOrganizer;

    public Game(PaneOrganizer paneOrganizer){
        this.level = 1;
        this.paneOrganizer = paneOrganizer;
        this.initializeGame();
    }

    private void initializeGame() {
        BorderPane landingPage = new BorderPane();
        landingPage.setFocusTraversable(false);
        landingPage.getStyleClass().add("landing-pane");

        Button play = new Button("PLAY");
        play.setOnMouseClicked(this::setupPlayWindow);
        this.styleButton(play);

        Button quit = new Button("QUIT");
        quit.setOnMouseClicked((MouseEvent e) -> System.exit(0));
        this.styleButton(quit);

        HBox buttonsPane = new HBox();
        buttonsPane.setSpacing(10.0);
        buttonsPane.setPadding(new Insets(12.0));
        buttonsPane.setAlignment(Pos.CENTER);
        buttonsPane.getChildren().addAll(play, quit);

        landingPage.setBottom(buttonsPane);
        this.paneOrganizer.showScreen(landingPage);
    }

    private void setupPlayWindow(MouseEvent e) {
        BorderPane gamePane = new BorderPane();
        gamePane.setFocusTraversable(false);
        gamePane.getStyleClass().add("game-pane");

        VBox levelPane = new VBox();
        Label level = new Label("ROUND " + this.level);
        this.styleLabel(level);
        levelPane.setAlignment(Pos.TOP_CENTER);
        levelPane.setPadding(new Insets(10.0));
        levelPane.getChildren().add(level);

        HBox cloudsPane = new HBox();
        ImageView imageView1 = this.loadImage("/resources/clouds.png", 250, 250);
        ImageView imageView2 = this.loadImage("/resources/clouds.png", 250, 250);
        cloudsPane.setAlignment(Pos.TOP_CENTER);
        cloudsPane.setSpacing(10.0);
        cloudsPane.getChildren().addAll(imageView1, imageView2);

        ImageView trainImageView = this.loadImage("/resources/train.png", 300, 300);
        trainImageView.setX(Constants.PANE_WIDTH / 2.0 - 50);
        trainImageView.setY(Constants.PANE_HEIGHT - 150);
        gamePane.getChildren().add(trainImageView);

        AnchorPane controlsPane = new AnchorPane();
        VBox wrapper = new VBox();

        Button addLever = new Button("ADD LEVER");
        addLever.setOnMouseClicked((MouseEvent evt) -> this.addLever(controlsPane));
        this.styleButton(addLever);

        Button move = new Button("MOVE TRAIN");
        move.setOnMouseClicked((MouseEvent evt) -> this.addLever(null));
        this.styleButton(move);

        Button quit = new Button("QUIT");
        quit.setOnMouseClicked((MouseEvent evt) -> System.exit(0));
        this.styleButton(quit);

        wrapper.getChildren().addAll(addLever, move, quit);
        wrapper.setSpacing(10.0);
        wrapper.setPadding(new Insets(10.0));
        AnchorPane.setLeftAnchor(wrapper, 5.0);
        AnchorPane.setBottomAnchor(wrapper, 10.0);
        controlsPane.getChildren().add(wrapper);

        gamePane.setBottom(controlsPane);
        gamePane.setTop(levelPane);
        gamePane.setCenter(cloudsPane);

        this.paneOrganizer.showScreen(gamePane);
        e.consume();
    }

    private void addLever(AnchorPane controlsPane) {
        ImageView imageView = this.loadImage("/resources/lever.png", 100, 100);

        AnchorPane.setBottomAnchor(imageView,10.0);
        AnchorPane.setRightAnchor(imageView, 10.0);
        controlsPane.getChildren().add(imageView);
    }

    private ImageView loadImage(String imagePath, int width, int height) {
        Image image = new Image(imagePath);
        ImageView imageView = new ImageView(image);

        imageView.setFitWidth(width);
        imageView.setFitHeight(height);
        imageView.setPreserveRatio(true);

        return imageView;
    }

    private void styleLabel(Label label) {
        Font customFont = Font.loadFont(this.getClass().getResourceAsStream("fonts/Nevera-Regular.otf"), 21.0);

        if (customFont == null) {
            customFont = Font.getDefault();
        }
        label.setFont(customFont);
        label.setTextFill(Color.BLACK);
        label.setPrefWidth(350.0);
        label.setWrapText(true);
        label.setTextAlignment(TextAlignment.CENTER);
        label.setAlignment(Pos.CENTER);
    }


    private void styleButton(Button button) {
        button.getStyleClass().add("full-image-button");
        Font customFont = Font.loadFont(this.getClass().
                getResourceAsStream("fonts/PressStart2P-Regular.ttf"),12);
        if (customFont == null) { customFont = Font.getDefault();}
        button.setFont(customFont);
        button.setTextFill(Color.BLACK);
    }

}
