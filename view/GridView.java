package view;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import javax.swing.*;


import controller.*;
import model.*;

public class GridView extends JPanel {
    private int rows;
    private int cols;
    private final JButton[][] buttons;
    private final Form[][] forms;
    private static final int CELL_SIZE = 50;
    private final Map<JButton, int[]> buttonPositions = new HashMap<>();
    private Controller controller;
    private List<BlackLine> blackLines;

    public GridView(int rows, int cols, Controller controller) {
        this.rows = rows;
        this.cols = cols;
        this.buttons = new JButton[rows][cols];
        this.forms = new Form[rows][cols];
        this.controller = controller;
        this.blackLines = controller.getBlackLines();

        setLayout(new GridLayout(rows, cols));
        initializeButtons();
    }

    private void initializeButtons() {
        
        // Créé le tableau de Squares inital (càd y compris les Squares non-actionnables/visibles)
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
                button.setBackground(Color.WHITE);
                button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                button.setVisible(false);

                button.addActionListener(e -> {
                    controller.initButtons(buttonPositions, button);            
                });

                buttons[i][j] = button;
                buttonPositions.put(button, new int[]{i, j});
                add(button);
            }
        }

        updateBorders(); //Raffraichie la page
    }

    public void updateBorders() {

        // Ca c'est pour supprimer les anciennes bordures rouges
        
        
        for (BlackLine blackLine : blackLines){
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

            if (formX == -1 || formY == -1) {
                return;
            }


            // Affichage de la ligne rouge en fonction d'ou est la blackline 
            int sideIndex = parentForm.getSideIndex(blackLine.getCurrentSide());
            switch (sideIndex) {
                case 0 -> buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 0, 0, 5, Color.RED));
                case 1 -> buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 0, 5, 0, Color.RED));
                case 2 -> buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 5, 0, 0, Color.RED));
                case 3 -> buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(5, 0, 0, 0, Color.RED));
            }
        }
        
        
    }

    public Map<JButton, int[]> getButtonPositions(){
        return buttonPositions;
    }

    public JButton[][] getButtons(){
        return buttons;
    }

    public Form[][] getForms(){
        return forms;
    }

    public void setRowsCols(int rows, int cols){
        this.rows = rows;
        this.cols = cols;
    }

    public int getRows(){
        return rows;
    }

    public int getCols(){
        return cols;
    }
}
