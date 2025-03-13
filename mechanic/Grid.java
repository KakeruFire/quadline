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
    private final Map<JButton, int[]> buttonPositions = new HashMap<>();
    private Level level = new Level();
    private BlackLine blackLine;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.buttons = new JButton[rows][cols];
        this.forms = new Form[rows][cols];

        setLayout(new GridLayout(rows, cols));
        initializeButtons();
    }

    private void initializeButtons() {
        
        // Création des boutons
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
                button.setBackground(Color.WHITE);
                button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                button.setVisible(false);
                button.addActionListener((ActionEvent e) -> {
                    int[] position = buttonPositions.get(button);
                    onSquareClick(position[0], position[1]);
                });

                buttons[i][j] = button;
                buttonPositions.put(button, new int[]{i, j});
                add(button);
            }
        }

        // Ajout des carrés avec position en jeu
        Map<List<Integer>, Square> squareMap = new HashMap<>();
        for (int x = 1; x <= 4; x++) {
            for (int y = 1; y <= 4; y++) {
                squareMap.put(List.of(x, y), new Square(false));  
            }
        }

        Square squareB = squareMap.get(List.of(2, 2));
        blackLine = new BlackLine(squareB.getSideByIndex(2)); // Commence côté gauche

        level.addBlackLine(blackLine);
        squareMap.forEach((pos, square) -> {
            level.addSquare(pos.get(0), pos.get(1), square);
            buttons[pos.get(0)][pos.get(1)].setVisible(true);
            forms[pos.get(0)][pos.get(1)] = square;
        });

        updateBorders(); // Appliquer la première bordure après l'initialisation complète
    }

    private void onSquareClick(int x, int y) {
        if (blackLine == null || blackLine.getCurrentSide() == null || forms[x][y] == null) {
            return;
        }

        Side currentSide = blackLine.getCurrentSide();
        Form currentForm = currentSide.getParentForm();

        if (forms[x][y] == currentForm) {// partie tourne autour du carre
            blackLine.moveToNext();
            updateBorders();
            return;
        }


    // Ajouter un indicateur pour savoir si la BlackLine a été déplacée
    boolean moved = false;

    // Vérification pour chaque direction (supérieur, inférieur, gauche, droite)
    if (x > 0 && forms[x - 1][y] != null && forms[x - 1][y].getSideByIndex(1) != null) {
        Side side = forms[x - 1][y].getSideByIndex(1);
        if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
            blackLine.moveTo(currentSide.getNext().getConnectedSide());
            moved = true;  // Marquer que le mouvement a eu lieu
        }
    }
    
    // Si la BlackLine a été déplacée, sortir de la méthode pour éviter les autres vérifications
    if (moved) {
        updateBorders();
        return;
    }

    // Vérification côté inférieur
    if (x < rows - 1 && forms[x + 1][y] != null && forms[x + 1][y].getSideByIndex(3) != null) {
        Side side = forms[x + 1][y].getSideByIndex(3);
        if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
            blackLine.moveTo(currentSide.getNext().getConnectedSide());
            moved = true;  // Marquer que le mouvement a eu lieu
        }
    }

    // Si la BlackLine a été déplacée, sortir de la méthode pour éviter les autres vérifications
    if (moved) {
        updateBorders();
        return;
    }

    // Vérification côté gauche
    if (y > 0 && forms[x][y - 1] != null && forms[x][y - 1].getSideByIndex(0) != null) {
        Side side = forms[x][y - 1].getSideByIndex(0);
        if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
            blackLine.moveTo(currentSide.getNext().getConnectedSide());
            moved = true;  // Marquer que le mouvement a eu lieu
        }
    }

    // Si la BlackLine a été déplacée, sortir de la méthode pour éviter les autres vérifications
    if (moved) {
        updateBorders();
        return;
    }

    // Vérification côté droit
    if (y < cols - 1 && forms[x][y + 1] != null && forms[x][y + 1].getSideByIndex(1) != null) {
        Side side = forms[x][y + 1].getSideByIndex(2);
        if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
            blackLine.moveTo(currentSide.getNext().getConnectedSide());
            moved = true;  // Marquer que le mouvement a eu lieu
        }
    }
    
        updateBorders();
    }

    private void updateBorders() {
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

        int sideIndex = parentForm.getSideIndex(blackLine.getCurrentSide());
        switch (sideIndex) {
            case 0 -> buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 0, 0, 5, Color.RED));
            case 1 -> buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 0, 5, 0, Color.RED));
            case 2 -> buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 5, 0, 0, Color.RED));
            case 3 -> buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(5, 0, 0, 0, Color.RED));
        }
    }
}
