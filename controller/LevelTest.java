package controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.*;

public class LevelTest {
    private Map<List<Integer>, Level> levelMap = new HashMap<>();
    private Map<List<Integer>, Square> squareMap = new HashMap<>();
    private List<BlackLine> blackLineList = new ArrayList<>();
    
        // Ajout de la blackline 
        Square squareB = squareMap.get(List.of(2, 2)); // ça c'est le carré que tu souhaites selectionner
        blackLine = new BlackLine(squareB.getSideByIndex(2)); // Ice tu récuperes le coté (pour une raison 2 c'est le coté gauche)

        level.addBlackLine(blackLine);
   
        // Là sa rends visible les bouton au position de la liste avant 
        squareMap.forEach((pos, square) -> {
            level.addSquare(pos.get(0), pos.get(1), square);
            buttons[pos.get(0)][pos.get(1)].setVisible(true);
            forms[pos.get(0)][pos.get(1)] = square;
        });

}
