package mechanic;
/*
 * Brouillon pour MenuView
*/
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Draft extends JFrame {

    private CardLayout cardLayout;
    private JPanel startMenu;
    private JPanel cardLayoutPanel;
    private JPanel levelChoicePanel;
    private JButton levelsButton;
    private JButton returnLastLvl;
    private JButton settings;
    Font squadFont;
    JLabel titre;

    public Draft() {

        //SquidGame Font à implémenter plus tard
        /*try{ 
            squadFont = Font.createFont(Font.TRUETYPE_FONT, new File("ressources/police/game_of_squids"));
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(squadFont);
        }
        catch(IOException | FontFormatException e) {}*/

        cardLayout = new CardLayout();
        cardLayoutPanel = new JPanel(cardLayout);
        startMenu = new JPanel();
        levelChoicePanel = new JPanel();
        
        startMenu.setBackground(new Color(24,24,24));
        add(startMenu, BorderLayout.CENTER);

        JLabel titre = new JLabel("QuadLine");
        titre.setForeground(Color.WHITE);
        startMenu.add(titre, BorderLayout.CENTER);

        levelsButton = new JButton("Niveaux");
        levelsButton.setBackground(new Color(237,27,120));
        levelsButton.setForeground(Color.WHITE);
        levelsButton.setFocusPainted(false);
        levelsButton.setPreferredSize(new Dimension(160, 40));
        startMenu.add(levelsButton, BorderLayout.CENTER);

        startMenu.add(levelsButton);
        

        setTitle("QuadLine");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;
        setSize((int)(1 * screenWidth), (int)(1 * screenHeight));
        setLocationRelativeTo(null);

    }
}
