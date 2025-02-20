import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class MenuView extends JFrame {

    private CardLayout cardLayout;
    private JPanel cardLayoutPanel;
    private JPanel mainPanel;
    private JPanel menuPanel;
    private JPanel levelsPanel;
    private JPanel gamePanel;

    private JButton menuButton;
    private JButton levelsButton;
    private JButton playButton;
    private JButton settingsButton;
    private JButton level1Button;

    private JLabel titre;

    public MenuView() {
        cardLayout = new CardLayout();
        cardLayoutPanel = new JPanel(); // Panel qui contiendra les boutons pour choisir quel panel sera affiché
        mainPanel = new JPanel(cardLayout);
        menuPanel = new JPanel(); // Menu de démarrage
        levelsPanel = new JPanel(); // Panel qui proposera les différents niveaux disponibles

        playButton = new JButton("Jouer"); // dernière partie ou première si pas de sauvegarde
        settingsButton = new JButton("Paramètres"); // paramètres
        level1Button = new JButton("Niveau 1"); // premier niveau

        initUI();
        initCLPanel();
        initMenu();
        initNiveaux();
    }

    // pour décharger le constructeur et initialiser les panels

    public void initUI(){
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
        menuButton = new JButton("Menu"); 
        menuButton.setBackground(new Color(237,27,120)); // RGB rose
        menuButton.setForeground(Color.WHITE);
        
        levelsButton = new JButton("Niveaux"); // Panel de choix des niveaux
        levelsButton.setBackground(new Color(237,27,120));
        levelsButton.setForeground(Color.WHITE);
        
        mainPanel.add(menuPanel, "Menu");
        mainPanel.add(levelsPanel, "Niveaux");

        cardLayoutPanel.add(menuButton);
        cardLayoutPanel.add(levelsButton);
        cardLayoutPanel.setBackground(new Color(24,24,24)); // RGB noir anthracite
    }

    public void initMenu(){ // Initialise le Menu de démarrage
        JLabel titre = new JLabel("QuadLine");
        titre.setFont(new Font("Arial", Font.BOLD, 60));
        titre.setForeground(Color.WHITE);
        titre.setAlignmentX(Component.CENTER_ALIGNMENT);

        playButton.setBackground(new Color(237,27,120));
        playButton.setPreferredSize(new Dimension(120,30));
        playButton.setForeground(Color.WHITE);
        playButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        settingsButton.setBackground(new Color(237,27,120));
        settingsButton.setPreferredSize(new Dimension(120,30));
        settingsButton.setForeground(Color.WHITE);
        settingsButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(new Color(36,159,156)); // RGB vert "teal"
        menuPanel.add(titre);
        menuPanel.add(playButton);
        menuPanel.add(settingsButton);
    }

    public void initNiveaux(){ // Initialise le menu de choix des niveaux
        levelsPanel.setLayout(new BorderLayout());
        levelsPanel.setBackground(new Color(237,27,120)); 

        level1Button.setBackground(new Color(24,24,24));
        level1Button.setForeground(Color.WHITE);

        levelsPanel.add(level1Button, BorderLayout.CENTER);
    }

    public JButton getMenuButton(){
        return menuButton;
    }

    public JButton getLevelsButton(){
        return levelsButton;
    }

    public CardLayout getCardLayout(){
        return cardLayout;
    }

    public JPanel getMainPanel(){
        return mainPanel;
    }
}
