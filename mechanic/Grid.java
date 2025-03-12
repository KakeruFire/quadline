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
        squareMap.put(List.of(2, 1), new Square(false));
        squareMap.put(List.of(2, 2), new Square(false));
        squareMap.put(List.of(2, 3), new Square(false));
        squareMap.put(List.of(3, 2), new Square(false));

        Square squareB = squareMap.get(List.of(2, 2));
        blackLine = new BlackLine(squareB.getSideByIndex(2)); // Commence côté gauche

        level.addBlackLine(blackLine);
        squareMap.forEach((pos, square) -> {
            level.addSquare(pos.get(0), pos.get(1), square);
            buttons[pos.get(0)][pos.get(1)].setVisible(true);
            forms[pos.get(0)][pos.get(1)] = square;
        });

        System.out.println("Affichage de la grille des Forms:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (forms[i][j] != null) {
                    System.out.println("Form trouvée à (" + i + ", " + j + ")");
                }
            }
        }
        updateBorders(); // Appliquer la première bordure après l'initialisation complète
    }

    private void onSquareClick(int x, int y) {
        if (blackLine == null || blackLine.getCurrentSide() == null) {
            return;
        }
    
        Form currentForm = blackLine.getCurrentSide().getParentForm();
    
        // Vérifier si la case cliquée contient la forme où est la BlackLine
        if (forms[x][y] == currentForm) {
            System.out.println("Clic sur la case contenant la BlackLine, elle tourne !");
            blackLine.moveToNext();
            updateBorders(); // Met à jour l'affichage après mouvement
        } 
    }

    private void updateBorders() {
        System.out.println("Mise à jour des bordures...");
    
        // Réinitialiser toutes les bordures
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                buttons[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            }
        }
    
        // Vérification de l'état de blackLine
        if (blackLine == null) {
            System.out.println("Erreur: blackLine est null.");
            return;
        }
    
        Side currentSide = blackLine.getCurrentSide();
        if (currentSide == null) {
            System.out.println("Erreur: currentSide de blackLine est null.");
            return;
        }
    
        Form parentForm = currentSide.getParentForm();
        if (parentForm == null) {
            System.out.println("Erreur: parentForm de currentSide est null.");
            return;
        }
    
        // Trouver la position de la forme dans la grille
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
            System.out.println("Erreur: Impossible de trouver la position de la forme dans la grille.");
            return;
        }
    
        System.out.println("BlackLine est sur la case (" + formX + ", " + formY + ")");
    
        // Appliquer la bordure rouge en fonction du côté actif
        int sideIndex = parentForm.getSideIndex(currentSide);
        System.out.println("Side actif: " + sideIndex);
    
        switch (sideIndex) {
            case 0 -> {
                System.out.println("Ajout bordure rouge à DROITE");
                buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 0, 0, 5, Color.RED)); // Droite
            }
            case 1 -> {
                System.out.println("Ajout bordure rouge en BAS");
                buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 0, 5, 0, Color.RED)); // Bas
            }
            case 2 -> {
                System.out.println("Ajout bordure rouge à GAUCHE");
                buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 5, 0, 0, Color.RED)); // Gauche
            }
            case 3 -> {
                System.out.println("Ajout bordure rouge en HAUT");
                buttons[formX][formY].setBorder(BorderFactory.createMatteBorder(5, 0, 0, 0, Color.RED)); // Haut
            }
            default -> System.out.println("Erreur: Side index invalide.");
        }
    }
    
}
