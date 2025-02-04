import javax.swing.*;
import java.awt.*;

public class JeuView extends JFrame {
    public JeuView() {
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
        panel.setBackground(new Color(230, 230, 250));
        add(panel, BorderLayout.CENTER);
    }
}