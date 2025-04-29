package view;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;

import model.*;

public class GridView extends JPanel {
    private int rows;
    private int cols;
    private final JButton[][] buttons;
    private final Form[][] forms;
    private static final int CELL_SIZE = 50;
    private final Map<JButton, int[]> buttonPositions = new HashMap<>();
    private BlackLine blackLine;

    public GridView(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.buttons = new JButton[rows][cols];
        this.forms = new Form[rows][cols];

        setLayout(new GridLayout(rows, cols));
        initializeButtons();

        updateBorders(); // Raffraichit la page
    }

    private void initializeButtons() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
                button.setBackground(Color.WHITE);
                button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                button.setVisible(false);

                buttons[i][j] = button;
                buttonPositions.put(button, new int[]{i, j});
                add(button);

                // L'action sera assignée plus tard par le contrôleur
            }
        }
    }

    public void updateBorders() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                buttons[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            }
        }

        if (blackLine == null || blackLine.getCurrentSide() == null || blackLine.getCurrentSide().getParentForm() == null) {
            return;
        }

        Form parentForm = blackLine.getCurrentSide().getParentForm();
        int formX = -1, formY = -1;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (forms[i][j] == parentForm) {
                    formX = i;
                    formY = j;
                    break;
                }
            }
        }

        if (formX == -1 || formY == -1) return;

        int sideIndex = parentForm.getSideIndex(blackLine.getCurrentSide());
        switch (sideIndex) {
            case 0 -> buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 0, 0, 5, Color.RED));
            case 1 -> buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 0, 5, 0, Color.RED));
            case 2 -> buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 5, 0, 0, Color.RED));
            case 3 -> buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(5, 0, 0, 0, Color.RED));
        }
    }

    public Map<JButton, int[]> getButtonPositions() {
        return buttonPositions;
    }

    public JButton[][] getButtons() {
        return buttons;
    }

    public Form[][] getForms() {
        return forms;
    }

    public void setRowsCols(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public BlackLine getBlackLine() {
        return blackLine;
    }

    public void setBlackLine(BlackLine bL) {
        blackLine = bL;
    }
}
