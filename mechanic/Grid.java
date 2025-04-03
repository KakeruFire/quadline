package mechanic;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*; 

public class Grid extends JPanel {
    private final int rows;
    private final int cols;
    private final JPanel[][] panels;
    private final Form[][] forms;
    private static final int CELL_SIZE = 50;
    private final Map<JPanel, int[]> panelPositions = new HashMap<>();
    private final Level level = new Level();
    private BlackLine blackLine;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.panels = new JPanel[rows][cols];
        this.forms = new Form[rows][cols];
        
        setDoubleBuffered(true);
        setLayout(new GridLayout(rows, cols));
        initializeButtons();
    }

    private void initializeButtons() {
        
        // Créé la taille maximal du monde ou on peut placer des cases squares 
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                JPanel panel = new JPanel();
                panel.setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
                panel.setBackground(Color.WHITE);
                panel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                panel.setVisible(false);
                
                panel.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        int[] position = panelPositions.get(panel);
                        onSquareClick(position[0], position[1]);
                    }
                });
                
                panels[i][j] = panel;
                panelPositions.put(panel, new int[]{i, j});
                add(panel);
            }
        }

        // Ici tu place les carrées au position que tu desires et tu les mets dans la liste 
        Map<List<Integer>, Square> squareMap = new HashMap<>();
        squareMap.put(List.of(1, 1), new Square(false));
        squareMap.put(List.of(1, 2), new Square(false));
        squareMap.put(List.of(1, 3), new Square(false));
        squareMap.put(List.of(1, 4), new Square(false));

        squareMap.put(List.of(2, 1), new Square(false));
        squareMap.put(List.of(2, 2), new Square(true));
        squareMap.put(List.of(2, 3), new Square(false));
        squareMap.put(List.of(2, 4), new Square(false));

        squareMap.put(List.of(3, 1), new Square(false));
        squareMap.put(List.of(3, 2), new Square(true));
        squareMap.put(List.of(3, 3), new Square(false));
        squareMap.put(List.of(3, 4), new Square(false));

        squareMap.put(List.of(4, 1), new Square(false));
        squareMap.put(List.of(4, 2), new Square(false));
        squareMap.put(List.of(4, 3), new Square(false));
        squareMap.put(List.of(4, 4), new Square(false));


        // Ajout de la blackline 
        Square squareB = squareMap.get(List.of(2, 2)); // ça c'est le carré que tu souhaites selectionner
        blackLine = new BlackLine(squareB.getSideByIndex(2)); // Ice tu récuperes le coté (pour une raison 2 c'est le coté gauche)

        level.addBlackLine(blackLine);

        // Là sa rends visible les bouton au position de la liste avant 
        squareMap.forEach((pos, square) -> {
            level.addSquare(pos.get(0), pos.get(1), square);
            panels[pos.get(0)][pos.get(1)].setVisible(true);
            forms[pos.get(0)][pos.get(1)] = square;
        });

        updateBorders(); //Raffraichie la page
    }

    private void onSquareClick(int x, int y) {
        if (blackLine == null || blackLine.getCurrentSide() == null || forms[x][y] == null) {
            return;
        }

        Side currentSide = blackLine.getCurrentSide();
        Form currentForm = currentSide.getParentForm();

        if (forms[x][y] == currentForm) {   // Partie qui gere quand la blackline est sur le carré que as cliquer autour du carre
            blackLine.moveToNext();
            updateBorders();
            return;
        }


    // Ajouter un indicateur pour savoir si la BlackLine a été déplacée pour éviter la superposition d'action 

    ////////////////////////////////////////////////// TODO: Code à Simplifier plus tard avec des fonction lisible si vous avec du temps /////////////////////////////////////////////////////////
    boolean moved = false;

    // Vérification côté superieur du carré de la blackline
    if (x > 0 && forms[x - 1][y] != null && forms[x - 1][y].getSideByIndex(1) != null) {
        Side side = forms[x - 1][y].getSideByIndex(1);
        if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
            if (forms[x][y].reverse){
                if(!forms[x-1][y].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide().getNext().getNext());
                }
                else{
                    blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide().getNext().getNext());
                }
        }
            else {
                if(!forms[x-1][y].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                }
                else{
                 blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide());
                }
            }
            moved = true;  
        }
    }

    //
    
    if (moved) {
        updateBorders();
        return;
    }

    // Vérification côté inférieur du carré de la blackline
    if (x < rows - 1 && forms[x + 1][y] != null && forms[x + 1][y].getSideByIndex(3) != null) {
        Side side = forms[x + 1][y].getSideByIndex(3);
        if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
            if (forms[x][y].reverse){
                if(!forms[x+1][y].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide().getNext().getNext());
                }
                else{
                    blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide().getNext().getNext());
                }
        }
            else {
                if(!forms[x+1][y].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                }
                else{
                 blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide());
                }
            }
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
            if (forms[x][y].reverse){
                if(!forms[x][y-1].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide().getNext().getNext());
                }
                else{
                    blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide().getNext().getNext());
                }
        }
            else {
                if(!forms[x][y-1].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                }
                else{
                 blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide());
                }
            }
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
            if (forms[x][y].reverse){
                if(!forms[x][y+1].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide().getNext().getNext());
                }
                else{
                    blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide().getNext().getNext());
                }
        }
            else {
                if(!forms[x][y+1].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                }
                else{
                 blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide());
                }
            }
            moved = true;  
        }
    }
        updateBorders();


        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////(marche avec le sens horaire)
    }

    private void updateBorders() {

        // Ca c'est pour supprimer les anciennes bordures rouges
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                panels[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            }
        }
        
        if (blackLine == null || blackLine.getCurrentSide() == null || blackLine.getCurrentSide().getParentForm() == null) {
            return;
        }

        Form parentForm = blackLine.getCurrentSide().getParentForm();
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
            return;
        }


        // Affichage de la ligne rouge en fonction d'ou est la blackline 
        int sideIndex = parentForm.getSideIndex(blackLine.getCurrentSide());
        switch (sideIndex) {
            case 0 -> panels[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 0, 0, 5, Color.RED));
            case 1 -> panels[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 0, 5, 0, Color.RED));
            case 2 -> panels[formX][formY].setBorder(BorderFactory.createMatteBorder(0, 5, 0, 0, Color.RED));
            case 3 -> panels[formX][formY].setBorder(BorderFactory.createMatteBorder(5, 0, 0, 0, Color.RED));
        }
    }
}
