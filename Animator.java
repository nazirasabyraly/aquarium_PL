import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class Animator implements ActionListener {

    private Aquarium aquarium;
    private long lastCollisionTime = 0;
    private Random rand = new Random();
    private long lastBubbleCollectTime = 0;
    private long startTime = System.currentTimeMillis();


    public Animator(Aquarium aquarium) {
        this.aquarium = aquarium;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        DrawingPanel dPanel = aquarium.getDrawingPanel();
        if (dPanel.isGameOver()) return;

        dPanel.moveEverythingOneStep();
        addVerticalMovement(dPanel.getFishes());

        checkCollisions(dPanel);

        dPanel.repaint();
    }

    private void addVerticalMovement(List<Fish> fishes) {
        for (Fish f : fishes) {
            if (f instanceof PlayerFish) continue;
            if (rand.nextInt(100) < 20) {
                int dy = rand.nextBoolean() ? 1 : -1;
                int newY = Math.max(0, Math.min(f.getWindowHeight() - f.getHeight(), f.getY() + dy));
                f.setY(newY);
            }
        }
    }

    private void checkCollisions(DrawingPanel dPanel) {
        List<Fish> fishes = dPanel.getFishes();
        List<Bubble> bubbles = dPanel.getBubbles();

        // --- Find the player ---
        PlayerFish player = fishes.stream()
                .filter(f -> f instanceof PlayerFish)
                .map(f -> (PlayerFish) f)
                .findFirst()
                .orElse(null);

        if (player == null) return;

        long now = System.currentTimeMillis();

        // --- 1️⃣ Handle bubble collision ---
        Bubble bubbleToRemove = null;

        for (Bubble b : bubbles) {
            if (intersects(player, b)) {
                if (now - lastBubbleCollectTime > 400) { // debounce
                    dPanel.increaseScore(1);
                    lastBubbleCollectTime = now;
                    bubbleToRemove = b;

                    System.out.println("⭐ Bubble collected! Score = " + dPanel.getScore());
                }
                break; // only one bubble at a time
            }
        }

        // Remove bubble after loop safely
        if (bubbleToRemove != null) {
            dPanel.getDrawableItems().remove(bubbleToRemove);
            // 🔁 Respawn a new one
            Bubble newBubble = new Bubble(dPanel, 15 + rand.nextInt(10), 3 + rand.nextInt(3));
            newBubble.initialize();
            dPanel.addDrawableItem(newBubble);
            dPanel.repaint();
            return; // stop processing this frame (avoids false fish collision same frame)
        }

        // --- 2️⃣ Handle fish collision ---
        boolean fishHit = false;

        for (Fish f : fishes) {
            if (f == player) continue; // skip self

            // tighter box to avoid transparent GIF borders
            if (intersects(player, f)) {
                fishHit = true;
                System.out.println("💥 Collided with another fish!");
                break;
            }
        }

        if (fishHit && now - lastCollisionTime > 1000) {
            dPanel.registerCollision(); // increments collision counter and shows Game Over if >=3
            lastCollisionTime = now;
        }
    }


    private boolean intersects(DrawableItem a, DrawableItem b) {
        int ax = a.getX();
        int ay = a.getY();
        int aw = (a instanceof DrawableImage) ? ((DrawableImage) a).getImage().getWidth(null) : 40;
        int ah = (a instanceof DrawableImage) ? ((DrawableImage) a).getImage().getHeight(null) : 40;

        int bx = b.getX();
        int by = b.getY();
        int bw = (b instanceof DrawableImage) ? ((DrawableImage) b).getImage().getWidth(null) : 20;
        int bh = (b instanceof DrawableImage) ? ((DrawableImage) b).getImage().getHeight(null) : 20;

        // 🔽 Shrink hitboxes to ignore transparent borders
        int shrinkA = (int) (aw * 0.3);
        int shrinkB = (int) (bw * 0.3);

        int ax1 = ax + shrinkA / 2;
        int ay1 = ay + shrinkA / 2;
        int ax2 = ax + aw - shrinkA / 2;
        int ay2 = ay + ah - shrinkA / 2;

        int bx1 = bx + shrinkB / 2;
        int by1 = by + shrinkB / 2;
        int bx2 = bx + bw - shrinkB / 2;
        int by2 = by + bh - shrinkB / 2;

        return ax1 < bx2 && ax2 > bx1 && ay1 < by2 && ay2 > by1;
    }


}
