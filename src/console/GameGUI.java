package console;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GameGUI extends JFrame {
    private final String[][] map;
    private final Mob mob;
    private final int cellSize = 30; // Size of each cell in pixels

    public GameGUI(String[][] map, Mob mob) {
        this.map = map;
        this.mob = mob;
        initUI();
    }

    private void initUI() {
        setTitle("Tower Defense Game");
        setSize(map[0].length * cellSize + 10, map.length * cellSize + 30);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawMap(g);
            }
        };

        add(panel);
        setVisible(true);
    }

    private void drawMap(Graphics g) {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (j == (int) mob.Mx && i == (int) mob.My) {
                    g.setColor(Color.RED); // Color for Mob
                } else if (map[i][j].equals("1")) {
                    g.setColor(Color.WHITE); // Color for path
                } else if (map[i][j].equals("2")) {
                    g.setColor(Color.BLACK); // Color for obstacle
                } else if (map[i][j].equals("3")) {
                    g.setColor(Color.GREEN); // Color for target
                } else {
                    g.setColor(Color.GRAY); // Color for other cells
                }
                g.fillRect(j * cellSize, i * cellSize, cellSize, cellSize);
            }
        }
    }

    public void update() {
        repaint();
    }

    public static void main(String[] args) {
        // Your map initialization
        String[][] map = Map.makeMap();

        // Create and place Mob
        Mob mob = new Mob(100, 1, 10); // Example Mob parameters
        mob.Mx = 1;
        mob.My = 0;

        GameGUI gameGUI = new GameGUI(map, mob);

        // Simulate movement
        ArrayList<Mob> mobs = new ArrayList<>();
        mobs.add(mob);
        for (int i = 0; i < 100; i++) {
            MobMovement.moveMobs(mobs, map, mobs);
            gameGUI.update();
            try {
                Thread.sleep(500); // Wait for half a second
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
