package mechanic;
import javax.swing.*;
import javax.swing.border.Border;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class MenuView extends JFrame {

    private CardLayout cardLayout;
    private JPanel cardLayoutPanel;
    private JPanel mainPanel;
    private JPanel menuPanel;
    private JPanel levelsPanel;
    private JPanel gamePanel; // pour Willy
    GridBagConstraints gbc;

    private JButton menuButton;
    private JButton levelsButton;
    private JButton playButton;
    private JButton settingsButton;
    private JButton level1Button;
    private JButton gameButton;

    private Color green, pink, black;

    private JLabel titre;

    public MenuView() {
        cardLayout = new CardLayout();
        cardLayoutPanel = new JPanel(); // Panel qui contiendra les boutons pour choisir quel panel sera affiché
        mainPanel = new JPanel(cardLayout);
        menuPanel = new JPanel(); // Menu de démarrage
        levelsPanel = new JPanel(); // Panel qui proposera les différents niveaux disponibles
        gamePanel = new Grid(5, 5); // Ecran de jeu

        menuButton = new JButton("Menu"); // Acces vers menuPanel
        levelsButton = new JButton("Niveaux"); // Acces vers levelsPanel
        gameButton = new JButton("Jeu"); // Acces vers l'ecran de jeu
        playButton = new JButton("Jouer"); // dernière partie ou première si pas de sauvegarde
        settingsButton = new JButton("Paramètres"); // paramètres
        level1Button = new JButton("Niveau 1"); // premier niveau

        green = new Color(36,159,156);
        pink = new Color(237,27,120);
        black = new Color(24,24,24);

        initUI();
        initCLPanel();
        initMenu();
        initNiveaux();
    }

    // pour décharger le constructeur et initialiser les panels

    public void initUI(){ // Initialise le Frame
        setLayout(new BorderLayout());
        setTitle("QuadLine");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;
        setSize((int)(0.9 * screenWidth), (int)(0.9 * screenHeight));
        setLocationRelativeTo(null);

        add(cardLayoutPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
    }

    public void initCLPanel(){ // Initialise le CardLayout Panel
        stylizeButton(menuButton);
        stylizeButton(levelsButton);
        stylizeButton(gameButton);
        
        mainPanel.add(menuPanel, "Menu");
        mainPanel.add(levelsPanel, "Niveaux");
        mainPanel.add(gamePanel, "Jeu");

        cardLayoutPanel.add(menuButton);
        cardLayoutPanel.add(levelsButton);
        cardLayoutPanel.add(gameButton);
        cardLayoutPanel.setBackground(green); 
    }

    public void initMenu(){ // Initialise le Menu de démarrage
        titre = new JLabel("QuadLine");
        titre.setFont(new Font("Arial", Font.BOLD, 60));
        titre.setForeground(Color.WHITE);
        titre.setAlignmentX(Component.CENTER_ALIGNMENT);

        stylizeButton(playButton);
        stylizeButton(settingsButton);

        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(black);
        menuPanel.add(titre);
        menuPanel.add(playButton);
        menuPanel.add(Box.createVerticalStrut(5));
        menuPanel.add(settingsButton);
    }

    public void initNiveaux(){ // Initialise le menu de choix des niveaux
        levelsPanel.setLayout(new BorderLayout());
        levelsPanel.setBackground(black); 
        levelsPanel.setLayout(new BoxLayout(levelsPanel, BoxLayout.Y_AXIS));
        
        stylizeButton(level1Button);

        levelsPanel.add(level1Button);
    }

    //public void initGamePanel(){ // Initialise l'écran de test de Willy
        //gamePanel.setLayout(new BorderLayout());
        //Grid grid = new Grid(5, 5);
        //gamePanel.add(grid, BorderLayout.CENTER);
    //}

    public void stylizeButton(JButton button){
        button.setBackground(pink); 
        button.setForeground(Color.WHITE);
        button.setPreferredSize(new Dimension(120,30));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBorderPainted(false);
    }

    public JButton getMenuButton(){
        return menuButton;
    }

    public JButton getLevelsButton(){
        return levelsButton;
    }

    public JButton getGameButton(){
        return gameButton;
    }

    public CardLayout getCardLayout(){
        return cardLayout;
    }

    public JPanel getMainPanel(){
        return mainPanel;
    }
}
