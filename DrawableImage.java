
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.image.AffineTransformOp;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;



public abstract class DrawableImage extends DrawableItem {
	
	private Image image;
	
	private int height;
	
	private int width;
	
	private boolean flipHoriz = false;
	
	private boolean flipVert = false;
	
	public DrawableImage(DrawingPanel drawArea, String imageFile, int width, int height) {
		
		// Set the drawing panel using DrawableItem's constructor
		super(drawArea);
		
		// Set the image at imageFile
		Image image = Toolkit.getDefaultToolkit().getImage(imageFile);
		this.setImage(image);
		
		// Set the height and width of the rendered image (not the image's raw width and height)
		this.setHeight(height);
		this.setWidth(width);
	}
	
	public void draw(Graphics g) {

		// If you are wondering how "flipping" works here, check out:
		// http://www.javaworld.com/javaworld/javatips/jw-javatip32.html
		
		int dx1, dy1, dx2, dy2;
		
		if (this.flipHoriz) {
			dx1 = this.getX() + this.getWidth();
			dx2 = this.getX();
		} else {
			dx1 = this.getX();
			dx2 = this.getX() + this.getWidth();
		}
		
		if (this.flipVert) {
			dy1 = this.getY() + this.getHeight();
			dy2 = this.getY();
		} else {
			dy1 = this.getY();
			dy2 = this.getY() + this.getHeight();
		}

        g.drawImage(getImage(),
                getX(), getY(),
                getX() + getWidth(), getY() + getHeight(),
                0, 0,
                getImage().getWidth(null), getImage().getHeight(null),
                null);

    }

    protected void horizontalFlip() {
        if (getImage() == null) return;

        java.awt.Image img = getImage();

        java.awt.MediaTracker tracker = new java.awt.MediaTracker(new java.awt.Canvas());
        tracker.addImage(img, 0);
        try {
            tracker.waitForAll();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        int w = img.getWidth(null);
        int h = img.getHeight(null);

        if (w <= 0 || h <= 0) {
            System.err.println("Image not ready for flipping (width=" + w + ", height=" + h + ")");
            return;
        }

        java.awt.image.BufferedImage buffered =
                new java.awt.image.BufferedImage(w, h, java.awt.image.BufferedImage.TYPE_INT_ARGB);

        java.awt.Graphics2D g2d = buffered.createGraphics();
        g2d.drawImage(img, 0, 0, null);
        g2d.dispose();

        java.awt.geom.AffineTransform tx = java.awt.geom.AffineTransform.getScaleInstance(-1, 1);
        tx.translate(-w, 0);

        java.awt.image.AffineTransformOp op =
                new java.awt.image.AffineTransformOp(tx, java.awt.image.AffineTransformOp.TYPE_NEAREST_NEIGHBOR);

        java.awt.image.BufferedImage flipped = op.filter(buffered, null);
        setImage(flipped);
    }

    public void verticalFlip() {
		this.flipVert = !this.flipVert;
	}
	
	public void setImage(Image image) {
		this.image = image;
	}
	
	public Image getImage() {
		return this.image;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public int getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;
	}
}
