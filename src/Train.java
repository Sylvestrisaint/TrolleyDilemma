import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Train {
    private ImageView imageView;
    private Boolean move;

    /**
     * Creates a new train with an animated GIF, sets its size, and places it at the starting position on the map.
     */
    public Train() {
        Image image = new Image(this.getClass().getResourceAsStream("/resources/animated-train.gif"));
        this.imageView = new ImageView(image);
        this.imageView.setFitWidth(150.0);
        this.imageView.setFitHeight(100.0);
        this.imageView.setX(420.0);
        this.imageView.setY(225.0);
        this.move = true;
    }

    /**
     * Grabs the train's visual image object so it can be drawn on the screen.
     * @return The ImageView holding the train graphic.
     */
    public ImageView getTrain() {
        return this.imageView;
    }

    /**
     * Checks if the train has finished its journey and stopped moving.
     * @return True if the train has reached the end of the track, false otherwise.
     */
    public Boolean endOfTrack() {
        return !this.move;
    }

    /**
     * Figures out where the train is on the grid and moves it step-by-step along the tracks based on the player's choice.
     * @param direction The path choice (-1 for up/left, 1 for down/right) used when the track splits.
     */
    public void moveTrolley(int direction) {
        int column = (int) ((this.imageView.getX() - 50) / 25);
        int row = (int) ((this.imageView.getY() - 50) / 25);
        if (this.move) {
            if (column == 0) {
                this.move = false;
            }if (column > 7) {
                this.imageView.setX(this.imageView.getX() - 5.0);
            } else if( row == 11) {
                this.imageView.setX(this.imageView.getX() - 5.0);
            } else if (row > 2) {
                if (direction < 0) {
                    this.imageView.setY(this.imageView.getY() - 5.0);
                } else {
                    this.imageView.setY(this.imageView.getY() + 5.0);
                }
            } else {
                this.imageView.setX(this.imageView.getX() - 5.0);
            }
        }
    }
}
