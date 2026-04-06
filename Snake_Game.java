import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class SnakeGameGUI extends JPanel implements ActionListener, KeyListener {

    int width = 400, height = 400;
    int unit = 20;
    int delay = 250;

    int[] x = new int[100];
    int[] y = new int[100];
    int bodyParts = 1;

    int foodX, foodY;
    int score = 0;

    char direction = 'R';
    boolean running = true;

    Timer timer;
    Random random;

    public SnakeGameGUI() {
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        random = new Random();

        // initial position
        x[0] = 100;
        y[0] = 100;

        spawnFood();

        timer = new Timer(delay, this);
        timer.start();
    }

    public void spawnFood() {
        foodX = random.nextInt(width / unit) * unit;
        foodY = random.nextInt(height / unit) * unit;
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw food
        g.setColor(Color.RED);
        g.fillRect(foodX, foodY, unit, unit);

        // Draw snake
        for (int i = 0; i < bodyParts; i++) {
            if (i == 0) {
                g.setColor(Color.GREEN); // head
            } else {
                g.setColor(new Color(45, 180, 0)); // body
            }
            g.fillRect(x[i], y[i], unit, unit);
        }

        // Score
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
    }

    public void move() {
        for (int i = bodyParts; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }

        switch (direction) {
            case 'U': y[0] -= unit; break;
            case 'D': y[0] += unit; break;
            case 'L': x[0] -= unit; break;
            case 'R': x[0] += unit; break;
        }
    }

    public void checkCollision() {
        // Boundary collision
        if (x[0] < 0 || x[0] >= width || y[0] < 0 || y[0] >= height) {
            running = false;
            timer.stop();
            JOptionPane.showMessageDialog(this, "Game Over! Score: " + score);
        }

        // Food collision
        if (x[0] == foodX && y[0] == foodY) {
            bodyParts++;
            score++;
            spawnFood();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            move();
            checkCollision();
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                if (direction != 'D') direction = 'U';
                break;
            case KeyEvent.VK_DOWN:
                if (direction != 'U') direction = 'D';
                break;
            case KeyEvent.VK_LEFT:
                if (direction != 'R') direction = 'L';
                break;
            case KeyEvent.VK_RIGHT:
                if (direction != 'L') direction = 'R';
                break;
        }
    }

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGameGUI game = new SnakeGameGUI();

        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
