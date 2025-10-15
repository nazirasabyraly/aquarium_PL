import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;

public class Bubble extends DrawableItem {

    private int diameter;
    private int speed;
    private Color color;

    public Bubble(DrawingPanel drawArea, int diameter, int speed) {
        super(drawArea);
        this.diameter = diameter;
        this.speed = speed;

        // assign a random bright color for visibility
        Random rand = new Random();
        this.color = new Color(rand.nextInt(100, 255), rand.nextInt(100, 255), 255);
    }

    @Override
    public void initialize() {
        Random rand = new Random();
        int startX = rand.nextInt(getWindowWidth() - diameter);
        int startY = getWindowHeight() + rand.nextInt(100);
        setX(startX);
        setY(startY);
    }

    @Override
    public void moveOneStep() {
        setY(getY() - speed);

        // Respawn when reaching top
        if (getY() + diameter < 0) {
            initialize();
        }
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(getX(), getY(), diameter, diameter);
        g.setColor(Color.WHITE);
        g.drawOval(getX(), getY(), diameter, diameter);
    }

    public int getDiameter() {
        return diameter;
    }
}
