
import java.util.Random;


public class Fish extends DrawableImage {

	private int speed;
	private boolean movingRight;
	
	public Fish(DrawingPanel drawArea, String imageFile, int speed, boolean facingRight) {

		// Uses the constructor to DrawableImage to set the area, image, and image dimensions
		// to use while drawing
		super(drawArea, imageFile, 60, 40);
		
		// Set the fish speed
		this.setSpeed(speed);
		
		// Does the initial graphic show the fish facing right? If so, let the fish start
		// out moving in that direction
		this.setMovingRight(facingRight);
	}
	
	public void initialize() {
		
		int xPos, yPos;

		Random rand = new Random();
		yPos = rand.nextInt(this.getWindowHeight() - this.getHeight());

		if (isMovingRight()) {
			xPos = 0;

		} else {
			xPos = this.getWindowWidth() - this.getWidth();
		}

		this.setX(xPos);
		this.setY(yPos);

        if (!isMovingRight()) {
            horizontalFlip();
        }
    }

    @Override
    public void moveOneStep() {
        if (this instanceof PlayerFish) return;

        int nextX = getX();

        if (isMovingRight()) {
            nextX += getSpeed();
            if (nextX + getWidth() >= getWindowWidth()) {
                nextX = getWindowWidth() - getWidth();
                reverseDirection();
            }
        } else {
            nextX -= getSpeed();
            if (nextX <= 0) {
                nextX = 0;
                reverseDirection();
            }
        }

        setX(nextX);
    }



    protected void reverseDirection() {

		this.horizontalFlip();

		boolean movingRight = this.isMovingRight();
		this.setMovingRight(!movingRight);
	}
	

	
	public int getSpeed() {
		return speed;
	}

	public void setSpeed(int speed) {
		this.speed = speed;
	}

	public boolean isMovingRight() {
		return movingRight;
	}

	public void setMovingRight(boolean movingRight) {
		this.movingRight = movingRight;
	}
}

