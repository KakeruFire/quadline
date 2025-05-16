package mechanic;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.Border;

/**
 * La classe Grid représente une grille de jeu composée de cellules contenant
 * des formes (Form). Elle gère l'affichage des éléments, les interactions avec
 * la souris, les mouvements des lignes noires (BlackLine), et les vérifications
 * de victoire.
 *
 * Cette classe est utilisée comme base visuelle et logique pour manipuler
 * les éléments de niveau dans le jeu Quadline.
 */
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

    /**
     * Construit une nouvelle grille de taille spécifiée.
     *
     * @param rows nombre de lignes
     * @param cols nombre de colonnes
     */
    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.panels = new JPanel[rows][cols];
        this.forms = new Form[rows][cols];

        setDoubleBuffered(true);
        setLayout(new GridLayout(rows, cols));
        initializeButtons();
    }

    /**
     * Initialise les boutons (cellules) de la grille et les éléments de niveau.
     */
    private void initializeButtons() {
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

        Map<List<Integer>, Square> squareMap = new HashMap<>();
        for (int x = 1; x <= 4; x++) {
            for (int y = 1; y <= 4; y++) {
                squareMap.put(List.of(x, y), new Square(false));
            }
        }

        // EndLine
        Square squareE = squareMap.get(List.of(2, 3));
        EndLine el1 = new EndLine(squareE.getSideByIndex(1));
        level.addEndLine(el1);
        endLines.add(el1);
        Square squareE1 = squareMap.get(List.of(2, 3));
        EndLine el2 = new EndLine(squareE1.getSideByIndex(0));
        level.addEndLine(el2);
        endLines.add(el2);

        // BlackLines
        BlackLine bl1 = new BlackLine(squareMap.get(List.of(2, 2)).getSideByIndex(2));
        BlackLine bl2 = new BlackLine(squareMap.get(List.of(3, 2)).getSideByIndex(3));
        level.addBlackLine(bl1);
        level.addBlackLine(bl2);
        blackLines.add(bl1);
        blackLines.add(bl2);

        squareMap.forEach((pos, square) -> {
            level.addSquare(pos.get(0), pos.get(1), square);
            panels[pos.get(0)][pos.get(1)].setVisible(true);
            forms[pos.get(0)][pos.get(1)] = square;
        });

        updateBorders();
    }

    /**
     * Gère le clic sur une cellule de la grille.
     */
    private void onSquareClick(int x, int y) {
        for (BlackLine blackLine : blackLines) {
            if (blackLine == null || blackLine.getCurrentSide() == null || forms[x][y] == null) {
                return;
            }

            Side currentSide = blackLine.getCurrentSide();
            Form currentForm = currentSide.getParentForm();

            if (forms[x][y] == currentForm) {
                blackLine.moveToNext();
                updateBorders();
            }

            boolean moved = tryMoveToAdjacentSide(x + 1, y, 0, currentSide, blackLine) ||
                    tryMoveToAdjacentSide(x - 1, y, 2, currentSide, blackLine) ||
                    tryMoveToAdjacentSide(x, y - 1, 1, currentSide, blackLine) ||
                    tryMoveToAdjacentSide(x, y + 1, 3, currentSide, blackLine);

            if (moved) {
                updateBorders();
            }
        }
    }

    /**
     * Essaie de déplacer une ligne noire vers une cellule adjacente,
     * en vérifiant la validité de la connexion.
     *
     * @param nx         coordonnée x cible
     * @param ny         coordonnée y cible
     * @param sideIndex  index du côté à vérifier
     * @param currentSide côté actuel de la ligne noire
     * @param blackLine  ligne noire à déplacer
     * @return true si le déplacement est effectué, false sinon
     */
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

    /**
     * Met à jour l'affichage des bordures autour des cellules pour refléter
     * la position des lignes noires (rouge) et des lignes de fin (vert).
     * Vérifie également les conditions de victoire.
     */
    private void updateBorders() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                panels[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            }
        }

        Map<Form, int[]> redBordersByForm = new HashMap<>();

        for (BlackLine blackLine : blackLines) {
            for (EndLine endline : endLines) {
                
                /*if((endline.getSide() == blackLine.getCurrentSide() && endline.getSide().getParentForm() == blackLine.getCurrentSide().getParentForm())
                || (endline.getSide().getConnectedSide() == blackLine.getCurrentSide().getConnectedSide() && endline.getSide().getParentForm() == blackLine.getCurrentSide().getParentForm())
                || (endline.getSide().getConnectedSide() == blackLine.getCurrentSide() && endline.getSide().getParentForm() == blackLine.getCurrentSide().getParentForm())
                || (endline.getSide() == blackLine.getCurrentSide().getConnectedSide() && endline.getSide().getParentForm() == blackLine.getCurrentSide().getParentForm())
                || (endline.getSide() == blackLine.getCurrentSide() && endline.getSide().getConnectedSide().getParentForm() == blackLine.getCurrentSide().getParentForm())
                || (endline.getSide().getConnectedSide() == blackLine.getCurrentSide().getConnectedSide() && endline.getSide().getConnectedSide().getParentForm() == blackLine.getCurrentSide().getParentForm())
                || (endline.getSide().getConnectedSide() == blackLine.getCurrentSide() && endline.getSide().getConnectedSide().getParentForm() == blackLine.getCurrentSide().getParentForm())
                || (endline.getSide() == blackLine.getCurrentSide().getConnectedSide() && endline.getSide().getConnectedSide().getParentForm() == blackLine.getCurrentSide().getParentForm())){
                //checkVictory()
                }*/
            }
            if (blackLine == null || blackLine.getCurrentSide() == null
                    || blackLine.getCurrentSide().getParentForm() == null) {
                continue;
            }

            Form parentForm = blackLine.getCurrentSide().getParentForm();
            int sideIndex = parentForm.getSideIndex(blackLine.getCurrentSide());

            int[] borders = redBordersByForm.getOrDefault(parentForm, new int[] { 0, 0, 0, 0 });
            borders[sideIndex] = 5;
            redBordersByForm.put(parentForm, borders);
        }

        Map<Form, int[]> greenBordersByForm = new HashMap<>();
        for (EndLine endline : endLines) {
            if (endline == null || endline.getSide() == null
                    || endline.getSide().getParentForm() == null) {
                continue;
            }

            Form parentForm = endline.getSide().getParentForm();
            int sideIndex = parentForm.getSideIndex(endline.getSide());

            int[] borders = greenBordersByForm.getOrDefault(parentForm, new int[] { 0, 0, 0, 0 });
            borders[sideIndex] = 5;
            greenBordersByForm.put(parentForm, borders);
        }

        // Border ROUGE 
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

        // Border VERTE (confondu avec le rouge sur la même bordure)
        for (Map.Entry<Form, int[]> entry : greenBordersByForm.entrySet()) {
            Form form = entry.getKey();
            int[] borders = entry.getValue();

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    if (forms[i][j] == form) {
                        Border greenBorder = BorderFactory.createMatteBorder(
                                borders[0], borders[3], borders[2], borders[1], Color.GREEN);
                        Border existingBorder = panels[i][j].getBorder();
                        panels[i][j].setBorder(BorderFactory.createCompoundBorder(existingBorder, greenBorder));
                    }
                }
            }
        }

        // Conditions de victoire
        List<Boolean> checks = new ArrayList<>();

        for (EndLine endLine : endLines) {
            boolean matched = false;

            for (BlackLine blackLine : blackLines) {
                if (blackLine.getCurrentSide() == endLine.getSide()) {
                    matched = true;
                    break;
                }
            }

            checks.add(matched);
        }

        if (!checks.contains(false)) {
            JOptionPane.showMessageDialog(this,
                    "🎉 BRAVO ! Vous avez atteint toutes les lignes d'arrivée !",
                    "Victoire", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}