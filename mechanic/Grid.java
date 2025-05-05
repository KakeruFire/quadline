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
    private final List<EndLine> endLines = new ArrayList<>();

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
                panelPositions.put(panel, new int[] { i, j });
                add(panel);
            }
        }

        // Ici tu places les carrés à la position que tu desires et tu les mets dans la


        // liste
        Map<List<Integer>, Square> squareMap = new HashMap<>();
        for (int x = 1; x <= 4; x++) {
            for (int y = 1; y <= 4; y++) {
                squareMap.put(List.of(x, y), new Square(false));
            }
        }

        // Ajout de l'endline 
        Square squareE = squareMap.get(List.of(2, 3));
        EndLine el1 = new EndLine(squareE.getSideByIndex(1));

        level.addEndLine(el1);

        endLines.add(el1);

        // Ajout de la blackline (ici on peut en ajouter plusieurs)
        BlackLine bl1 = new BlackLine(squareMap.get(List.of(2, 2)).getSideByIndex(2));
        BlackLine bl2 = new BlackLine(squareMap.get(List.of(3, 2)).getSideByIndex(3));

        level.addBlackLine(bl1);
        level.addBlackLine(bl2);

        blackLines.add(bl1);
        blackLines.add(bl2);

        // Là ça rend visible les boutons à la position de la liste avant ligne 34-52
        squareMap.forEach((pos, square) -> {
            level.addSquare(pos.get(0), pos.get(1), square);
            panels[pos.get(0)][pos.get(1)].setVisible(true);
            forms[pos.get(0)][pos.get(1)] = square;
        });

        updateBorders(); // Raffraichi la page
    }

    private void onSquareClick(int x, int y) {
        for (BlackLine blackLine : blackLines) {
            if (blackLine == null || blackLine.getCurrentSide() == null || forms[x][y] == null) {
                return;
            }

            Side currentSide = blackLine.getCurrentSide();
            Form currentForm = currentSide.getParentForm();

            // checkVictory();

            if (forms[x][y] == currentForm) { // Partie qui gère quand la blackline est sur le carré que t'as cliqué
                                              // autour
                                              // du carré
                blackLine.moveToNext();
                updateBorders();
            }

            // Ajouter un indicateur pour savoir si la BlackLine a été déplacée pour éviter
            // la superposition d'action

            // Ajouter un indicateur pour savoir si la BlackLine a été déplacée pour éviter
            // la superposition d'action

            ////////////////////////////////////////////////// TODO: Code à Simplifier plus tard avec des fonction lisible si vous avec du temps /////////////////////////////////////////////////////////
            boolean moved = tryMoveToAdjacentSide(x + 1, y, 0, currentSide, blackLine) || // haut du carré cliqué
                    tryMoveToAdjacentSide(x - 1, y, 2, currentSide, blackLine) || // bas
                    tryMoveToAdjacentSide(x, y - 1, 1, currentSide, blackLine) || // gauche
                    tryMoveToAdjacentSide(x, y + 1, 3, currentSide, blackLine); // droite

            if (moved) {
                updateBorders();
            }
        }
    }

    private boolean tryMoveToAdjacentSide(int nx, int ny, int sideIndex, Side currentSide, BlackLine blackLine) {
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

    /*
     * private void checkVictory(List<BlackLine> blackLines){
     * for (int i = 0; i < blackLines.size(); i++) {
     * 
     * }
     * if (blackLine.getCurrentSide() == endLine.getSide() ||
     * blackLine.getCurrentSide() == endLine.getSide().getNext().getConnectedSide())
     * {
     * JOptionPane.showMessageDialog(this, "BRAVO ! T'AS FINI LE NIVEAU",
     * "Victoire", JOptionPane.INFORMATION_MESSAGE);
     * }
     * }
     */

    private void updateBorders() {
        // Ca c'est pour supprimer les anciennes bordures rouges
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                panels[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            }
        }

        // creation d'un stock temporaire afin d'affiche les blacklines simultanement
        Map<Form, int[]> redBordersByForm = new HashMap<>();
      
        for (BlackLine blackLine : blackLines) {  for (EndLine endline : endLines){
            if((endline.getSide() == blackLine.getCurrentSide() && endline.getSide().getParentForm() == blackLine.getCurrentSide().getParentForm()) 
            || (endline.getSide().getConnectedSide() == blackLine.getCurrentSide().getConnectedSide() && endline.getSide().getParentForm() == blackLine.getCurrentSide().getParentForm())
            || (endline.getSide().getConnectedSide() == blackLine.getCurrentSide() && endline.getSide().getParentForm() == blackLine.getCurrentSide().getParentForm())
            || (endline.getSide() == blackLine.getCurrentSide().getConnectedSide() && endline.getSide().getParentForm() == blackLine.getCurrentSide().getParentForm())
            || (endline.getSide() == blackLine.getCurrentSide() && endline.getSide().getConnectedSide().getParentForm() == blackLine.getCurrentSide().getParentForm())
            || (endline.getSide().getConnectedSide() == blackLine.getCurrentSide().getConnectedSide() && endline.getSide().getConnectedSide().getParentForm() == blackLine.getCurrentSide().getParentForm())
            || (endline.getSide().getConnectedSide() == blackLine.getCurrentSide() && endline.getSide().getConnectedSide().getParentForm() == blackLine.getCurrentSide().getParentForm())
            || (endline.getSide() == blackLine.getCurrentSide().getConnectedSide() && endline.getSide().getConnectedSide().getParentForm() == blackLine.getCurrentSide().getParentForm())
            || ()){
                //checkVictory()
            }






        }
            if (blackLine == null || blackLine.getCurrentSide() == null
                    || blackLine.getCurrentSide().getParentForm() == null) {
                continue;
            }

            Form parentForm = blackLine.getCurrentSide().getParentForm();
            int sideIndex = parentForm.getSideIndex(blackLine.getCurrentSide());

            // recupere les bordures rouges pour cette forme
            int[] borders = redBordersByForm.getOrDefault(parentForm, new int[] { 0, 0, 0, 0 });
            switch (sideIndex) {
                case 0 -> borders[0] = 5;
                case 1 -> borders[1] = 5;
                case 2 -> borders[2] = 5;
                case 3 -> borders[3] = 5;
            }
            redBordersByForm.put(parentForm, borders);
        }

        Map<Form, int[]> greenBordersByForm = new HashMap<>();

        /*for (EndLine endline : endLines) {
            if (endline == null || endline.getSide() == null
                    || endline.getSide().getParentForm() == null) {
                continue;
            }

            Form parentForm = endline.getSide().getParentForm();
            int sideIndex = parentForm.getSideIndex(endline.getSide());

            // recupere les bordures vertes pour cette forme
            int[] borders = greenBordersByForm.getOrDefault(parentForm, new int[] { 0, 0, 0, 0 });
            switch (sideIndex) {
                case 0 -> borders[0] = 5;
                case 1 -> borders[1] = 5;
                case 2 -> borders[2] = 5;
                case 3 -> borders[3] = 5;
            }
            greenBordersByForm.put(parentForm, borders);
        }*/

        // partie de la bordure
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
