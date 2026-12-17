package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainMenu {
    private JFrame frame;
    private JButton startButton, creditsButton, exitButton;
    private JPanel buttonsPanel;
    private JLabel backgroundLabel;
    ImageIcon backgroundImage = new ImageIcon(new ImageIcon("src/ressources/mainMenu.jpg").getImage().getScaledInstance(800, 600, Image.SCALE_SMOOTH));
    public boolean[][] access;

    public MainMenu(boolean[][] access) {
         frame = new JFrame("Game Main Menu");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600); // Window size

         backgroundLabel = new JLabel(backgroundImage);
        backgroundLabel.setLayout(new BoxLayout(backgroundLabel, BoxLayout.PAGE_AXIS));

         buttonsPanel = new JPanel();
        buttonsPanel.setOpaque(false);
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));

         startButton = createStyledButton("Start Game");
        creditsButton = createStyledButton("Credits");
        exitButton = createStyledButton("Exit");

         startButton.addActionListener(e -> startGame());
        creditsButton.addActionListener(e -> showCredits());
        exitButton.addActionListener(e -> System.exit(0));

         buttonsPanel.add(Box.createVerticalGlue());
        buttonsPanel.add(startButton);
        buttonsPanel.add(creditsButton);
        buttonsPanel.add(exitButton);
        buttonsPanel.add(Box.createVerticalGlue());

        backgroundLabel.add(buttonsPanel);

         frame.add(backgroundLabel, BorderLayout.CENTER);
        if (access[0][0]==false){
             this.access = new boolean[][] {{true, false, false, false},{true, false, false, false},{true, false, false, false}};
        }
        else{
            this.access = access;
        }
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setOpaque(false);
        button.setBorderPainted(false);
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setForeground(Color.YELLOW);
            }
            public void mouseExited(MouseEvent evt) {
                button.setForeground(Color.WHITE);
            }
        });
        return button;
    }


    public void show() {
        frame.setVisible(true);
    }

    private void startGame() {
        GameOptions options = new GameOptions(frame, backgroundImage, access);
        options.show();
        
        frame.dispose();
    }

    private void showCredits() {
         JDialog creditsDialog = new JDialog(frame, "Credits", true);
        creditsDialog.getContentPane().setBackground(new Color(45, 45, 45));
        creditsDialog.setLayout(new BorderLayout());
        creditsDialog.setSize(400, 200);

        JLabel creditsLabel = new JLabel(
                "<html><center><font color='white'>Ce jeu a été développé par :<br>Isaac SEMANI<br>Ludovic ZHOU</font></center></html>",
                SwingConstants.CENTER);
        creditsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        creditsDialog.add(creditsLabel, BorderLayout.CENTER);

         JButton closeButton = new JButton("Close");
        closeButton.setFont(new Font("Arial", Font.BOLD, 14));
        closeButton.setForeground(Color.WHITE);
        closeButton.setBackground(new Color(100, 100, 100));
        closeButton.setBorderPainted(false);
        closeButton.setFocusPainted(false);
        closeButton.setContentAreaFilled(false);
        closeButton.setOpaque(true);
        closeButton.addActionListener(e -> creditsDialog.dispose());
        creditsDialog.add(closeButton, BorderLayout.PAGE_END);

         creditsDialog.setLocationRelativeTo(frame);

         creditsDialog.setVisible(true);
    }

    public static void main(String[] args) {
        boolean[][] access = {
            {true, false, false, false},
            {true, false, false, false},
            {true, false, false, false}
        };
    
        MainMenu menu = new MainMenu(access);
        menu.show();
    }
    
}
