import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.util.Duration;

public class Game {
    private int level;
    private int deathCount;
    private PaneOrganizer paneOrganizer;
    private BorderPane gamePane;
    private Board board;
    private HBox controls;
    private Train train;
    private Timeline timeline;

    /**
     * Creates a new game starting at level 1 with 0 deaths.
     * @param paneOrganizer The screen manager used to switch between different menus.
     */
    public Game(PaneOrganizer paneOrganizer){
        this.level = 1;
        this.deathCount = 0;
        this.paneOrganizer = paneOrganizer;
        this.startGame();
    }

    /**
     * Sets up and shows the very first screen (the main menu) with PLAY and QUIT buttons.
     */
    private void startGame() {
        BorderPane landingPage = new BorderPane();
        landingPage.setFocusTraversable(false);
        landingPage.getStyleClass().add("landing-pane");

        Button play = new Button("PLAY");
        play.setOnMouseClicked((MouseEvent e) -> this.setupInfoWindow());
        this.styleButton(play);

        Button quit = new Button("QUIT");
        quit.setOnMouseClicked((MouseEvent e) -> System.exit(0));
        this.styleButton(quit);

        HBox buttonsPane = new HBox();
        buttonsPane.setSpacing(10.0);
        buttonsPane.setPadding(new Insets(12.0));
        buttonsPane.setAlignment(Pos.CENTER);
        buttonsPane.getChildren().addAll(quit, play);

        landingPage.setBottom(buttonsPane);
        this.paneOrganizer.showScreen(landingPage);
    }

    /**
     * Sets up and shows the story/info screen before a level starts, or the final screen if the game is over.
     */
    private void setupInfoWindow() {
        BorderPane infoPane = new BorderPane();
        infoPane.setFocusTraversable(false);
        switch (this.level) {
            case 1:
                infoPane.getStyleClass().add("info-pane-1");
                break;
            case 2:
                infoPane.getStyleClass().add("info-pane-2");
                break;
            case 3:
                infoPane.getStyleClass().add("info-pane-3");
                break;
            case 4:
                infoPane.getStyleClass().add("info-pane-4");
                break;
            case 5:
                infoPane.getStyleClass().add("info-pane-5");
                break;
            case 6:
                infoPane.getStyleClass().add("info-pane-6");
                break;
            default:
                infoPane.getStyleClass().add("final-pane");
                break;
        }

        HBox buttonsPane = new HBox();
        buttonsPane.setSpacing(10.0);
        buttonsPane.setPadding(new Insets(12.0));
        buttonsPane.setAlignment(Pos.CENTER);

        Button button = new Button();
        if (this.level > 6) {
            button.setText("EXIT");
            button.setOnMouseClicked((MouseEvent e) -> System.exit(0));
            Button restart = new Button("RESTART");
            restart.setOnAction((ActionEvent e) -> this.restart());
            this.styleButton(restart);
            buttonsPane.getChildren().add(restart);
        } else {
            button.setText("PLAY");
            button.setOnMouseClicked((MouseEvent e) -> this.setupPlayWindow());
        }

        this.styleButton(button);
        buttonsPane.getChildren().add(button);

        infoPane.setBottom(buttonsPane);
        this.paneOrganizer.showScreen(infoPane);
    }

    /**
     * Creates the actual gameplay window, generates the map grid, spawns the skulls/train, and displays the level number.
     */
    private void setupPlayWindow() {
        this.timeline = new Timeline();

        this.gamePane = new BorderPane();
        this.gamePane.setFocusTraversable(false);
        this.gamePane.getStyleClass().add("game-pane");

        this.board = new Board(this.gamePane);
        this.board.addPeople(this.level, gamePane);
        this.train = new Train();
        this.gamePane.getChildren().add(this.train.getTrain());
        this.setupControls();

        VBox roundPane = new VBox();
        Label roundLabel = new Label("ROUND " + this.level);
        this.styleLabel(roundLabel);
        roundPane.setAlignment(Pos.CENTER);
        roundPane.setPadding(new Insets(10.0));
        roundPane.getChildren().add(roundLabel);
        this.gamePane.setTop(roundPane);

        this.paneOrganizer.showScreen(this.gamePane);
    }

    /**
     * Adds the action buttons ("ADD LEVER" and "PROCEED") to the bottom of the game screen.
     */
    private void setupControls() {
        this.controls = new HBox();

        Button addLever = new Button("ADD LEVER");
        addLever.setOnAction((ActionEvent e) -> this.addLever());
        this.styleButton(addLever);
        this.controls.getChildren().add(addLever);

        int randInt = (int) (Math.random() * 2);
        int direction;
        Button move = new Button("PROCEED");
        if (randInt == 0) {
            direction = -1;
        } else {
            direction = 1;
        }
        move.setOnAction((ActionEvent e) -> this.moveTrolley(direction));
        this.styleButton(move);
        this.controls.getChildren().add(move);

        this.controls.setAlignment(Pos.BOTTOM_CENTER);
        this.controls.setSpacing(15.0);
        this.controls.setPadding(new Insets(10.0));
        this.gamePane.setBottom(this.controls);
    }

