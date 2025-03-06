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
            selectedRow = -1;
            selectedCol = -1;
        }
        
    }

    

    
}
