import java.awt.Rectangle;

public class Pipe {

    int x, y;
    int width = 70;
    int height;

    int speed = 5;

    boolean isTop;
    boolean scored = false;

    public Pipe(int x, int y, int height, boolean isTop) {
        this.x = x;
        this.y = y;
        this.height = height;
        this.isTop = isTop;
    }

    public void move() {
        x -= speed;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}
