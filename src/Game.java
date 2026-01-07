import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Game {
    JFrame window;
    Container con;
    JPanel titlePanel, gameStartPanel, mainTextPanel, choiceButtonPanel , playerPanel;
    JButton startButton , choice1 , choice2 , choice3 , choice4;
    JLabel titleLabel;
    JLabel hpNameL;
    JLabel hpNumL;
    JLabel wpL;
    JLabel wpNameL;
    JTextArea mainTextArea;
    Font titleFont = new Font("Times New Roman", Font.PLAIN, 76);
    Font normalFont = new Font("Times New Roman", Font.PLAIN, 28);
    TitleScreenHandler tshandler = new TitleScreenHandler();
    int healthpoints;
    String weapon;

    public static void main(String[] args) {
        new Game();
    }

    public Game() {
        window = new JFrame();
        window.setSize(1000, 800);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.getContentPane().setBackground(Color.BLACK);
        window.setLayout(null);
        window.setVisible(true);
        con = window.getContentPane();

        // Title Panel - centered horizontally, positioned in upper third
        titlePanel = new JPanel();
        titlePanel.setBounds(100, 150, 800, 120);  // Wider, better centered
        titlePanel.setBackground(Color.black);

        titleLabel = new JLabel("Kapila vs CryKoha");
        titleLabel.setForeground(Color.white);
        titleLabel.setFont(titleFont);
        titlePanel.add(titleLabel);

        // Start Button Panel - centered, positioned below title
        gameStartPanel = new JPanel();
        gameStartPanel.setBounds(350, 400, 300, 100);  // Better centered
        gameStartPanel.setBackground(Color.black);

        startButton = new JButton("START");
        startButton.setBackground(Color.black);
        startButton.setForeground(Color.white);
        startButton.setFont(normalFont);
        startButton.addActionListener(tshandler);
        startButton.setFocusPainted(false);  // Remove button focus border
        gameStartPanel.add(startButton);

        con.add(titlePanel);
        con.add(gameStartPanel);
    }

    public void GameScreenPanel() {
        titlePanel.setVisible(false);
        gameStartPanel.setVisible(false);

        // Main Text Panel - positioned in upper half, wider for better readability
        mainTextPanel = new JPanel();
        mainTextPanel.setBounds(100, 200, 800, 250);  // x=100, y=100, w=800, h=300
        mainTextPanel.setBackground(Color.black);

        mainTextArea = new JTextArea();
        mainTextArea.setBounds(100, 100, 600, 250);
        mainTextArea.setBackground(Color.black);
        mainTextArea.setForeground(Color.white);
        mainTextArea.setFont(normalFont);
        mainTextArea.setLineWrap(true);
        mainTextArea.setWrapStyleWord(true);  // Wrap at word boundaries
        mainTextArea.setEditable(false);  // Prevent user editing
        mainTextArea.setText("Your adventure begins here...");  // Test text
        mainTextPanel.add(mainTextArea);

        // Choice Button Panel - positioned below text, centered
        choiceButtonPanel = new JPanel();
        choiceButtonPanel.setBounds(200, 450, 600, 250);  // More space for buttons
        choiceButtonPanel.setBackground(Color.black);
        choiceButtonPanel.setLayout(new GridLayout(4, 1, 10, 10));// 4 rows, gaps of 10px

        choice1= new JButton();
        choice1.setBounds(100,100,600,75);
        choice1.setBackground(Color.black);
        choice1.setForeground(Color.white);
        choiceButtonPanel.add(choice1);

        choice2= new JButton();
        choice2.setBounds(100,100,600,75);
        choice2.setBackground(Color.black);
        choice2.setForeground(Color.white);
        choiceButtonPanel.add(choice2);

        choice3= new JButton();
        choice3.setBounds(100,100,600,75);
        choice3.setBackground(Color.black);
        choice3.setForeground(Color.white);
        choiceButtonPanel.add(choice3);

        choice4= new JButton();
        choice4.setBounds(100,100,600,75);
        choice4.setBackground(Color.black);
        choice4.setForeground(Color.white);
        choiceButtonPanel.add(choice4);

        Player();

        playerPanel= new JPanel();
        playerPanel.setBounds(100,50,800,75);
        playerPanel.setBackground(Color.black);
        playerPanel.setLayout(new GridLayout(1,4));

        hpNameL = new JLabel("Hp :");
        hpNameL.setForeground(Color.white);
        hpNameL.setFont(normalFont);
        playerPanel.add(hpNameL);

        hpNumL = new JLabel("" +healthpoints);
        hpNumL.setForeground(Color.white);
        hpNumL.setFont(normalFont);
        playerPanel.add(hpNumL);

        wpL = new JLabel("Weapon :");
        wpL.setForeground(Color.white);
        wpL.setFont(normalFont);
        playerPanel.add(wpL);

        wpNameL = new JLabel(weapon);
        wpNameL.setForeground(Color.white);
        wpNameL.setFont(normalFont);
        playerPanel.add(wpNameL);

        con.add(playerPanel);
        con.add(mainTextPanel);
        con.add(choiceButtonPanel);

        // Refresh the display
        window.revalidate();
        window.repaint();
    }

    public void Player(){
        healthpoints=20;
        weapon= "Hand";

    }

    public class TitleScreenHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            GameScreenPanel();
        }
    }
}