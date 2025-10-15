public class PlayerFish extends Fish {

    public PlayerFish(DrawingPanel drawArea, String imageFile, int speed, boolean facingRight) {
        super(drawArea, imageFile, speed, facingRight);
    }

    @Override
    public void initialize() {
        int centerX = getWindowWidth() / 2 - getWidth() / 2;
        int centerY = getWindowHeight() / 2 - getHeight() / 2;
        setX(centerX);
        setY(centerY);

        setWidth(getWidth());
        setHeight(getHeight());
    }

    public void moveBy(int dx, int dy) {
        int newX = Math.max(0, Math.min(getWindowWidth() - getWidth(), getX() + dx));
        int newY = Math.max(0, Math.min(getWindowHeight() - getHeight(), getY() + dy));
        setX(newX);
        setY(newY);
    }
}
