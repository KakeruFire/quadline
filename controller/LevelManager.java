package controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.*;
import view.GridView;

/**
 * Gère la création et le chargement des niveaux.
 * Chaque niveau contient une grille, des lignes à déplacer (ici en rouge) (BlackLine), des garages (ici en vert) (EndLine), et des cases (Square).
 */
public class LevelManager {
    private Map<List<Integer>, Square> squareMap;
    private int currentLevelIndex = 1;
    private GridView grid;
    private Level level;
    private Controller controller;

    /**
     * Constructeur. Initialise le gestionnaire de niveaux à partir d'un index donné.
     * @param levelIndex Niveau initial à charger.
     * @param controller Référence au contrôleur principal.
     */
    LevelManager(int levelIndex, Controller controller) {
        this.controller = controller;
        this.currentLevelIndex = levelIndex;
        loadLevel(levelIndex);
    }

    /**
     * Choisit la configuration du niveau en fonction de l'index.
     * Crée la grille, les cases, les lignes à déplacer et des garages (lignes de fin).
     * @param levelIndex L’index du niveau à charger.
     */
    public void levelChoice(int levelIndex) { // permet de choisir quelle grid sera générée en fonction du choix du niveau
        this.grid = new GridView(7, 10, controller);
        switch (levelIndex) {
            case 1:
                for (int x = 2; x <= 4; x++) {
                    squareMap.put(List.of(x, 4), new Square(false));
                }
                Square squareE1 = squareMap.get(List.of(2, 4));
                EndLine el2 = new EndLine(squareE1.getSideByIndex(1));
                level.addEndLine(el2);

                Square squareB = squareMap.get(List.of(4, 4)); 
                BlackLine blackLine = new BlackLine(squareB.getSideByIndex(3)); 
                level.addBlackLine(blackLine);
                break;

            case 2:
                for (int x = 1; x <= 4; x++) {
                    squareMap.put(List.of(x, 4), new Square(false));
                }
                squareMap.put(List.of(1, 5), new Square(false));
                Square squareE2 = squareMap.get(List.of(1, 5));
                EndLine endLine2 = new EndLine(squareE2.getSideByIndex(1));
                level.addEndLine(endLine2);

                Square squareStart2 = squareMap.get(List.of(4, 4));
                BlackLine blackLine2 = new BlackLine(squareStart2.getSideByIndex(3)); 
                level.addBlackLine(blackLine2);
                break;

            case 3:
                squareMap.put(List.of(2, 1), new Square(false));
                squareMap.put(List.of(2, 2), new Square(false));
                squareMap.put(List.of(2, 3), new Square(true));
                
                squareMap.put(List.of(3, 3), new Square(false));
                squareMap.put(List.of(3, 1), new Square(false));
                squareMap.put(List.of(4, 1), new Square(false));
                squareMap.put(List.of(4, 2), new Square(false));
                squareMap.put(List.of(4, 3), new Square(false));
                squareMap.put(List.of(5, 3), new Square(false));
                squareMap.put(List.of(6, 3), new Square(false));

                Square squareE3 = squareMap.get(List.of(6, 3));
                EndLine el3 = new EndLine(squareE3.getSideByIndex(2));
                level.addEndLine(el3);

                Square squareB3 = squareMap.get(List.of(2, 1));
                BlackLine blackLine3 = new BlackLine(squareB3.getSideByIndex(0));
                level.addBlackLine(blackLine3);
                break;

            case 4:
                squareMap.put(List.of(1, 1), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(1, 2), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(2, 1), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(2, 2), new Square(false));
                squareMap.put(List.of(2, 3), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(3, 3), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(1, 3), new PushSquare(false, Direction.DOWN));

                Square squareE4 = squareMap.get(List.of(3, 3));
                EndLine endLine4 = new EndLine(squareE4.getSideByIndex(1));
                level.addEndLine(endLine4);

                Square squareB4 = squareMap.get(List.of(1, 1));
                BlackLine blackLine4 = new BlackLine(squareB4.getSideByIndex(3));
                level.addBlackLine(blackLine4);
                break;

            case 5:
                for (int x = 2; x <= 5; x++) {
                    for (int y = 2; y <= 6; y++) {
                        squareMap.put(List.of(x, y), new Square(false));
                    }
                }
                squareMap.put(List.of(2, 3), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(3, 3), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(4, 3), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(5, 3), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(2, 2), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(4, 6), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(3, 5), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(2, 6), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(5, 4), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(5, 2), new PushSquare(false, Direction.UP));

                Square squareE5 = squareMap.get(List.of(3, 6));
                EndLine endLine5 = new EndLine(squareE5.getSideByIndex(1)); 
                level.addEndLine(endLine5);

                Square squareB5 = squareMap.get(List.of(4, 2));
                BlackLine blackLine5 = new BlackLine(squareB5.getSideByIndex(3));
                level.addBlackLine(blackLine5);
                break;

            case 6:
                for (int x = 0; x <= 6; x++) {
                    for (int y = 0; y <= 9; y++) {
                        squareMap.put(List.of(x, y), new Square(false));
                    }
                }
                squareMap.put(List.of(0, 2), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(3, 0), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(4, 0), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(2, 0), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(1, 1), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(4, 5), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(3, 9), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(5, 8), new PushSquare(false, Direction.LEFT));

                squareMap.put(List.of(0, 3), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(6, 1), new PushSquare(false, Direction.UP));

                Square squareE6 = squareMap.get(List.of(0, 0));
                EndLine endLine6 = new EndLine(squareE6.getSideByIndex(0)); 
                level.addEndLine(endLine6);

                Square squareB6 = squareMap.get(List.of(6, 9));
                BlackLine blackLine6 = new BlackLine(squareB6.getSideByIndex(2)); 
                level.addBlackLine(blackLine6);
                break;

            case 7:
                for (int x = 1; x <= 5; x++) {
                    for (int y = 1; y <= 5; y++) {
                        squareMap.put(List.of(x, y), new Square(false));
                    }
                }
                squareMap.put(List.of(5, 1), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(4, 2), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(3, 3), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(2, 4), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(1, 5), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(4, 5), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(4, 3), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(2, 1), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(1, 4), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(1, 2), new PushSquare(false, Direction.RIGHT));

                Square squareE7 = squareMap.get(List.of(1, 1));
                EndLine endLine7 = new EndLine(squareE7.getSideByIndex(3)); 
                level.addEndLine(endLine7);

                Square squareB7 = squareMap.get(List.of(5, 5));
                BlackLine blackLine7 = new BlackLine(squareB7.getSideByIndex(1)); 
                level.addBlackLine(blackLine7);
                break;
            case 8:
                for (int x = 1; x <= 6; x++) {
                    for (int y = 1; y <= 6; y++) {
                        squareMap.put(List.of(x, y), new Square(false));
                    }
                }
                squareMap.put(List.of(1, 1), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(1, 2), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(1, 3), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(1, 5), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(2, 1), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(2, 3), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(3, 1), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(3, 2), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(3, 5), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(4, 6), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(4, 5), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(5, 2), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(5, 4), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(5, 6), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(6, 4), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(6, 5), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(6, 6), new PushSquare(false, Direction.UP));

                // EndLines
                Square squareE8_1 = squareMap.get(List.of(2, 2));
                EndLine endLine8_1 = new EndLine(squareE8_1.getSideByIndex(0));
                level.addEndLine(endLine8_1);

                Square squareE8_2 = squareMap.get(List.of(5, 5));
                EndLine endLine8_2 = new EndLine(squareE8_2.getSideByIndex(1));
                level.addEndLine(endLine8_2);

                // BlackLines
                Square squareB8_1 = squareMap.get(List.of(3, 3));
                BlackLine blackLine8_1 = new BlackLine(squareB8_1.getSideByIndex(2)); 
                level.addBlackLine(blackLine8_1);

                Square squareB8_2 = squareMap.get(List.of(4, 4));
                BlackLine blackLine8_2 = new BlackLine(squareB8_2.getSideByIndex(3));
                level.addBlackLine(blackLine8_2);
                break;
            case 9:
                for (int x = 1; x <= 6; x++) {
                    for (int y = 1; y <= 7; y++) {
                        squareMap.put(List.of(x, y), new Square(false));
                    }
                }
                squareMap.put(List.of(1, 1), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(1, 2), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(2, 1), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(2, 2), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(3, 6), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(3, 7), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(4, 1), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(4, 5), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(5, 4), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(5, 6), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(6, 3), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(6, 7), new PushSquare(false, Direction.RIGHT));

                // EndLines
                Square squareE9_1 = squareMap.get(List.of(2, 1));
                EndLine endLine9_1 = new EndLine(squareE9_1.getSideByIndex(0)); 
                level.addEndLine(endLine9_1);

                Square squareE9_2 = squareMap.get(List.of(6, 6));
                EndLine endLine9_2 = new EndLine(squareE9_2.getSideByIndex(1)); 
                level.addEndLine(endLine9_2);

                Square squareE9_3 = squareMap.get(List.of(4, 4));
                EndLine endLine9_3 = new EndLine(squareE9_3.getSideByIndex(2)); 
                level.addEndLine(endLine9_3);

                // BlackLines
                Square squareB9_1 = squareMap.get(List.of(3, 2));
                BlackLine blackLine9_1 = new BlackLine(squareB9_1.getSideByIndex(3)); 
                level.addBlackLine(blackLine9_1);

                Square squareB9_2 = squareMap.get(List.of(5, 3));
                BlackLine blackLine9_2 = new BlackLine(squareB9_2.getSideByIndex(0)); 
                level.addBlackLine(blackLine9_2);

                Square squareB9_3 = squareMap.get(List.of(4, 5));
                BlackLine blackLine9_3 = new BlackLine(squareB9_3.getSideByIndex(1)); 
                level.addBlackLine(blackLine9_3);
                break;
            case 10:
                for (int x = 1; x <= 6; x++) {
                    for (int y = 1; y <= 8; y++) {
                        squareMap.put(List.of(x, y), new Square(false));
                    }
                }
                squareMap.put(List.of(1, 1), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(1, 2), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(1, 7), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(2, 1), new PushSquare(false, Direction.RIGHT));
                squareMap.put(List.of(2, 2), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(2, 3), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(3, 7), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(3, 8), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(5, 7), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(5, 8), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(6, 8), new PushSquare(false, Direction.UP));
                squareMap.put(List.of(6, 2), new PushSquare(false, Direction.LEFT));
                squareMap.put(List.of(6, 3), new PushSquare(false, Direction.DOWN));
                squareMap.put(List.of(6, 6), new PushSquare(false, Direction.RIGHT));

                // EndLines
                Square squareE10_1 = squareMap.get(List.of(2, 2));
                EndLine endLine10_1 = new EndLine(squareE10_1.getSideByIndex(0));
                level.addEndLine(endLine10_1);

                Square squareE10_2 = squareMap.get(List.of(6, 2));
                EndLine endLine10_2 = new EndLine(squareE10_2.getSideByIndex(1)); 
                level.addEndLine(endLine10_2);

                Square squareE10_3 = squareMap.get(List.of(3, 7));
                EndLine endLine10_3 = new EndLine(squareE10_3.getSideByIndex(2)); 
                level.addEndLine(endLine10_3);

                Square squareE10_4 = squareMap.get(List.of(5, 8));
                EndLine endLine10_4 = new EndLine(squareE10_4.getSideByIndex(3)); 
                level.addEndLine(endLine10_4);

                // BlackLines
                Square squareB10_1 = squareMap.get(List.of(1, 3));
                BlackLine blackLine10_1 = new BlackLine(squareB10_1.getSideByIndex(1)); 
                level.addBlackLine(blackLine10_1);

                Square squareB10_2 = squareMap.get(List.of(4, 2));
                BlackLine blackLine10_2 = new BlackLine(squareB10_2.getSideByIndex(2)); 
                level.addBlackLine(blackLine10_2);

                Square squareB10_3 = squareMap.get(List.of(6, 6));
                BlackLine blackLine10_3 = new BlackLine(squareB10_3.getSideByIndex(3)); 
                level.addBlackLine(blackLine10_3);

                Square squareB10_4 = squareMap.get(List.of(3, 8));
                BlackLine blackLine10_4 = new BlackLine(squareB10_4.getSideByIndex(0)); 
                level.addBlackLine(blackLine10_4);
                break;
            default:
                break;
        }

        squareMap.forEach((pos, square) -> {
            level.addSquare(pos.get(0), pos.get(1), square);
            grid.getPanels()[pos.get(0)][pos.get(1)].setVisible(true);
            grid.getForms()[pos.get(0)][pos.get(1)] = square;

            grid.updateCellDisplay(pos.get(0), pos.get(1));
        });
    }

    /**
     * Charge un niveau spécifique.
     * @param levelIndex L'index du niveau à charger.
     */
    public void loadLevel(int levelIndex) {
        this.currentLevelIndex = levelIndex;
        squareMap = new HashMap<>();
        this.level = new Level(7, 10);
        this.controller.setCurrentLevel(level);
        levelChoice(levelIndex);
        grid.updateBorders();
    }

    /**
     * Charge le niveau suivant.
     */
    public void loadNextLevel() {
        currentLevelIndex++;
        loadLevel(currentLevelIndex);
    }

    // * Getter

    /**
     * Getter de grid (view).
     */
    public GridView getGrid() {
        return grid;
    }

    /**
     * Getter du level (pas de l'indice).
     */
    public Level getLevel() {
        return level;
    }
}
