package controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JPanel;
import model.*;
import view.GridView;

public class LevelManager {
    private Map<List<Integer>, Square> squareMap;

    private GridView grid;
    private Level level;
    private Controller controller;

    LevelManager(int levelIndex, Controller controller) {
        this.controller = controller;
        loadLevel(levelIndex);
    }

    void levelChoice(int levelIndex) { // permet de choisir quelle grid sera générée en fonction du choix du niveau
        this.grid = new GridView(7, 10, controller);
        switch (levelIndex) {
            case 1:
                Square squareB = squareMap.get(List.of(1, 1)); // carré où sera placé la blackline
                BlackLine blackLine = new BlackLine(squareB.getSideByIndex(2)); // création de la blackline sur le carré
                System.out.println("Cette partie du code est atteinte");
                level.addBlackLine(blackLine);
                break;

            case 2:

                break;
            case 3:

                break;
            case 4:

                break;
            case 5: 

                break;
            case 6:

                break;
            case 7:

                break;
            default:
                break;
        }
    }

    public void loadLevel(int levelIndex) {
        try {
            // Chargement du niveau depuis le fichier
            String filePath = "ressources/levels/level" + levelIndex + ".txt";
            this.level = LevelLoader.loadFromFile(filePath);
            

            this.controller.setCurrentLevel(level);

            // Création de la grille avec les bonnes dimensions du niveau
            this.grid = new GridView(level.getRows(), level.getCols(), controller);

            JPanel[][] panelsTab = grid.getPanels();
            Form[][] formsTab = grid.getForms();

            // Parcours de tous les carrés du niveau pour les rendre visibles
            for (int row = 0; row < level.getRows(); row++) {
                for (int col = 0; col < level.getCols(); col++) {
                    Square square = level.getSquare(row, col);
                    if (square != null) {
                        panelsTab[row][col].setVisible(true);
                        formsTab[row][col] = square;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Erreur lors du chargement du niveau " + levelIndex);
        }
    }

    public GridView getGrid() {
        return grid;
    }

    public Level getLevel() {
        return level;
    }
}
