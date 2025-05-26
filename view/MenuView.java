package view;

import controller.Controller;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

/**
 * Représente la fenêtre principale de l'application avec un menu,
 * une sélection de niveaux, et l'écran de jeu.
 */
public class MenuView extends JFrame {
    private Controller controller;
    private CardLayout cardLayout;
    private JPanel cardLayoutPanel, mainPanel, menuPanel, levelsPanel, gamePanel;
    GridBagConstraints gbc;

    private JButton menuCard, levelsCard, gameCard;

    private List<JButton> levelButtonList;

    private Color green, pink, black;

    private JLabel titre;

    private JButton muteButton;
    private boolean isMuted = false;

    /**
     * Crée une nouvelle interface de menu avec les différents panneaux :
     * menu principal, sélection de niveaux, écran de jeu.
     *
     * @param grid       La grille de jeu affichée dans l'onglet "Jeu".
     * @param controller Le contrôleur principal.
     */
    public MenuView(GridView grid, Controller controller) {
        this.controller = controller;
        cardLayout = new CardLayout();
        cardLayoutPanel = new JPanel(); // Panel qui contiendra les boutons pour choisir quel panel sera affiché
        mainPanel = new JPanel(cardLayout);
        menuPanel = new JPanel(); // Menu de démarrage
        levelsPanel = new JPanel(); // Panel qui proposera les différents niveaux disponibles
        this.gamePanel = grid; // Ecran de jeu initialisé dans GridView

        menuCard = new JButton("Menu"); // Acces vers menuPanel
        levelsCard = new JButton("Niveaux"); // Acces vers levelsPanel
        gameCard = new JButton("Jeu"); // Acces vers l'ecran de jeu

        levelButtonList = new ArrayList<>();

        green = new Color(36, 159, 156);
        pink = new Color(237, 27, 120);
        black = new Color(24, 24, 24);

        initUI();
        initCLPanel();
        initMenu();
        initNiveaux();
    }

    /**
     * Initialise la fenêtre principale (titre, taille, disposition).
     */
    public void initUI() { // Initialise le Frame
        setLayout(new BorderLayout());
        setTitle("QuadLine");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;
        setSize((int) (0.9 * screenWidth), (int) (0.9 * screenHeight));
        setLocationRelativeTo(null);

        add(cardLayoutPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
    }

    /**
     * Initialise le CardLayout Panel (menu en haut avec les boutons de navigation).
     */
    public void initCLPanel() {
        stylizeButton(menuCard);
        stylizeButton(levelsCard);
        stylizeButton(gameCard);

        mainPanel.add(menuPanel, "Menu");
        mainPanel.add(levelsPanel, "Niveaux");
        mainPanel.add(gamePanel, "Jeu");

        cardLayoutPanel.add(menuCard);
        cardLayoutPanel.add(levelsCard);
        cardLayoutPanel.add(gameCard);
        cardLayoutPanel.setBackground(green);
    }

    /**
     * Initialise le Menu de démarrage (titre du jeu, bouton mute).
     */
    public void initMenu() {
        titre = new JLabel("SquidLine");
        titre.setFont(new Font("Arial", Font.BOLD, 60));
        titre.setForeground(Color.WHITE);
        titre.setAlignmentX(Component.CENTER_ALIGNMENT);

        muteButton = new JButton("Mute");
        stylizeButton(muteButton);

        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(black);

        menuPanel.add(titre);
        menuPanel.add(Box.createVerticalStrut(15));
        menuPanel.add(muteButton);
    }

    /**
     * Initialise le menu de choix des niveaux.
     */
    public void initNiveaux() {
        levelsPanel.setBackground(black);
        levelsPanel.setLayout(new BoxLayout(levelsPanel, BoxLayout.Y_AXIS));
        levelsPanel.add(Box.createVerticalStrut(5));

        for (int i = 1; i <= 10; i++) {
            newLevelButton(i);
        }

        for (JButton btn : levelButtonList) {
            levelsPanel.add(btn);
            levelsPanel.add(Box.createVerticalStrut(15)); // espace entre les boutons
            btn.addActionListener(e -> {
                controller.levelClicked(btn);
            });
        }
    }

    /**
     * Crée un nouveau bouton pour un niveau donné.
     *
     * @param level Le numéro du niveau.
     */
    public void newLevelButton(int level) {
        JButton levelButton = new JButton("Niveau " + level);
        levelButton.putClientProperty("level", level);
        stylizeButton(levelButton);
        levelButtonList.add(levelButton);
    }

    /**
     * Applique un style uniforme à un bouton.
     *
     * @param button Le bouton à styliser.
     */
    public void stylizeButton(JButton button) {
        button.setBackground(pink);
        button.setForeground(Color.WHITE);
        button.setPreferredSize(new Dimension(120, 30));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBorderPainted(false);
    }

    /**
     * Remplace l'ancien écran de jeu par un nouveau.
     *
     * @param newGridView Le nouveau GridView à afficher.
     */
    public void setGamePanel(GridView newGridView) {
        mainPanel.remove(gamePanel);
        gamePanel = newGridView;
        mainPanel.add(gamePanel, "Jeu");
        revalidate();
        repaint();
    }

    // * GETTERS

    /**
     * Getter de liste de levelButton.
     */
    public List<JButton> getLevelButtonList() {
        return levelButtonList;
    }

    /**
     * Getter de menuCard.
     */
    public JButton getMenuCard() {
        return menuCard;
    }

    /**
     * Getter de levelsCard.
     */
    public JButton getLevelsCard() {
        return levelsCard;
    }

    /**
     * Getter de gameCard.
     */
    public JButton getGameCard() {
        return gameCard;
    }

    /**
     * Getter de cardLayout.
     */
    public CardLayout getCardLayout() {
        return cardLayout;
    }

    /**
     * Getter de mainPanel.
     */
    public JPanel getMainPanel() {
        return mainPanel;
    }

    /**
     * Getter de muteButton.
     */
    public JButton getMuteButton() {
        return muteButton;
    }
}
