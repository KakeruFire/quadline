package mechanic;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import javax.swing.border.Border; 

public class Grid extends JPanel {
    private final int rows;
    private final int cols;
    private final JPanel[][] panels;
    private final Form[][] forms;
    private static final int CELL_SIZE = 50;
    private final Map<JPanel, int[]> panelPositions = new HashMap<>();
    private final Level level = new Level();
    private final List<BlackLine> blackLines = new ArrayList<>();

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
        squareMap.put(List.of(2, 2), new Square(false));
        squareMap.put(List.of(2, 3), new Square(false));
        squareMap.put(List.of(2, 4), new Square(false));

        squareMap.put(List.of(3, 1), new Square(false));
        squareMap.put(List.of(3, 2), new Square(false));
        squareMap.put(List.of(3, 3), new Square(false));
        squareMap.put(List.of(3, 4), new Square(false));

        squareMap.put(List.of(4, 1), new Square(false));
        squareMap.put(List.of(4, 2), new Square(false));
        squareMap.put(List.of(4, 3), new Square(false));
        squareMap.put(List.of(4, 4), new Square(false));


        // Ajout de la blackline 
        BlackLine bl1 = new BlackLine(squareMap.get(List.of(2, 2)).getSideByIndex(2));
        BlackLine bl2 = new BlackLine(squareMap.get(List.of(3, 2)).getSideByIndex(3));

        level.addBlackLine(bl1);
        level.addBlackLine(bl2);

        blackLines.add(bl1);
        blackLines.add(bl2);

        // Là sa rends visible les bouton au position de la liste avant 
        squareMap.forEach((pos, square) -> {
            level.addSquare(pos.get(0), pos.get(1), square);
            panels[pos.get(0)][pos.get(1)].setVisible(true);
            forms[pos.get(0)][pos.get(1)] = square;
        });

        updateBorders(); //Raffraichie la page
    }

    private void onSquareClick(int x, int y) {
        for (BlackLine blackLine : blackLines){
        if (blackLine == null || blackLine.getCurrentSide() == null || forms[x][y] == null) {
            return;
        }

        Side currentSide = blackLine.getCurrentSide();
        Form currentForm = currentSide.getParentForm();

        if (forms[x][y] == currentForm) {   // Partie qui gere quand la blackline est sur le carré que as cliquer autour du carre
            blackLine.moveToNext();
            updateBorders();
        }


    // Ajouter un indicateur pour savoir si la BlackLine a été déplacée pour éviter la superposition d'action 

    ////////////////////////////////////////////////// TODO: Code à Simplifier plus tard avec des fonction lisible si vous avec du temps /////////////////////////////////////////////////////////
    boolean moved = 
        tryMoveToAdjacentSide(x + 1, y, 0, currentSide,blackLine) ||  // haut du carré cliqué
        tryMoveToAdjacentSide(x - 1, y, 2, currentSide,blackLine) ||  // bas
        tryMoveToAdjacentSide(x, y - 1, 1, currentSide,blackLine) ||  // gauche
        tryMoveToAdjacentSide(x, y + 1, 3, currentSide,blackLine);    // droite

    if (moved) {
        updateBorders();
    }}
    }

    private boolean tryMoveToAdjacentSide(int nx, int ny, int sideIndex, Side currentSide ,BlackLine blackLine) {
        if (nx >= 0 && nx < rows && ny >= 0 && ny < cols && forms[nx][ny] != null) {
            Side adjacentSide = forms[nx][ny].getSideByIndex(sideIndex);
            if (adjacentSide != null && adjacentSide.getBlackLine() != null &&
                adjacentSide.getBlackLine().getCurrentSide() == currentSide) {
                blackLine.moveTo(currentSide.getConnectedSide().getNext());
                return true;
            }
        }
        return false;
    }

    private void updateBorders() {
        // Réinitialiser les bordures à noir
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                panels[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            }
        }
    
        // Stock temporaire pour accumuler les côtés rouges par Form
        Map<Form, int[]> redBordersByForm = new HashMap<>();
    
        for (BlackLine blackLine : blackLines) {
            if (blackLine == null || blackLine.getCurrentSide() == null || blackLine.getCurrentSide().getParentForm() == null) {
                continue;
            }
    
            Form parentForm = blackLine.getCurrentSide().getParentForm();
            int sideIndex = parentForm.getSideIndex(blackLine.getCurrentSide());
    
            // Récupère ou initialise les bordures rouges pour cette Form
            int[] borders = redBordersByForm.getOrDefault(parentForm, new int[]{0, 0, 0, 0});
            switch (sideIndex) {
                case 0 -> borders[0] = 5; // top
                case 1 -> borders[1] = 5; // right
                case 2 -> borders[2] = 5; // bottom
                case 3 -> borders[3] = 5; // left
            }
            redBordersByForm.put(parentForm, borders);
        }
    
        // Applique les bordures cumulées à chaque carré
        for (Map.Entry<Form, int[]> entry : redBordersByForm.entrySet()) {
            Form form = entry.getKey();
            int[] borders = entry.getValue();
    
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    if (forms[i][j] == form) {
                        Border redBorder = BorderFactory.createMatteBorder(
                                borders[0], borders[3], borders[2], borders[1], Color.RED);
                        panels[i][j].setBorder(redBorder);
                    }
                }
            }
        }
    }
}
