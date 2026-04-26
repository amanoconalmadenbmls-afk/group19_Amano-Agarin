import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel implements KeyListener {

    int tileSize = 100;

    Maze maze = new Maze();
    Player player = new Player();

    String gameState = "MENU";

    int score = 0;
    long startTime;

    public GamePanel() {
        setPreferredSize(new Dimension(500, 500));
        setBackground(Color.BLACK);
        addKeyListener(this);
        setFocusable(true);
    }

    public void resetPlayer() {
        player = new Player();
    }

    public void resetGame() {
        maze = new Maze();
        player = new Player();
        score = 0;
        gameState = "PLAYING";
        startTime = System.currentTimeMillis();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (gameState.equals("MENU")) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 36));
            g.drawString("MAZE CRAWLER", 110, 180);

            g.setFont(new Font("Arial", Font.PLAIN, 24));
            g.drawString("Press ENTER to Start", 130, 260);
            return;
        }

        if (gameState.equals("WIN")) {
            long elapsed = (System.currentTimeMillis() - startTime) / 1000;

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 32));
            g.drawString("YOU FINISHED!", 130, 180);

            g.setFont(new Font("Arial", Font.PLAIN, 24));
            g.drawString("Score: " + score, 180, 250);
            g.drawString("Time: " + elapsed + " sec", 160, 300);
            g.drawString("Press R to Restart", 130, 370);
            return;
        }

        for (int r = 0; r < maze.map.length; r++) {
            for (int c = 0; c < maze.map[r].length; c++) {

                if (maze.map[r][c] == 1)
                    g.setColor(Color.GRAY);
                else if (maze.map[r][c] == 2)
                    g.setColor(Color.YELLOW);
                else if (maze.map[r][c] == 3)
                    g.setColor(Color.GREEN);
                else
                    g.setColor(Color.WHITE);

                g.fillRect(c * tileSize, r * tileSize, tileSize, tileSize);
                g.setColor(Color.BLACK);
                g.drawRect(c * tileSize, r * tileSize, tileSize, tileSize);
            }
        }

        g.setColor(Color.BLUE);
        g.fillOval(player.col * tileSize + 20, player.row * tileSize + 20, 60, 60);

        long elapsed = (System.currentTimeMillis() - startTime) / 1000;

        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Time: " + elapsed, 350, 30);
    }

    public void movePlayer(int newRow, int newCol) {
        if (maze.map[newRow][newCol] != 1) {
            player.row = newRow;
            player.col = newCol;

            if (maze.map[newRow][newCol] == 2) {
                player.hasKey = true;
                maze.map[newRow][newCol] = 0;
                score += 100;
            }

            if (maze.map[newRow][newCol] == 3 && player.hasKey) {
                if (maze.hasNextLevel()) {
                    maze.nextLevel();
                    resetPlayer();
                } else {
                    gameState = "WIN";
                }
            }
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {

        if (gameState.equals("MENU")) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                gameState = "PLAYING";
                startTime = System.currentTimeMillis();
                repaint();
            }
            return;
        }

        if (gameState.equals("WIN")) {
            if (e.getKeyCode() == KeyEvent.VK_R) {
                resetGame();
            }
            return;
        }

        if (e.getKeyCode() == KeyEvent.VK_UP)
            movePlayer(player.row - 1, player.col);

        if (e.getKeyCode() == KeyEvent.VK_DOWN)
            movePlayer(player.row + 1, player.col);

        if (e.getKeyCode() == KeyEvent.VK_LEFT)
            movePlayer(player.row, player.col - 1);

        if (e.getKeyCode() == KeyEvent.VK_RIGHT)
            movePlayer(player.row, player.col + 1);
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}