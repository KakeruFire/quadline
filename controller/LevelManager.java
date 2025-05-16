package controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;

import model.*;
import view.GridView;

public class LevelManager {
    private Map<List<Integer>, Square> squareMap = new HashMap<>();

    private GridView grid;
    private Level level;
    private Controller controller;

    LevelManager(int levelIndex, Controller controller) {
        this.controller = controller;
        level = new Level();

        for (int x = 1; x <= 4; x++) {
            for (int y = 1; y <= 4; y++) {
                squareMap.put(List.of(x, y), new Square(false));
            }
        }

        levelChoice(levelIndex);

        JButton[][] buttonsTab = grid.getButtons();
        Form[][] formsTab = grid.getForms();

        // Là ça rend visible les boutons aux positions de la liste avant
        squareMap.forEach((pos, square) -> {
            level.addSquare(pos.get(0), pos.get(1), square);
            buttonsTab[pos.get(0)][pos.get(1)].setVisible(true);
            formsTab[pos.get(0)][pos.get(1)] = square;
        });
    }

    void levelChoice(int levelIndex) { // permet de choisir quelle grid sera générée en fonction du choix du niveau
        switch (levelIndex) {
            case 1:
                this.grid = new GridView(7, 10, controller);
                Square squareB = squareMap.get(List.of(1, 1)); // carré où sera placé la blackline
                BlackLine blackLine = new BlackLine(squareB.getSideByIndex(2)); // création de la blackline sur le carré
                System.out.println("Cette partie du code est atteinte");
                level.addBlackLine(blackLine);
                break;
            default:
                break;
        }
    }

    public GridView getGrid() {
        return grid;
    }

    public Level getLevel() {
        return level;
    }

}
