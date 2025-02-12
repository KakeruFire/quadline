import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class MenuView extends JFrame {

    private CardLayout cardLayout;
    private JPanel startMenu;
    private JPanel levelChoicePanel;
    private JButton levelsButton;
    private JButton returnLastLvl;
    private JButton settings;
    Font squadFont;
    JLabel titre;

    public MenuView() {

        try{
            squadFont = Font.createFont(Font.TRUETYPE_FONT, new File("ressources/police/game_of_squids"));
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(squadFont);
        }
        catch(IOException | FontFormatException e) {}

        cardLayout = new CardLayout();
        startMenu = new JPanel(cardLayout);
        levelChoicePanel = new JPanel();

        

        setTitle("QuadLine");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;
        setSize((int)(1 * screenWidth), (int)(1 * screenHeight));
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        panel.setBackground(new Color(24,24,24));
        add(panel, BorderLayout.CENTER);

        JLabel titre = new JLabel("QuadLine");
        titre.setFont(squadFont);
        titre.setForeground(Color.WHITE);
        panel.add(titre, BorderLayout.CENTER);

        JButton niveaux = new JButton("Niveaux");
        niveaux.setFont(squadFont);
        niveaux.setBackground(new Color(237,27,120));
        niveaux.setForeground(Color.WHITE);
        niveaux.setFocusPainted(false);
        niveaux.setPreferredSize(new Dimension(160, 40));
        panel.add(niveaux, BorderLayout.CENTER);
    }
}
