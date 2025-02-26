package mechanic;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class QuadLine {
    private MenuView menu;

    public QuadLine(MenuView menu){
        this.menu = menu;
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                createAndShowGUI();
            }
        });
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Test Grid Connection");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        
        Grid grid = new Grid(5, 5); // Grille 5x5
        frame.add(grid);
        
        frame.setVisible(true);
    }
}