    /**
     * Puts a lever on the board. For levels 1, 2, and 5, it automatically moves the trolley randomly after a 1-second delay. For other levels, it reveals the PULL UP / PULL DOWN choice buttons.
     */
    private void addLever() {
        this.board.addLever(this.gamePane);
        if (this.level == 1 || this.level == 2 || this.level == 5) {
            int randInt = (int) (Math.random() * 2);
            PauseTransition pause = new PauseTransition(Duration.seconds(1));
            pause.setOnFinished(event -> {
                if (randInt == 0) {
                    this.moveTrolley(1);
                } else {
                    this.moveTrolley(-1);
                }
            });
            pause.play();

            this.board.rotateLever(randInt, this.level);
        } else {
            Button pullUp = new Button("PULL UP");
            pullUp.setOnAction((ActionEvent e) -> this.pull(-1, 1));
            this.styleButton(pullUp);
            Button pullDown = new Button("PULL DOWN");
            pullDown.setOnAction((ActionEvent e) -> this.pull(1, 0));
            this.styleButton(pullDown);
            this.controls.getChildren().addAll(pullUp, pullDown);
        }
    }

    /**
     * Handles pulling the lever by moving the trolley and flipping the lever graphic at the same time.
     * @param trolleyDirection The path the trolley should take (-1 or 1).
     * @param leverDirection   The rotation angle direction for the lever graphic.
     */
    private void pull(int trolleyDirection, int leverDirection) {
        this.moveTrolley(trolleyDirection);
        this.board.rotateLever(leverDirection, this.level);
    }

    /**
     * Starts the timer/animation loop that constantly moves the trolley down the track.
     * @param direction The path choice that determines where the trolley goes.
     */
    private void moveTrolley(int direction) {
        KeyFrame keyFrame = new KeyFrame(
                Duration.millis(50),
                (ActionEvent e) -> this.controlPlay(direction)
        );

        this.timeline.getKeyFrames().add(keyFrame);
        this.timeline.setCycleCount(Animation.INDEFINITE);
        this.timeline.play();
        this.controls.setDisable(true);
    }

    /**
     * Constantly updates the trolley's position. If the trolley reaches the end of the track,
     * it stops, calculates the score/deaths, increases the level, and shows the results window.
     * @param direction The track path chosen by the player, used to calculate final casualties.
     */
    private void controlPlay(int direction) {
        if (this.train.endOfTrack()) {
            this.timeline.stop();
            if ((this.level == 1 || this.level == 3 || this.level == 4 ) && direction == -1) {
                this.deathCount += 1;
            } else if ((this.level == 5 || this.level == 6) && direction == -1) {
                this.deathCount += 5;
            } else if (direction == 1) {
                this.deathCount += 5;
            }
            this.level++;
            this.setupPromptWindow();
        } else {
            this.train.moveTrolley(direction);
        }
    }
    /**
     * Creates and opens a pop-up menu showing the current casualities and a button to advance to the next round.
     */
    private void setupPromptWindow() {
        VBox toll = new VBox();
        Button nextRound = new Button();
        toll.getStyleClass().add("prompt-window");
        Label tollLabel = new Label("DEATH TOLL: " + this.deathCount);
        this.styleLabel(tollLabel);
        tollLabel.setTextFill(Color.FIREBRICK);
        toll.setAlignment(Pos.CENTER);
        toll.setPadding(new Insets(10.0));

        if (this.level > 6) {
            nextRound.setText("NEXT");
            Label savesCount = new Label("LIVES SAVED: " + (32 - this.deathCount));
            this.styleLabel(savesCount);
            savesCount.setTextFill(Color.DARKGREEN);
            toll.getChildren().add(savesCount);
        } else {
            nextRound.setText("NEXT ROUND");
        }
        nextRound.setOnAction((ActionEvent e) -> this.setupInfoWindow());
        this.styleButton(nextRound);

        toll.getChildren().addAll(tollLabel, nextRound);
        this.gamePane.setCenter(toll);
    }

    /**
     * Resets the game tracking variables back to level 1 and 0 deaths to start over.
     */
    private void restart() {
        this.level = 1;
        this.deathCount = 0;
        this.startGame();
    }

    /**
     * Customizes text labels with a specific font size, alignment, color, and centered text formatting.
     * @param label The text label being customized.
     */
    private void styleLabel(Label label) {
        Font customFont = Font.loadFont(this.getClass().getResourceAsStream("fonts/Nevera-Regular.otf"), 21.0);

        if (customFont == null) {
            customFont = Font.getDefault();
        }
        label.setFont(customFont);
        label.setTextFill(Color.WHITE);
        label.setPrefWidth(350.0);
        label.setWrapText(true);
        label.setTextAlignment(TextAlignment.CENTER);
        label.setAlignment(Pos.CENTER);
    }

    /**
     * Customizes buttons by loading a retro digital font, setting text colors, and applying CSS styles.
     * @param button The button being customized.
     */
    private void styleButton(Button button) {
        button.getStyleClass().add("full-image-button");
        Font customFont = Font.loadFont(this.getClass().
                getResourceAsStream("fonts/digital-7.ttf"),20);
        if (customFont == null) { customFont = Font.getDefault();}
        button.setFont(customFont);
        button.setTextFill(Color.BLACK);
    }

}
