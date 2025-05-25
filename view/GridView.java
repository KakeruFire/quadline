package view;

import controller.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import javax.swing.border.Border;
import model.*;
import ressources.Sound.Sound;

/**
 * Représente la grille de jeu, affichée comme une matrice de JPanel.
 * Elle gère l'affichage, les clics sur les cellules, les lignes (actives)
 * et vertes (fins), ainsi que la détection de la victoire.
 */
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
        initializePanels();
    }

    /**
     * Initialise les panneaux de la grille et y ajoute un écouteur de clic.
     */
    public void initializePanels() {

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
                        controller.initPanel(panelPositions, panel); // ? Est-ce que j'ai pas fait une bourde
                    }
                });

                panels[i][j] = panel;
                panelPositions.put(panel, new int[] { i, j });
                add(panel);
            }
        }
        updateBorders(); // Rafraichie la page
    }

    /**
     * Met à jour l'affichage des bordures autour des cellules pour refléter
     * la position des lignes (rouge) et des lignes de fin (vert).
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
                if (blackLine.getCurrentSide() == endLine.getSide()
                        || blackLine.getCurrentSide().getConnectedSide() == endLine.getSide()) {
                    matched = true;
                    hasStarted = true;
                    break;
                }
            }
            checks.add(matched);
        }

        if (hasStarted && !checks.contains(false)) {
            Sound sound0 = new Sound("ressources\\Sound\\res\\" + "success_sound.wav");
            sound0.play();
            JOptionPane.showMessageDialog(this,
                    "🎉 BRAVO ! Vous avez atteint toutes les lignes d'arrivée !",
                    "Victoire", JOptionPane.INFORMATION_MESSAGE);
            controller.loadNextLevel();
        }
    }

    /**
     * Effectue une rotation d'une image autour de son centre.
     *
     * @param icon         L'image à faire pivoter.
     * @param angleDegrees L'angle de rotation en degrés.
     * @return Une nouvelle ImageIcon contenant l'image pivotée.
     */
    public ImageIcon rotateImage(ImageIcon icon, double angleDegrees) {
        Image image = icon.getImage();
        int w = image.getWidth(null);
        int h = image.getHeight(null);

        if (w <= 0 || h <= 0) {
            System.err.println("Image invalide : " + icon.getDescription());
            return icon;
        }

        BufferedImage rotatedImage = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = rotatedImage.createGraphics();

        // Rotation autour du centre de l’image
        g2d.rotate(Math.toRadians(angleDegrees), w / 2.0, h / 2.0);
        g2d.drawImage(image, 0, 0, null);
        g2d.dispose();

        return new ImageIcon(rotatedImage);
    }

    /**
     * Redimensionne une image à une taille spécifique.
     *
     * @param icon   L'icône d'origine à redimensionner.
     * @param width  La nouvelle largeur en pixels.
     * @param height La nouvelle hauteur en pixels.
     * @return Une nouvelle ImageIcon redimensionnée avec un rendu lissé.
     */
    private ImageIcon scaleIcon(ImageIcon icon, int width, int height) {
        Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    /**
     * Met à jour l'affichage graphique d'une cellule de la grille en fonction de
     * son contenu.
     *
     * @param row La ligne de la cellule à mettre à jour.
     * @param col La colonne de la cellule à mettre à jour.
     */
    public void updateCellDisplay(int row, int col) {
        ImageIcon arrow = new ImageIcon("ressources/images/arrow.png"); // flèche vers le haut
        ImageIcon arrowRight = rotateImage(arrow, 90);
        ImageIcon arrowDown = rotateImage(arrow, 180);
        ImageIcon arrowLeft = rotateImage(arrow, 270);

        Form form = forms[row][col];
        JPanel panel = panels[row][col];
        panel.removeAll();

        JLabel label = new JLabel();
        if (form instanceof PushSquare pushSquare) {
            switch (pushSquare.getPushDirection()) {
                case UP -> label.setIcon(scaleIcon(arrow, CELL_SIZE, CELL_SIZE));
                case DOWN -> label.setIcon(scaleIcon(arrowDown, CELL_SIZE, CELL_SIZE));
                case LEFT -> label.setIcon(scaleIcon(arrowLeft, CELL_SIZE, CELL_SIZE));
                case RIGHT -> label.setIcon(scaleIcon(arrowRight, CELL_SIZE, CELL_SIZE));
            }
        } else if (form instanceof Square) { // Ne fonctionne pas, je ne comprends pas...
            label.setIcon(scaleIcon(new ImageIcon("resources/images/rotate.png"), CELL_SIZE, CELL_SIZE));
        }

        panel.add(label);
        panel.revalidate();
        panel.repaint();
    }

    // * Getters

    /**
     * Getter de Map de panel et de tableau de int.
     */
    public Map<JPanel, int[]> getPanelPositions() {
        return panelPositions;
    }

    /**
     * Getter de panels.
     */
    public JPanel[][] getPanels() {
        return panels;
    }

    /**
     * Getter de forms.
     */
    public Form[][] getForms() {
        return forms;
    }

    /**
     * Getter de rows.
     */
    public int getRows() {
        return rows;
    }

    /**
     * Getter de cols.
     */
    public int getCols() {
        return cols;
    }

    /**
     * Getter de hasStarted.
     */
    public boolean isHasStarted() {
        return hasStarted;
    }

    /**
     * Setter de rows et cols.
     */
    public void setRowsCols(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
    }

    /**
     * Setter de hasStarted.
     */
    public void setHasStarted(boolean hasStarted) {
        this.hasStarted = hasStarted;
    }
}
