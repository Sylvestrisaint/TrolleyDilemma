import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Train {
    private ImageView imageView;
    private Boolean move;
    public Train() {
        Image image = new Image(this.getClass().getResourceAsStream("/resources/animated-train.gif"));
        this.imageView = new ImageView(image);
        this.imageView.setFitWidth(150.0);
        this.imageView.setFitHeight(100.0);
        this.imageView.setX(420.0);
        this.imageView.setY(225.0);
        this.move = true;
    }
    public ImageView getTrain() {
        return this.imageView;
    }

    public Boolean endOfTrack() {
        return !this.move;
    }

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
