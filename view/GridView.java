package view;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import javax.swing.*;
import javax.swing.border.Border;

import controller.*;
import model.*;

public class GridView extends JPanel {
    private int rows;
    private int cols;
    private final JPanel[][] panels;
    private final Form[][] forms;
    private static final int CELL_SIZE = 50;
    private final Map<JPanel, int[]> panelPositions = new HashMap<>();
    private Controller controller;
    private boolean hasStarted = false;

    /**
     * Construit une nouvelle grille de taille spécifiée.
     *
     * @param rows nombre de lignes
     * @param cols nombre de colonnes
     */
    public GridView(int rows, int cols, Controller controller) {
        this.rows = rows;
        this.cols = cols;
        this.panels = new JPanel[rows][cols];
        this.forms = new Form[rows][cols];
        this.controller = controller;

        setDoubleBuffered(true);
        setLayout(new GridLayout(rows, cols));
        initializeButtons();

        updateBorders(); // Raffraichit la page
    }

    public void initializeButtons() {

        // Créé le tableau de Squares inital (càd y compris les Squares
        // non-actionnables/visibles)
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
                        controller.getModel().onSquareClick(position[0], position[1]); // ? Est-ce que j'ai pas fait une bourde
                        System.out.println("Panel clicked at: " + position[0] + ", " + position[1]);
                    }
                });

                panels[i][j] = panel;
                panelPositions.put(panel, new int[] { i, j });
                add(panel);
            }
        }
        updateBorders(); // Raffraichie la page

        Map<List<Integer>, Square> squareMap = new HashMap<>();
        for (int x = 1; x <= 4; x++) {
            for (int y = 1; y <= 4; y++) {
                squareMap.put(List.of(x, y), new Square(false));
            }
        }

        // EndLine
        Square squareE = squareMap.get(List.of(2, 3));
        EndLine el1 = new EndLine(squareE.getSideByIndex(1));
        controller.getCurrentLevel().addEndLine(el1);
        controller.getEndLines().add(el1);
        Square squareE1 = squareMap.get(List.of(2, 3));
        EndLine el2 = new EndLine(squareE1.getSideByIndex(0));
        controller.getCurrentLevel().addEndLine(el2);
        controller.getEndLines().add(el2);

        // BlackLines
        BlackLine bl1 = new BlackLine(squareMap.get(List.of(2, 2)).getSideByIndex(2));
        BlackLine bl2 = new BlackLine(squareMap.get(List.of(3, 2)).getSideByIndex(3));
        controller.getCurrentLevel().addBlackLine(bl1);
        controller.getCurrentLevel().addBlackLine(bl2);
        controller.getBlackLines().add(bl1);
        controller.getBlackLines().add(bl2);

        squareMap.forEach((pos, square) -> {
            controller.getCurrentLevel().addSquare(pos.get(0), pos.get(1), square);
            panels[pos.get(0)][pos.get(1)].setVisible(true);
            forms[pos.get(0)][pos.get(1)] = square;
        });

        //updateBorders();
    }

    /**
     * Met à jour l'affichage des bordures autour des cellules pour refléter
     * la position des lignes noires (rouge) et des lignes de fin (vert).
     * Vérifie également les conditions de victoire.
     */
    public void updateBorders() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                panels[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            }
        }

        Map<Form, int[]> redBordersByForm = new HashMap<>();

        for (BlackLine blackLine : controller.getBlackLines()) {
            for (EndLine endline : controller.getEndLines()) {

                /*
                 * if((endline.getSide() == blackLine.getCurrentSide() &&
                 * endline.getSide().getParentForm() ==
                 * blackLine.getCurrentSide().getParentForm())
                 * || (endline.getSide().getConnectedSide() ==
                 * blackLine.getCurrentSide().getConnectedSide() &&
                 * endline.getSide().getParentForm() ==
                 * blackLine.getCurrentSide().getParentForm())
                 * || (endline.getSide().getConnectedSide() == blackLine.getCurrentSide() &&
                 * endline.getSide().getParentForm() ==
                 * blackLine.getCurrentSide().getParentForm())
                 * || (endline.getSide() == blackLine.getCurrentSide().getConnectedSide() &&
                 * endline.getSide().getParentForm() ==
                 * blackLine.getCurrentSide().getParentForm())
                 * || (endline.getSide() == blackLine.getCurrentSide() &&
                 * endline.getSide().getConnectedSide().getParentForm() ==
                 * blackLine.getCurrentSide().getParentForm())
                 * || (endline.getSide().getConnectedSide() ==
                 * blackLine.getCurrentSide().getConnectedSide() &&
                 * endline.getSide().getConnectedSide().getParentForm() ==
                 * blackLine.getCurrentSide().getParentForm())
                 * || (endline.getSide().getConnectedSide() == blackLine.getCurrentSide() &&
                 * endline.getSide().getConnectedSide().getParentForm() ==
                 * blackLine.getCurrentSide().getParentForm())
                 * || (endline.getSide() == blackLine.getCurrentSide().getConnectedSide() &&
                 * endline.getSide().getConnectedSide().getParentForm() ==
                 * blackLine.getCurrentSide().getParentForm())){
                 * //checkVictory()
                 * }
                 */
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
        for (EndLine endline : controller.getEndLines()) {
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

        for (EndLine endLine : controller.getEndLines()) {
            boolean matched = false;

            for (BlackLine blackLine : controller.getBlackLines()) {
                if (blackLine.getCurrentSide() == endLine.getSide()) {
                    matched = true;
                    break;
                }
            }
            checks.add(matched);
        }

        if (hasStarted && !checks.contains(false)) {
            JOptionPane.showMessageDialog(this,
                    "🎉 BRAVO ! Vous avez atteint toutes les lignes d'arrivée !",
                    "Victoire", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public Map<JPanel, int[]> getPanelPositions() {
        return panelPositions;
    }

    public JPanel[][] getPanels() {
        return panels;
    }

    public Form[][] getForms() {
        return forms;
    }

    public void setRowsCols(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public boolean isHasStarted() {
        return hasStarted;
    }

    public void setHasStarted(boolean hasStarted) {
        this.hasStarted = hasStarted;
    }
}
