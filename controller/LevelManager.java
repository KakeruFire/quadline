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
    
    LevelManager(Controller controller){
        this.controller = controller;
        JButton[][] buttonsTab = grid.getButtons();
        Form[][] formsTab = grid.getForms();

        // Là ça rend visible les boutons aux positions de la liste avant 
        squareMap.forEach((pos, square) -> {
            level.addSquare(pos.get(0), pos.get(1), square);
            buttonsTab[pos.get(0)][pos.get(1)].setVisible(true);
            formsTab[pos.get(0)][pos.get(1)] = square;
        });
    }

    public Level levelChoice(int levelIndex){ //permet de choisir quelle grid sera générée en fonction du choix du niveau
        this.level = new Level();
        switch (levelIndex) {
            case 1:
                grid = new GridView(7, 10, controller);    
                Square squareB = squareMap.get(List.of(1, 1)); // ça c'est le carré que tu souhaites selectionner
                BlackLine blackLine = new BlackLine(squareB.getSideByIndex(2)); // Ici tu récupères le coté (pour une raison 2 c'est le coté gauche)
                level.addBlackLine(blackLine);    
                break;
            default:
                break;
        }
        return this.level;
    }

    public void initGrid(){

    }

    public GridView getGrid() {
        return grid;
    }

    public Level getLevel() {
        return level;
    }

}
