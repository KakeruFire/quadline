package controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;

import model.*;
import view.GridView;

public class LevelTest {
    private Map<List<Integer>, Level> levelMap = new HashMap<>();
    private Map<List<Integer>, Square> squareMap = new HashMap<>();
    private GridView grid = new GridView(7,10);
    private Level level = new Level();
    
    LevelTest(int levelIndex){
        levelChoice(levelIndex);

        for (int x = 1; x <= 4; x++) {
            for (int y = 1; y <= 4; y++) {
                squareMap.put(List.of(x, y), new Square(false));
            }
        }
        
        JButton[][] buttonsTab = grid.getButtons();
        Form[][] formsTab = grid.getForms();

        // Là sa rends visible les bouton au position de la liste avant 
        squareMap.forEach((pos, square) -> {
            level.addSquare(pos.get(0), pos.get(1), square);
            buttonsTab[pos.get(0)][pos.get(1)].setVisible(true);
            formsTab[pos.get(0)][pos.get(1)] = square;
        });
    }

    void levelChoice(int levelIndex){ //permet de choisir quelle grid sera générée en fonction du choix du niveau
        switch (levelIndex) {
            case 1:
                grid = new GridView(7, 10);    
                Square squareB = squareMap.get(List.of(2, 2)); // ça c'est le carré que tu souhaites selectionner
                BlackLine blackLine = new BlackLine(squareB.getSideByIndex(2)); // Ice tu récuperes le coté (pour une raison 2 c'est le coté gauche)
                level.addBlackLine(blackLine);    
                break;
            default:
                break;
        }
    }

}
