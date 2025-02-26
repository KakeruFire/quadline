package mechanic;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import javax.swing.*;

public class MenuView extends JFrame {
    private CardLayout cardLayout;
    private JPanel testPanel;
    private JPanel startMenu;
    private JPanel gridPanel; // Panneau pour la grille
    private JButton levelsButton;
    private Font squadFont;

    public MenuView() {
        try {
            squadFont = Font.createFont(Font.TRUETYPE_FONT, new File("ressources/police/game_of_squids"));
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(squadFont);
        } catch (IOException | FontFormatException e) {
            squadFont = new Font("Arial", Font.BOLD, 24); // Police par défaut
        }

        cardLayout = new CardLayout();
        testPanel = new JPanel(cardLayout);

        // Création du menu
        startMenu = new JPanel();
        startMenu.setBackground(new Color(24, 24, 24));
        startMenu.setLayout(new GridBagLayout());

        JLabel titre = new JLabel("QuadLine");
        titre.setFont(squadFont.deriveFont(36f));
        titre.setForeground(Color.WHITE);

        levelsButton = new JButton("Niveaux");
        levelsButton.setFont(squadFont.deriveFont(24f));
        levelsButton.setBackground(new Color(237, 27, 120));
        levelsButton.setForeground(Color.WHITE);
        levelsButton.setFocusPainted(false);
        levelsButton.setPreferredSize(new Dimension(160, 40));

        levelsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(testPanel, "grid"); // Affiche la grille
            }
        });

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 10, 10);
        startMenu.add(titre, gbc);

        gbc.gridy = 1;
        startMenu.add(levelsButton, gbc);

        // Ajoute le menu au CardLayout
        testPanel.add(startMenu, "menu");

        // Ajoute la grille au CardLayout
        gridPanel = new Grid(10, 10); // Grille 10x10
        testPanel.add(gridPanel, "grid");

        add(testPanel);
        setTitle("QuadLine");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MenuView menu = new MenuView();
            menu.setVisible(true);
        });
    }
}
