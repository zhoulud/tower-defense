package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GameOptions {
    private JDialog dialog;
    private JPanel mainPanel, difficultyPanel, levelPanel, modePanel;
    private JButton startButton, goBackButton;
    private final String[] difficulties = {"Easy", "Normal", "Hard"};
    private final String[] modes = {"Normal Mode", "Marathon Mode"};
    private final String[] levelNames = {"Level 1", "Level 2", "Level 3", "Level 4"};
    private JButton[] difficultyButtons, modeButtons, levelButtons;
    private final ImageIcon[] levelIcons = {
            new ImageIcon("src/ressources/level1_icon.jpg"),
            new ImageIcon("src/ressources/level2_icon.jpg"),
            new ImageIcon("src/ressources/level3_icon.jpg"),
            new ImageIcon("src/ressources/level4_icon.jpg")
    };

    private int selectedDifficulty = -1;
    private int selectedMode = -1;
    private int selectedLevel = -1;
    public boolean[][] acc;
    public GameOptions(JFrame mainMenuFrame, ImageIcon backgroundImage, boolean[][] acc) {
        dialog = new JDialog(mainMenuFrame, "Select src.Game Options", true);
        dialog.setSize(800, 600);
        dialog.setLayout(new BorderLayout());

        JLabel backgroundLabel = new JLabel();
        backgroundLabel.setIcon(backgroundImage);
        backgroundLabel.setLayout(new BorderLayout(10, 10));

        mainPanel = new JPanel();
        mainPanel.setOpaque(false);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        setupDifficultyPanel();
        setupLevelPanel();
        setupModePanel();
        setupControlButtons();

        mainPanel.add(difficultyPanel);
        mainPanel.add(levelPanel);
        mainPanel.add(modePanel);
        mainPanel.add(startButton);
        mainPanel.add(goBackButton);

        backgroundLabel.add(mainPanel, BorderLayout.CENTER);
        dialog.add(backgroundLabel);
        if (acc[0][0]==false){
            acc = new boolean[][]{
                {true, false, false, false},
                {true, false, false, false},
                {true, false, false, false}
            };
        }
        else{    
            this.acc = acc;
    }
}

    private void setupDifficultyPanel() {
        difficultyPanel = new JPanel();
        difficultyPanel.setOpaque(false);
        difficultyPanel.setLayout(new FlowLayout());
        difficultyButtons = new JButton[difficulties.length];
        for (int i = 0; i < difficulties.length; i++) {
            difficultyButtons[i] = createStyledButton(difficulties[i]);
            int finalI = i;
            difficultyButtons[i].addActionListener(e -> {
                selectedDifficulty = finalI;
                highlightSelectedButton(difficultyButtons, finalI);
            });
            difficultyPanel.add(difficultyButtons[i]);
        }
    }

    private void setupLevelPanel() {
        levelPanel = new JPanel();
        levelPanel.setOpaque(false);
        levelPanel.setLayout(new GridLayout(2, 2, 10, 10)); // Grid layout for levels
        levelButtons = new JButton[levelIcons.length];
        for (int i = 0; i < levelIcons.length; i++) {
            ImageIcon resizedIcon = new ImageIcon(levelIcons[i].getImage().getScaledInstance(150, 100, Image.SCALE_SMOOTH));
            levelButtons[i] = new JButton(levelNames[i], resizedIcon);
            styleButton(levelButtons[i]);
            levelButtons[i].setVerticalTextPosition(SwingConstants.BOTTOM);
            levelButtons[i].setHorizontalTextPosition(SwingConstants.CENTER);
            final int level = i;
            levelButtons[i].addActionListener(e -> {
                selectedLevel = level;
                highlightSelectedButton(levelButtons, level);
            });
            levelPanel.add(levelButtons[i]);
        }
    }

    private void setupModePanel() {
        modePanel = new JPanel();
        modePanel.setOpaque(false);
        modePanel.setLayout(new FlowLayout());
        modeButtons = new JButton[modes.length];
        for (int i = 0; i < modes.length; i++) {
            modeButtons[i] = createStyledButton(modes[i]);
            int finalI = i;
            modeButtons[i].addActionListener(e -> {
                selectedMode = finalI;
                highlightSelectedButton(modeButtons, finalI);
            });
            modePanel.add(modeButtons[i]);
        }
    }

    private void setupControlButtons() {
        startButton = createStyledButton("Start Playing");
        startButton.addActionListener(e -> {
            if ((selectedDifficulty==-1)||(selectedLevel==-1)||(selectedMode==-1)){
                JOptionPane.showMessageDialog(null, "Veuillez tous remplir.:");
            }
            else if (acc[selectedDifficulty][selectedLevel] && !(selectedMode==-1)) {
                startGame(); // Commencez le jeu
            }
            else {
                JOptionPane.showMessageDialog(null, "Vous n'avez pas débloqué le niveau:");
            }
        });
    
        goBackButton = createStyledButton("Go Back");
        goBackButton.addActionListener(e -> dialog.dispose());
    }
    

    private void startGame() {
        System.out.println("Starting game with Difficulty: " + (selectedDifficulty+1) +
                ", Mode: " + selectedMode + ", Level: " + (selectedLevel + 1));
        dialog.dispose();
        new Game (acc, selectedLevel,selectedDifficulty, selectedMode);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        styleButton(button);
        return button;
    }

    private void styleButton(JButton button) {
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setForeground(Color.YELLOW);
            }
            public void mouseExited(MouseEvent evt) {
                if (!button.isSelected()) {
                    button.setForeground(Color.WHITE);
                }
            }
        });
    }


    private void highlightSelectedButton(JButton[] buttons, int selectedIndex) {
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setForeground(i == selectedIndex ? Color.YELLOW : Color.WHITE);
            buttons[i].setSelected(i == selectedIndex);
        }
    }

    public void show() {
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }

    // Main method for testing
    /*public static void main(String[] args) {
        JFrame mainMenuFrame = new JFrame();
        mainMenuFrame.setSize(800, 600);
        boolean[][] acc = {
            {true, false, false, false},
            {true, false, false, false},
            {true, false, false, false}
        };
        mainMenuFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ImageIcon backgroundImage = new ImageIcon("path/to/your/background.jpg");
        GameOptions options = new GameOptions(mainMenuFrame, backgroundImage,acc);
        options.show();
    }*/
}
