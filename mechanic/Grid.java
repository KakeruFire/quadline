package mechanic;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;
import java.util.List;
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
    private Level level=new Level();
    
    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.buttons = new JButton[rows][cols];
        this.forms = new Form[rows][cols];

        setLayout(new GridLayout(rows, cols));
        initializeButtons();
    }

    private void initializeButtons() {
        //ajout des boutons
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
                button.setBackground(Color.WHITE);
                button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                button.setVisible(false); //on les rends invisible pour l'instant
                button.addActionListener((ActionEvent e) -> {
                        int[] position = buttonPositions.get(button);
                        onSquareClick(position[0], position[1]);
                    });
    
                    buttons[i][j] = button;
                    buttonPositions.put(button, new int[]{i, j});
                    add(button);
                }
            }
            //ajout des square avec position en jeu
            Map<List<Integer>, Square> squareMap = new HashMap<>();
            squareMap.put(List.of(2, 1), new Square(false));
            squareMap.put(List.of(2, 2), new Square(false));
            squareMap.put(List.of(2, 3), new Square(false));
            squareMap.put(List.of(3, 2), new Square(false));

            
            Square squareB = squareMap.get(List.of(2, 2));
            BlackLine blackLine = new BlackLine(squareB.getSideByIndex(2)); // Ex: côté inférieur
            level.addBlackLine(blackLine);
            squareMap.forEach((pos, square) -> {
                level.addSquare(pos.get(0), pos.get(1), square);
                buttons[pos.get(0)][pos.get(1)].setVisible(true);
            });
        }



    private void onSquareClick(int x,int y) {
        //verifie sa position et compare position dans le lvl
        //faire attention dimension lvl grid 



        //on verifie chaque side si != null applique moveNext
        Form clickform = forms[x][y];
        if (clickform!=null){
            for (int i = 0 ; i< 4;i++){//4 car c des carres
                if(clickform.getSideByIndex(i).getBlackLine() != null){
                    clickform.getSideByIndex(i).getBlackLine().moveToNext();
                }

        }


    }


    

    
}
}
