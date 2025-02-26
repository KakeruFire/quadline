package mechanic;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class Grid extends JPanel {
    private int rows;
    private int cols;
    private JButton[][] buttons;
    private Form[][] forms;
    private static final int CELL_SIZE = 50;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private Map<JButton, int[]> buttonPositions = new HashMap<>();

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.buttons = new JButton[rows][cols];
        this.forms = new Form[rows][cols];

        setLayout(new GridLayout(rows, cols));
        initializeButtons();
    }

    private void initializeButtons() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
                button.setBackground(Color.WHITE);
                button.setBorder(BorderFactory.createLineBorder(Color.BLACK));

                int finalI = i;
                int finalJ = j;
                button.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        onSquareClick(finalI, finalJ);
                    }
                });

                buttons[i][j] = button;
                buttonPositions.put(button, new int[]{i, j});
                add(button);
            }
        }
    }

    private void onSquareClick(int row, int col) {
        if (selectedRow == -1 || selectedCol == -1) {
            selectedRow = row;
            selectedCol = col;
        } else {
            connectForms(selectedRow, selectedCol, row, col);
            selectedRow = -1;
            selectedCol = -1;
        }
        updateBorders();
    }

    private void connectForms(int row1, int col1, int row2, int col2) {
        if (forms[row1][col1] == null) {
            forms[row1][col1] = new Square(); // Exemple de Form
        }
        if (forms[row2][col2] == null) {
            forms[row2][col2] = new Square();
        }

        // Trouver quel côté est adjacent et le connecter
        if (row1 == row2 && Math.abs(col1 - col2) == 1) { 
            int side1 = (col1 < col2) ? 2 : 0; // Droite / Gauche
            int side2 = (col1 < col2) ? 0 : 2;
            forms[row1][col1].connectSide(side1, forms[row2][col2], side2);
        } else if (col1 == col2 && Math.abs(row1 - row2) == 1) { 
            int side1 = (row1 < row2) ? 3 : 1; // Bas / Haut
            int side2 = (row1 < row2) ? 1 : 3;
            forms[row1][col1].connectSide(side1, forms[row2][col2], side2);
        }
    }

    private void updateBorders() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (forms[i][j] != null) {
                    JButton button = buttons[i][j];
                    button.setBorder(BorderFactory.createLineBorder(Color.BLACK));

                    for (Side side : forms[i][j].getSideList()) {
                        if (side.isConnected()) {
                            int connectedIndex = side.getConnectedSideIndex();
                            Color color = Color.RED; // Indiquer connexion

                            switch (connectedIndex) {
                                case 0: button.setBorder(BorderFactory.createMatteBorder(0, 3, 0, 0, color)); break; // Gauche
                                case 1: button.setBorder(BorderFactory.createMatteBorder(3, 0, 0, 0, color)); break; // Haut
                                case 2: button.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 3, color)); break; // Droite
                                case 3: button.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, color)); break; // Bas
                            }
                        }
                    }
                }
            }
        }
    }
}
