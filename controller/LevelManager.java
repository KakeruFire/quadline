package controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.*;
import view.GridView;

public class LevelManager {
    private Map<List<Integer>, Square> squareMap;
    private int currentLevelIndex = 1;
    private GridView grid;
    private Level level;
    private Controller controller;

    LevelManager(int levelIndex, Controller controller) {
        this.controller = controller;
        this.currentLevelIndex = levelIndex;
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
                for (int x = 2; x <= 6; x++) {
                    for (int y = 1; y <= 5; y++) {
                        squareMap.put(List.of(x, y), new Square(false));
                    }
                }

                Square squareE3 = squareMap.get(List.of(3, 2));
                EndLine endLine3 = new EndLine(squareE3.getSideByIndex(0)); // top
                level.addEndLine(endLine3);

                Square squareB3 = squareMap.get(List.of(5, 4));
                BlackLine blackLine3 = new BlackLine(squareB3.getSideByIndex(2)); // bottom
                System.out.println("BlackLine niveau 3 créée");
                level.addBlackLine(blackLine3);

                squareMap.forEach((pos, square) -> {
                    level.addSquare(pos.get(0), pos.get(1), square);
                    grid.getPanels()[pos.get(0)][pos.get(1)].setVisible(true);
                    grid.getForms()[pos.get(0)][pos.get(1)] = square;
                });
                break;

            case 4:
                for (int x = 1; x <= 6; x++) {
                    for (int y = 1; y <= 4; y++) {
                        squareMap.put(List.of(x, y), new Square(false));
                    }
                }

                Square squareE4 = squareMap.get(List.of(1, 2));
                EndLine endLine4 = new EndLine(squareE4.getSideByIndex(3)); // left
                level.addEndLine(endLine4);

                Square squareB4 = squareMap.get(List.of(6, 3));
                BlackLine blackLine4 = new BlackLine(squareB4.getSideByIndex(1)); // right
                System.out.println("BlackLine niveau 4 créée");
                level.addBlackLine(blackLine4);

                squareMap.forEach((pos, square) -> {
                    level.addSquare(pos.get(0), pos.get(1), square);
                    grid.getPanels()[pos.get(0)][pos.get(1)].setVisible(true);
                    grid.getForms()[pos.get(0)][pos.get(1)] = square;
                });
                break;

            case 5:
                for (int x = 2; x <= 5; x++) {
                    for (int y = 2; y <= 6; y++) {
                        squareMap.put(List.of(x, y), new Square(false));
                    }
                }

                Square squareE5 = squareMap.get(List.of(3, 6));
                EndLine endLine5 = new EndLine(squareE5.getSideByIndex(1)); // right
                level.addEndLine(endLine5);

                Square squareB5 = squareMap.get(List.of(4, 2));
                BlackLine blackLine5 = new BlackLine(squareB5.getSideByIndex(3)); // left
                System.out.println("BlackLine niveau 5 créée");
                level.addBlackLine(blackLine5);

                squareMap.forEach((pos, square) -> {
                    level.addSquare(pos.get(0), pos.get(1), square);
                    grid.getPanels()[pos.get(0)][pos.get(1)].setVisible(true);
                    grid.getForms()[pos.get(0)][pos.get(1)] = square;
                });
                break;

            case 6:
                for (int x = 0; x <= 6; x++) {
                    for (int y = 0; y <= 9; y++) {
                        squareMap.put(List.of(x, y), new Square(false));
                    }
                }

                Square squareE6 = squareMap.get(List.of(0, 0));
                EndLine endLine6 = new EndLine(squareE6.getSideByIndex(0)); // top
                level.addEndLine(endLine6);

                Square squareB6 = squareMap.get(List.of(6, 9));
                BlackLine blackLine6 = new BlackLine(squareB6.getSideByIndex(2)); // bottom
                System.out.println("BlackLine niveau 6 créée");
                level.addBlackLine(blackLine6);

                squareMap.forEach((pos, square) -> {
                    level.addSquare(pos.get(0), pos.get(1), square);
                    grid.getPanels()[pos.get(0)][pos.get(1)].setVisible(true);
                    grid.getForms()[pos.get(0)][pos.get(1)] = square;
                });
                break;

            case 7:
                for (int x = 1; x <= 5; x++) {
                    for (int y = 1; y <= 5; y++) {
                        squareMap.put(List.of(x, y), new Square(false));
                    }
                }

                Square squareE7 = squareMap.get(List.of(1, 1));
                EndLine endLine7 = new EndLine(squareE7.getSideByIndex(3)); // left
                level.addEndLine(endLine7);

                Square squareB7 = squareMap.get(List.of(5, 5));
                BlackLine blackLine7 = new BlackLine(squareB7.getSideByIndex(1)); // right
                System.out.println("BlackLine niveau 7 créée");
                level.addBlackLine(blackLine7);

                squareMap.forEach((pos, square) -> {
                    level.addSquare(pos.get(0), pos.get(1), square);
                    grid.getPanels()[pos.get(0)][pos.get(1)].setVisible(true);
                    grid.getForms()[pos.get(0)][pos.get(1)] = square;
                });
                break;

            default:
                break;
        }
    }

    public void loadLevel(int levelIndex) {
        this.currentLevelIndex = levelIndex;
        squareMap = new HashMap<>();
        this.level = new Level(7, 10);
        this.controller.setCurrentLevel(level);
        levelChoice(levelIndex);
        grid.updateBorders();
    }
    public void loadNextLevel() {
        currentLevelIndex++;
        loadLevel(currentLevelIndex);
    }

    public GridView getGrid() {
        return grid;
    }

    public Level getLevel() {
        return level;
    }

}
