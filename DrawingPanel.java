import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.JPanel;

public class DrawingPanel extends JPanel {

    private ArrayList<DrawableItem> drawableItems = new ArrayList<>();

    public DrawingPanel() { }

    public void initializeEverything() {
        for (DrawableItem item : drawableItems) {
            item.initialize();
        }
    }

    public void moveEverythingOneStep() {
        for (DrawableItem item : drawableItems) {
            item.moveOneStep();
        }
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        java.awt.Graphics2D g2 = (java.awt.Graphics2D) g;
        java.awt.GradientPaint ocean = new java.awt.GradientPaint(
                0, 0, new java.awt.Color(0, 160, 255),
                0, getHeight(), new java.awt.Color(0, 50, 120)
        );
        g2.setPaint(ocean);
        g2.fillRect(0, 0, getWidth(), getHeight());

        for (DrawableItem item : drawableItems) {
            if (item instanceof Bubble) item.draw(g);
        }

        for (DrawableItem item : drawableItems) {
            if (item instanceof Fish) item.draw(g);
        }

        g.setColor(java.awt.Color.WHITE);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 16));
        g.drawString("Score: " + score + "   Collisions: " + collisionCount, 10, 20);

        if (gameOver) {
            g.setColor(new java.awt.Color(0, 0, 0, 150));
            g.fillRect(0, 0, getWidth(), getHeight());
            g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 40));
            g.setColor(endMessage.contains("Win") ? java.awt.Color.GREEN : java.awt.Color.RED);
            g.drawString(endMessage, getWidth() / 2 - 120, getHeight() / 2);
            g.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 20));
            g.setColor(java.awt.Color.WHITE);
            g.drawString("Press ENTER to restart", getWidth() / 2 - 110, getHeight() / 2 + 40);
        }
    }



    public void addDrawableItem(DrawableItem item) {
        drawableItems.add(item);
    }

    public ArrayList<DrawableItem> getDrawableItems() {
        return drawableItems;
    }

    public void setDrawableItems(ArrayList<DrawableItem> drawableItems) {
        this.drawableItems = drawableItems;
    }

    public List<Fish> getFishes() {
        return drawableItems.stream()
                .filter(item -> item instanceof Fish)
                .map(item -> (Fish) item)
                .collect(Collectors.toList());
    }

    public List<Bubble> getBubbles() {
        return drawableItems.stream()
                .filter(item -> item instanceof Bubble)
                .map(item -> (Bubble) item)
                .collect(Collectors.toList());
    }
    private long lastScoreTime = 0;
    private java.awt.Color scoreColor = java.awt.Color.BLACK;
    private int score = 0;
    private int collisionCount = 0;
    private boolean gameOver = false;
    private String endMessage = "";

    private static final int WIN_SCORE = 3;
    private static final int MAX_COLLISIONS = 3;

    public void increaseScore(int amount) {
        if (gameOver) return;

        score += amount;
        scoreColor = java.awt.Color.ORANGE;
        lastScoreTime = System.currentTimeMillis();

        if (score >= WIN_SCORE) {
            endMessage = "You Win!";
            gameOver = true;
        }
    }

    public void registerCollision() {
        if (gameOver) return;

        collisionCount++;
        scoreColor = java.awt.Color.RED;
        lastScoreTime = System.currentTimeMillis();

        if (collisionCount >= MAX_COLLISIONS) {
            endMessage = "Game Over!";
            gameOver = true;
            System.out.println("GAME OVER!");
        }
    }



    public void resetGame() {
        score = 0;
        collisionCount = 0;
        gameOver = false;
        endMessage = "";
        scoreColor = java.awt.Color.BLACK;

        initializeEverything();
        repaint();
    }



    public void decreaseScore(int amount) {
        if (gameOver) return;

        score = Math.max(0, score - amount);
        scoreColor = java.awt.Color.RED;
        lastScoreTime = System.currentTimeMillis();
    }
    public boolean isGameOver() {
        return gameOver;
    }
    public int getCollisionCount() {
        return collisionCount;
    }
    public int getScore() {
        return score;
    }

}
