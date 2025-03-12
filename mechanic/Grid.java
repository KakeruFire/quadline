package mechanic;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;

public class Grid extends JPanel {
    private final int rows;
    private final int cols;
    private final JButton[][] buttons;
    private final Form[][] forms;
    private static final int CELL_SIZE = 50;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private final Map<JButton, int[]> buttonPositions = new HashMap<>();
    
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
                button.addActionListener((ActionEvent e) -> {
                    int[] position = buttonPositions.get(button);
                    onSquareClick(position[0],position[1]);
                });

                buttons[i][j] = button;
                buttonPositions.put(button, new int[]{i, j});
                add(button);
            }
        }
    }

    private void onSquareClick(int x,int y) {
        //verifie sa position et compare position dans le lvl
        //faire attention dimension lvl grid 
        Form clickform = forms[x][y];
        if (clickform!=null){
            for (int i = 0 ; i< 4;i++){//4 car c des carres
                if(clickform.getSideByIndex(i).getBlackLine() != null){
                    clickform.getSideByIndex(i).getBlackLine().moveToNext();
                }

        }

    }


    

    
}
