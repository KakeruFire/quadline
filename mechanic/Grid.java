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
    private final Level level = new Level();
    private BlackLine blackLine;
    private EndLine endLine;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.buttons = new JButton[rows][cols];
        this.forms = new Form[rows][cols];

        setLayout(new GridLayout(rows, cols));
        initializeButtons();
    }

    private void initializeButtons() {

        // Créé la taille maximal du monde ou on peut placer des cases squares
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
                button.setBackground(Color.WHITE);
                button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                button.setVisible(false);
                button.addActionListener((ActionEvent e) -> { // C'est la fonction qui permet de paramétrer ce que tu
                                                              // veux qu'il se passe lorsque tu clic sur un carré
                                                              // (visible plus tard)
                    int[] position = buttonPositions.get(button);
                    onSquareClick(position[0], position[1]);
                });

                buttons[i][j] = button;
                buttonPositions.put(button, new int[] { i, j });
                add(button);
            }
        }

        // Ici tu places les carrés à la position que tu desires et tu les mets dans la
        // liste
        Map<List<Integer>, Square> squareMap = new HashMap<>();
        for (int x = 1; x <= 4; x++) {
            for (int y = 1; y <= 4; y++) {
                squareMap.put(List.of(x, y), new Square(false));
            }
        }

        // Ajout de la blackline
        Square squareB = squareMap.get(List.of(2, 2)); // ça c'est le carré que tu souhaites selectionner
        blackLine = new BlackLine(squareB.getSideByIndex(2)); // Ici tu récupères le côté (pour une raison 2 c'est le
                                                              // coté gauche)

        // Ajout de l'endline (Merci Willy)
        Square squareE = squareMap.get(List.of(2, 3));
        endLine = new EndLine(squareE.getSideByIndex(1));

        level.addBlackLine(blackLine);
        level.addEndLine(endLine);

        // Là ça rend visible les boutons à la position de la liste avant
        squareMap.forEach((pos, square) -> {
            level.addSquare(pos.get(0), pos.get(1), square);
            buttons[pos.get(0)][pos.get(1)].setVisible(true);
            forms[pos.get(0)][pos.get(1)] = square;
        });

        updateBorders(); // Raffraichi la page
    }

    private void onSquareClick(int x, int y) {
        if (blackLine == null || blackLine.getCurrentSide() == null || forms[x][y] == null) {
            return;
        }

        Side currentSide = blackLine.getCurrentSide();
        Form currentForm = currentSide.getParentForm();

        if (forms[x][y] == currentForm) { // Partie qui gère quand la blackline est sur le carré que t'as cliqué autour
                                          // du carré
            blackLine.moveToNext();
            updateBorders();
            return;
        }

        // Ajouter un indicateur pour savoir si la BlackLine a été déplacée pour éviter
        // la superposition d'action

        ////////////////////////////////////////////////// TODO: Code à Simplifier plus tard avec des fonctions lisibles si vous avez du temps /////////////////////////////////////////////////////////
        boolean moved = false;

        // Vérification côté superieur du carré
        if (x > 0 && forms[x - 1][y] != null && forms[x - 1][y].getSideByIndex(1) != null) {
            Side side = forms[x - 1][y].getSideByIndex(1);
            if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                moved = true;
            }
        }

        if (moved) {
            updateBorders();
            return;
        }

        // Vérification côté inférieur
        if (x < rows - 1 && forms[x + 1][y] != null && forms[x + 1][y].getSideByIndex(3) != null) {
            Side side = forms[x + 1][y].getSideByIndex(3);
            if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                moved = true;
            }
        }

        if (moved) {
            updateBorders();
            return;
        }

        // Vérification côté gauche
        if (y > 0 && forms[x][y - 1] != null && forms[x][y - 1].getSideByIndex(0) != null) {
            Side side = forms[x][y - 1].getSideByIndex(0);
            if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                moved = true;
            }
        }

        if (moved) {
            updateBorders();
            return;
        }

        // Vérification côté droit
        if (y < cols - 1 && forms[x][y + 1] != null && forms[x][y + 1].getSideByIndex(1) != null) {
            Side side = forms[x][y + 1].getSideByIndex(2);
            if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                moved = true;
            }
        }

        updateBorders();

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    }

    private void updateBorders() {

        // Ca c'est pour supprimer les anciennes bordures rouges 
        // ! Ya ptet un soucis ici alors
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                buttons[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            }
        }
        // ! Je crois que j'ai un problème avec cette bouble for, si tu passes par ici Willy...

        if (blackLine == null || blackLine.getCurrentSide() == null) {
            return;
        }

        if (endLine == null || endLine.getSide() == null) {
            return;
        }

        Form parentForm = blackLine.getCurrentSide().getParentForm();
        int formX = -1, formY = -1;

        Form parentFormEnd = endLine.getSide().getParentForm();
        int endX = -1, endY = -1;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (forms[i][j] == parentForm) {
                    formX = i;
                    formY = j;
                    break;
                }
                if (forms[i][j] == parentFormEnd) {
                    endX = i;
                    endY = j;
                    break;
                }
            }
        }

        if (endX == -1 || endY == -1 || formX == -1 || formY == -1) {
            return;
        }

        // Affichage de la ligne rouge en fonction d'où est la blackline
        int sideIndex = parentForm.getSideIndex(blackLine.getCurrentSide());
        switch (sideIndex) {
            case 0:
                buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 0, 0, 5, Color.RED));
                break;
            case 1: 
                buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 0, 5, 0, Color.RED));
                break;
            case 2:
                buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 5, 0, 0, Color.RED));
                break;
            case 3:
                buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(5, 0, 0, 0, Color.RED));
                break;
        }

        int sideEndIndex = parentFormEnd.getSideIndex(endLine.getSide());
        // Affichage de la ligne verte en fonction d'où est la endLine (Merci Willy) :)
        switch (sideEndIndex) {
            case 0:
                buttons[endX][endY].setBorder(BorderFactory.createMatteBorder(0, 0, 0, 5, Color.GREEN));
                break;
            case 1:
                buttons[endX][endY].setBorder(BorderFactory.createMatteBorder(0, 0, 5, 0, Color.GREEN));
                break;
            case 2: 
                buttons[endX][endY].setBorder(BorderFactory.createMatteBorder(0, 5, 0, 0, Color.GREEN));
                break;
            case 3:
                buttons[endX][endY].setBorder(BorderFactory.createMatteBorder(5, 0, 0, 0, Color.GREEN));
                break;
        }
    }
}
