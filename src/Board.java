import javafx.animation.PauseTransition;
import javafx.geometry.Insets;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class Board {
    private Pane board;
    private ImageView lever;
    public Board(BorderPane gamePane) {
        this.setupBoard(gamePane);
        this.setupLever();
    }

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

    private ImageView getSkullResource() {
        Image image = new Image(this.getClass().getResourceAsStream("/resources/skull-rsc.png"));
        ImageView skull = new ImageView(image);
        skull.setFitWidth(50.0);
        skull.setFitHeight(30.0);
        return skull;
    }

    private void addOne(BorderPane gamePane) {
        ImageView skull = getSkullResource();
        skull.setX(150);
        skull.setY(185);

        gamePane.getChildren().add(skull);
    }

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

    public void addLever(BorderPane gamePane) {
        gamePane.getChildren().add(this.lever);
    }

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
