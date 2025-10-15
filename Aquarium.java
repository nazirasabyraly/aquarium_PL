import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.Timer;
import javax.swing.border.EtchedBorder;

public class Aquarium extends JFrame implements KeyListener {

    private DrawingPanel drawingPanel;
    private PlayerFish player;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Aquarium frame = new Aquarium();
                frame.setVisible(true);
                frame.addContents();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Aquarium() {
        super("Aquarium");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 500);

        drawingPanel = new DrawingPanel();
        drawingPanel.setBackground(Color.CYAN);
        drawingPanel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
        drawingPanel.setLayout(new BorderLayout(0, 0));
        setContentPane(drawingPanel);

        addKeyListener(this);
        setFocusable(true);
        requestFocusInWindow();

        Animator animator = new Animator(this);
        Timer timer = new Timer(50, animator);
        timer.start();
    }

    /*
     * Add fish, bubbles, and the controllable player fish
     */
    public void addContents() {
        DrawingPanel dPanel = this.getDrawingPanel();

        dPanel.addDrawableItem(new Fish(dPanel, "Clownfish.gif", 8, false));
        dPanel.addDrawableItem(new Fish(dPanel, "PezTropical.gif", 6, true));
        dPanel.addDrawableItem(new Fish(dPanel, "tropical.gif", 9, true));

        dPanel.addDrawableItem(new Bubble(dPanel, 18, 6));
        dPanel.addDrawableItem(new Bubble(dPanel, 25, 4));
        dPanel.addDrawableItem(new Bubble(dPanel, 22, 5));
        dPanel.addDrawableItem(new Bubble(dPanel, 28, 3));

        player = new PlayerFish(dPanel, "shark.gif", 5, true);
        player.initialize();

        player.setWidth(100);
        player.setHeight(60);

        dPanel.addDrawableItem(player);

        dPanel.initializeEverything();
    }

    public DrawingPanel getDrawingPanel() {
        return drawingPanel;
    }

    public void setDrawingPanel(DrawingPanel drawingPanel) {
        this.drawingPanel = drawingPanel;
    }

    /* ==============================
       Keyboard movement handling
       ============================== */
    @Override
    public void keyPressed(KeyEvent e) {
        DrawingPanel dPanel = getDrawingPanel();

        if (e.getKeyCode() == KeyEvent.VK_ENTER && dPanel.isGameOver()) {
            dPanel.resetGame();
            return;
        }

        if (player == null || dPanel.isGameOver()) return;

        int dx = 0, dy = 0;

        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> {
                dx = -10;
                if (player.isMovingRight()) {
                    player.horizontalFlip();
                    player.setMovingRight(false);
                }
            }
            case KeyEvent.VK_RIGHT -> {
                dx = 10;
                if (!player.isMovingRight()) {
                    player.horizontalFlip();
                    player.setMovingRight(true);
                }
            }
            case KeyEvent.VK_UP -> dy = -10;
            case KeyEvent.VK_DOWN -> dy = 10;
        }

        player.moveBy(dx, dy);
        repaint();
    }



    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}
