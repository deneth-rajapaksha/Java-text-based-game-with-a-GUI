import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Game {
    JFrame window;
    Container con;
    JPanel titlePanel, gameStartPanel, mainTextPanel, choiceButtonPanel, playerPanel;
    JButton startButton, choice1, choice2, choice3, choice4;
    JLabel titleLabel, hpNameL, hpNumL, wpL, wpNameL, harpicL, harpicNumL;
    JTextArea mainTextArea;
    Font titleFont = new Font("Times New Roman", Font.PLAIN, 76);
    Font normalFont = new Font("Times New Roman", Font.PLAIN, 28);
    Font mainTextFont = new Font("Times New Roman", Font.PLAIN, 16);
    TitleScreenHandler tshandler = new TitleScreenHandler();
    ChoiceHandler choicehandler = new ChoiceHandler();

    int healthpoints;
    String weapon, position;
    int harpicCount = 0;
    boolean hasTome = false;

    public static void main(String[] args) {
        new Game();
    }

    public Game() {
        window = new JFrame();
        window.setSize(1000, 800);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.getContentPane().setBackground(Color.BLACK);
        window.setLayout(null);
        con = window.getContentPane();

        // Title Panel
        titlePanel = new JPanel();
        titlePanel.setBounds(100, 150, 800, 120);
        titlePanel.setBackground(Color.black);
        titleLabel = new JLabel("Kapila vs CryKoha");
        titleLabel.setForeground(Color.white);
        titleLabel.setFont(titleFont);
        titlePanel.add(titleLabel);

        // Start Button Panel
        gameStartPanel = new JPanel();
        gameStartPanel.setBounds(350, 400, 300, 100);
        gameStartPanel.setBackground(Color.black);
        startButton = new JButton("START");
        startButton.setBackground(Color.black);
        startButton.setForeground(Color.white);
        startButton.setFont(normalFont);
        startButton.addActionListener(tshandler);
        startButton.setFocusPainted(false);
        gameStartPanel.add(startButton);

        con.add(titlePanel);
        con.add(gameStartPanel);

        window.setVisible(true);
    }

    public void GameScreenPanel() {
        titlePanel.setVisible(false);
        gameStartPanel.setVisible(false);
        initPlayer();

        // Player panel
        playerPanel = new JPanel();
        playerPanel.setBounds(100, 50, 800, 75);
        playerPanel.setBackground(Color.black);
        playerPanel.setLayout(new GridLayout(1, 6));
        hpNameL = new JLabel("HP :");
        hpNameL.setForeground(Color.white);
        hpNameL.setFont(normalFont);
        playerPanel.add(hpNameL);
        hpNumL = new JLabel("" + healthpoints);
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
        harpicL = new JLabel("Harpic :");
        harpicL.setForeground(Color.white);
        harpicL.setFont(normalFont);
        playerPanel.add(harpicL);
        harpicNumL = new JLabel("" + harpicCount);
        harpicNumL.setForeground(Color.white);
        harpicNumL.setFont(normalFont);
        playerPanel.add(harpicNumL);
        con.add(playerPanel);

        // Main text
        mainTextPanel = new JPanel();
        mainTextPanel.setBounds(100, 200, 800, 250);
        mainTextPanel.setBackground(Color.black);
        mainTextArea = new JTextArea("Your adventure begins here...");
        mainTextArea.setBounds(100, 100, 600, 250);
        mainTextArea.setBackground(Color.black);
        mainTextArea.setForeground(Color.white);
        mainTextArea.setFont(mainTextFont);
        mainTextArea.setLineWrap(true);
        mainTextArea.setWrapStyleWord(true);
        mainTextArea.setEditable(false);
        mainTextPanel.add(mainTextArea);
        con.add(mainTextPanel);

        // Choice buttons
        choiceButtonPanel = new JPanel();
        choiceButtonPanel.setBounds(200, 450, 600, 250);
        choiceButtonPanel.setBackground(Color.black);
        choiceButtonPanel.setLayout(new GridLayout(4, 1, 10, 10));
        choice1 = new JButton();
        choice2 = new JButton();
        choice3 = new JButton();
        choice4 = new JButton();
        JButton[] choices = {choice1, choice2, choice3, choice4};
        for (int i = 0; i < choices.length; i++) {
            choices[i].setBackground(Color.black);
            choices[i].setForeground(Color.white);
            choices[i].setFont(normalFont);
            choices[i].setFocusPainted(false);
            choices[i].addActionListener(choicehandler);
            choices[i].setActionCommand("c" + (i + 1));
            choiceButtonPanel.add(choices[i]);
        }
        con.add(choiceButtonPanel);

        window.revalidate();
        window.repaint();

        introScene(); // start the story
    }

    public void initPlayer() {
        healthpoints = 100;
        weapon = "Hand";
        harpicCount = 0;
        hasTome = false;
    }

    // === STORY SCENES ===

    public void introScene() {
        position = "intro";
        mainTextArea.setText("""
Kapila: Hi Friends! Let's—
CryKoha: Koaw Koaw!!
Kapila: start today—
CryKoha: Koaw Koaw!!
Kapila: We are—
CryKoha: Koaw Koaw!!

ENGRAGED Kapila: "Adanam Mu Kanawa Magen"
""");
        choice1.setText("Leave room and attack tree");
        choice2.setText("Keep recording (ignore noise)");
        choice3.setText("");
        choice4.setText("");
    }

    public void attackTree() {
        position = "attackTree";
        mainTextArea.setText("""
Kapila leaves the room and strikes the tree.
CryKoha falls from it and attacks!
""");
        choice1.setText("Attack CryKoha");
        choice2.setText("Run back inside");
        choice3.setText("");
        choice4.setText("");
        gainHarpic(); // safe action
    }

    public void attackKoha() {
        position = "attackKoha";
        int damage = (weapon.equals("Hand")) ? 15 : 25;
        mainTextArea.setText("You strike CryKoha dealing " + damage + " damage!\nCryKoha escapes as a bird!");
        choice1.setText("Follow CryKoha");
        choice2.setText("");
        choice3.setText("");
        choice4.setText("");
        gainHarpic(); // safe action
    }

    public void followKoha() {
        position = "roadScene";
        mainTextArea.setText("""
Maniya: Cry_Koha flew across the road!
Bus_Picca: Knock him at all costs!
Kapila: Damn! I must cross this road carefully.
""");
        choice1.setText("Run across recklessly (-20 HP)");
        choice2.setText("Wait and time your move");
        choice3.setText("Use Harpic (if you have)");
        choice4.setText("");
    }

    public void tikTokScene() {
        position = "tiktokScene";
        mainTextArea.setText("""
Kapila reaches the lake and meets TikTok_Malli and his gang.
TikTok_Malli: Adooo look! That guy called our videos cringe!
""");
        choice1.setText("Fight head-on (-15 HP)");
        choice2.setText("Use Harpic (3x damage)");
        choice3.setText("Run away (-10 HP)");
        choice4.setText("");
    }

    public void padirimuniScene() {
        position = "padirimuniScene";
        mainTextArea.setText("""
Salmon Padirimuni: Choose wisely, Kapila!
1. Watch Dewani Inima
2. Watch Sangeethaya
3. Attack Padirimuni
""");
        choice1.setText("Watch Dewani Inima (Death)");
        choice2.setText("Watch Sangeethaya (Death)");
        choice3.setText("Attack Padirimuni");
        choice4.setText("");
    }

    public void padirimuniBattle() {
        position = "padiriBattle";
        mainTextArea.setText("""
Padirimuni turns into a demon mage and hurls fireballs!
Collect 5 Harpics and purify him.
""");
        choice1.setText("Use Harpic to purify him");
        choice2.setText("Wait too long (Death)");
        choice3.setText("");
        choice4.setText("");
    }

    public void mazeScene() {
        position = "mazeScene";
        mainTextArea.setText("""
Ux Orb: Become mine Kapila, or be trapped forever!
Kapila: Never! Let me out!
""");
        choice1.setText("Go left");
        choice2.setText("Go right");
        choice3.setText("Go straight");
        choice4.setText("");
        gainHarpic(); // safe action
    }

    public void meetGoat() {
        position = "meetGoat";
        mainTextArea.setText("""
Goat_Die_Pie: Use this magic tome after defeating Koha.
""");
        hasTome = true;
        choice1.setText("Continue to final chamber");
        choice2.setText("");
        choice3.setText("");
        choice4.setText("");
        gainHarpic();
    }

    public void finalBattle() {
        position = "finalBattle";
        mainTextArea.setText("""
CryKoha: You killed Orb! I’ll rip you apart!
Kapila: This ends now.
""");
        choice1.setText("Fight with Hand (-30 HP)");
        choice2.setText("Use Magic Tome (Win)");
        choice3.setText("");
        choice4.setText("");
    }

    public void death(String reason) {
        position = "dead";
        mainTextArea.setText("You Died! Cause: " + reason);
        choice1.setText("Restart");
        choice2.setText("");
        choice3.setText("");
        choice4.setText("");
    }

    public void win() {
        position = "win";
        mainTextArea.setText("""
Koha transforms into Maniya!
Kapila: Maniya? What’s going on?!
The mystery continues...
""");
        choice1.setText("Play Again");
        choice2.setText("");
        choice3.setText("");
        choice4.setText("");
    }

    // === HARPIC SYSTEM ===
    public void gainHarpic() {
        harpicCount++;
        updatePlayerPanel();
    }

    public void useHarpic() {
        if (harpicCount > 0) {
            healthpoints += 5;
            harpicCount--;
            updatePlayerPanel();
            mainTextArea.append("\nYou used Harpic! +5 HP");
        } else {
            healthpoints -= 10;
            updatePlayerPanel();
            mainTextArea.append("\nYou had no Harpic! Lost 10 HP!");
        }
        checkDeath();
    }

    public void updatePlayerPanel() {
        hpNumL.setText("" + healthpoints);
        wpNameL.setText(weapon);
        harpicNumL.setText("" + harpicCount);
    }

    public void checkDeath() {
        if (healthpoints <= 0) {
            death("HP reached 0");
        }
    }

    // === EVENT HANDLER ===
    public class TitleScreenHandler implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            GameScreenPanel();
        }
    }

    public class ChoiceHandler implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String yourChoice = e.getActionCommand();

            switch (position) {
                case "intro" -> {
                    if (yourChoice.equals("c1")) attackTree();
                    else if (yourChoice.equals("c2")) {
                        healthpoints -= 10;
                        updatePlayerPanel();
                        mainTextArea.setText("CryKoha attacks you! You lose 10 HP.");
                        choice1.setText("Attack CryKoha");
                        choice2.setText("");
                    } else return; // empty choice
                    checkDeath();
                }
                case "attackTree" -> {
                    if (yourChoice.equals("c1")) attackKoha();
                    else if (yourChoice.equals("c2")) death("Cowardice");
                    else return;
                    checkDeath();
                }
                case "attackKoha" -> followKoha();
                case "roadScene" -> {
                    if (yourChoice.equals("c1")) {
                        healthpoints -= 20;
                        updatePlayerPanel();
                    } else if (yourChoice.equals("c2")) gainHarpic();
                    else if (yourChoice.equals("c3")) useHarpic();
                    else return;
                    checkDeath();
                    tikTokScene();
                }
                case "tiktokScene" -> {
                    if (yourChoice.equals("c1")) healthpoints -= 15;
                    else if (yourChoice.equals("c2")) useHarpic();
                    else if (yourChoice.equals("c3")) healthpoints -= 10;
                    else return;
                    updatePlayerPanel();
                    checkDeath();
                    padirimuniScene();
                }
                case "padirimuniScene" -> {
                    if (yourChoice.equals("c1") || yourChoice.equals("c2")) death("Fell into Eternal Despair");
                    else if (yourChoice.equals("c3")) padirimuniBattle();
                    else return;
                }
                case "padiriBattle" -> {
                    if (yourChoice.equals("c1")) mazeScene();
                    else if (yourChoice.equals("c2")) death("Burned by fireballs");
                    else return;
                }
                case "mazeScene" -> {
                    if (yourChoice.equals("c1") || yourChoice.equals("c2") || yourChoice.equals("c3")) meetGoat();
                    else return;
                }
                case "meetGoat" -> finalBattle();
                case "finalBattle" -> {
                    if (yourChoice.equals("c1")) {
                        healthpoints -= 30;
                        updatePlayerPanel();
                        checkDeath();
                    } else if (yourChoice.equals("c2") && hasTome) win();
                    else return;
                }
                case "dead", "win" -> introScene();
            }
        }
    }
}
