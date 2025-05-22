package controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
                for (int x = 1; x <= 5; x++) {
                    for (int y = 2; y <= 7; y++) {
                        squareMap.put(List.of(x, y), new Square(false));
                    }
                }
                Square squareE1 = squareMap.get(List.of(2, 3));
                EndLine el2 = new EndLine(squareE1.getSideByIndex(0));
                level.addEndLine(el2);

                Square squareB = squareMap.get(List.of(2, 3)); // carré où sera placé la blackline
                BlackLine blackLine = new BlackLine(squareB.getSideByIndex(2)); // création de la blackline sur le carré
                System.out.println("Cette partie du code est atteinte");
                level.addBlackLine(blackLine);
                squareMap.forEach((pos, square) -> {
                    level.addSquare(pos.get(0), pos.get(1), square);
                    grid.getPanels()[pos.get(0)][pos.get(1)].setVisible(true);
                    grid.getForms()[pos.get(0)][pos.get(1)] = square;
                });
                break;

            case 2:
                for (int x = 1; x <= 4; x++) {
                    for (int y = 3; y <= 6; y++) {
                        squareMap.put(List.of(x, y), new Square(false));
                    }
                }

                Square squareE2 = squareMap.get(List.of(1, 5));
                EndLine endLine2 = new EndLine(squareE2.getSideByIndex(1)); // par exemple côté haut
                level.addEndLine(endLine2);

                Square squareStart2 = squareMap.get(List.of(4, 4));
                BlackLine blackLine2 = new BlackLine(squareStart2.getSideByIndex(3)); // par exemple côté bas
                System.out.println("BlackLine niveau 2 créée");
                level.addBlackLine(blackLine2);

                squareMap.forEach((pos, square) -> {
                    level.addSquare(pos.get(0), pos.get(1), square);
                    grid.getPanels()[pos.get(0)][pos.get(1)].setVisible(true);
                    grid.getForms()[pos.get(0)][pos.get(1)] = square;
                });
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
        squareMap = new HashMap<>();
        this.level = new Level(7, 10);
        this.controller.setCurrentLevel(level);
        levelChoice(levelIndex);
        grid.updateBorders();

    }

    public GridView getGrid() {
        return grid;
    }

    public Level getLevel() {
        return level;
    }
}
