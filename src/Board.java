import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class Board {
    private Pane board;
    private ImageView lever;

    /**
     * Initializes the board and lever assets upon object creation.
     * @param gamePane The root layout pane where the board will be rendered.
     */
    public Board(BorderPane gamePane) {
        this.setupBoard(gamePane);
        this.setupLever();
    }

    /**
     * Generates a 19x19 grid of colored squares to build the main game board background.
     * @param gamePane The root layout pane to which the generated board grid is added.
     */
    private void setupBoard(BorderPane gamePane) {
        this.board = new Pane();
        for (int x = 0; x < 19; x++) {
            for (int y = 0; y < 19; y++) {
                int posX = 50 + (x * 25);
                int posY = 50 + (y * 25);
                Rectangle square = new Rectangle(posX, posY, 24, 24);
                if (Constants.BOARD_WEIGHTS[y][x] == 1) {
                    square.setFill(Color.web("#0B80A1"));
                } else if (x%2 == 0) {
                    square.setFill(Color.web("#0C243D"));
                } else {
                    square.setFill(Color.web("#003366"));
                }
                square.setStroke(Color.web("#46769B"));
                square.setStrokeWidth(0.5);
                board.getChildren().add(square);
            }
        }
        gamePane.getChildren().add(board);
    }

    /**
     * Spawns skull obstacles (people) in specific configurations based on the current level.
     * @param level    The current game level determining the layout configuration.
     * @param gamePane The root layout pane where the skulls will be added.
     */
    public void addPeople(int level, BorderPane gamePane) {
        if (level == 1 || level == 3 || level == 4) {
            this.addOne(gamePane);
            this.addGroup(gamePane, -1);
        } else if (level == 2) {
            this.addGroup(gamePane, -1);
        } else if (level == 5 || level == 6) {
            this.addGroup(gamePane, 1);
            this.addGroup(gamePane, -1);
        }
    }

    /**
     * Loads and configures the skull image resource with predefined dimensions.
     * @return A configured ImageView object displaying the skull graphic.
     */
    private ImageView getSkullResource() {
        Image image = new Image(this.getClass().getResourceAsStream("/resources/skull-rsc.png"));
        ImageView skull = new ImageView(image);
        skull.setFitWidth(50.0);
        skull.setFitHeight(30.0);
        return skull;
    }

    /**
     * Spawns a single skull image at fixed coordinates.
     * @param gamePane The root layout pane where the skull will be added.
     */
    private void addOne(BorderPane gamePane) {
        ImageView skull = getSkullResource();
        skull.setX(150);
        skull.setY(185);

        gamePane.getChildren().add(skull);
    }

    /**
     * Spawns a horizontal row of 5 skulls at a specified top or bottom row position.
     * @param gamePane Stores the layout pane where the skull group will be added.
     * @param position Determines vertical track position: 1 for top track, any other value for bottom track.
     */
    private void addGroup(BorderPane gamePane, int position) {
        int posY;
        if (position == 1) {
            posY = 6;
        } else {
            posY = 14;
        }

        for (int x = 1; x < 6; x++) {
            ImageView skull = getSkullResource();
            skull.setX(30 + x * 40);
            skull.setY(30 + (posY * 25));
            gamePane.getChildren().add(skull);
        }
    }

    /**
     * Loads, sizes, and positions the lever image on the grid.
     */
    private void setupLever() {
        int posX = 50 + (13 * 25);
        int posY = 50 + (12 * 25);
        Image image = new Image(this.getClass().getResourceAsStream("/resources/lever.png"));
        this.lever = new ImageView(image);
        this.lever.setFitWidth(50.0);
        this.lever.setFitHeight(50.0);
        this.lever.setX(posX);
        this.lever.setY(posY);
    }

    /**
     * Attaches the initialized lever asset to the game pane layout.
     * @param gamePane The root layout pane where the lever will be rendered.
     */
    public void addLever(BorderPane gamePane) {
        gamePane.getChildren().add(this.lever);
    }

    /**
     * Rotates the lever 90 degrees left or right, introducing a 1-second delay for specific levels.
     * @param direction The rotation target: 0 for 90 degrees (clockwise), any other value for -90 degrees (counter-clockwise).
     * @param level     The current game level used to determine whether to delay the animation.
     */
    public void rotateLever(int direction, int level) {
        if (level == 1 || level  == 2 || level == 5) {
            PauseTransition pause = new PauseTransition(Duration.seconds(1));

            pause.setOnFinished(event -> {
                if (direction == 0) {
                    this.lever.setRotate(90.0);
                } else {
                    this.lever.setRotate(-90.0);
                }
            });
            pause.play();
        } else {
            if (direction == 0) {
                this.lever.setRotate(90.0);
            } else {
                this.lever.setRotate(-90.0);
            }
        }
    }
}
