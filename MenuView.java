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
    private JButton menuButton;
    private JButton levelsButton;

    private JLabel titre;

    public MenuView() {

        setLayout(new BorderLayout());
        setTitle("QuadLine");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;
        setSize((int)(0.9 * screenWidth), (int)(0.9 * screenHeight));
        setLocationRelativeTo(null);

        JLabel titre = new JLabel("QuadLine");
        titre.setFont(new Font("Arial", Font.BOLD, 60));
        titre.setForeground(Color.WHITE);

        cardLayout = new CardLayout();
        cardLayoutPanel = new JPanel(); // Panel qui contiendra les boutons pour choisir quel panel sera affiché
        mainPanel = new JPanel(cardLayout);
        menuPanel = new JPanel();
        levelsPanel = new JPanel();

        menuButton = new JButton("Menu"); // Menu de démarrage
        menuButton.setBackground(new Color(237,27,120)); // RGB rose
        menuButton.setForeground(Color.WHITE);
        
        levelsButton = new JButton("Niveaux");
        levelsButton.setBackground(new Color(237,27,120));
        levelsButton.setForeground(Color.WHITE);

        cardLayoutPanel.add(menuButton);
        cardLayoutPanel.add(levelsButton);
        cardLayoutPanel.setBackground(new Color(24,24,24)); // RGB noir anthracite

        menuPanel.setBackground(new Color(36,159,156)); // RGB vert "teal"
        menuPanel.add(titre, BorderLayout.CENTER);
        
        levelsPanel.setBackground(new Color(237,27,118)); // Panel qui proposera les différents niveaux disponibles

        mainPanel.add(menuPanel, "Menu");
        mainPanel.add(levelsPanel, "Niveaux");

        add(cardLayoutPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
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
