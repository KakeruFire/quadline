package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un niveau du jeu, composé d'une grille de carrés (Square),
 * et de lignes noires (BlackLine) ainsi que de lignes de fin (EndLine).
 */
public class Level {
    private int rows, cols, index;
    private final Square[][] grid;
    private final List<BlackLine> blackLines; // liste de blackLine dans le niveau
    private final List<EndLine> endLines; // liste de endLine dans le niveau

    /**
     * Crée un nouveau niveau vide.
     *
     * @param rows Nombre de lignes.
     * @param cols Nombre de colonnes.
     */
    public Level(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.index = 1;
        this.grid = new Square[rows][cols];
        this.blackLines = new ArrayList<>();
        this.endLines = new ArrayList<>();
    }

    /**
     * Ajoute une blackLine au niveau.
     * 
     * @param blackLine la blackLine qu'on ajoute.
     */
    public void addBlackLine(BlackLine blackLine) {
        if (blackLine != null) {
            blackLines.add(blackLine);
        }
    }

    /**
     * Ajoute une endLine au niveau.
     * 
     * @param endLine l'endLine qu'on ajoute.
     */
    public void addEndLine(EndLine endLine) {
        if (endLine != null) {
            endLines.add(endLine);
        }
    }

    /**
     * Ajoute un carré à une position donnée dans la grille.
     *
     * @param row Ligne cible.
     * @param col Colonne cible.
     * @param square Carré à placer.
     */
    public void addSquare(int row, int col, Square square) {
        if (isPositionValid(row, col)) {
            grid[row][col] = square;
            updateConnections(row, col);
        }
    }

    /**
     * Met à jour les connexions entre les côtés d’un carré et ses voisins.
     */
    private void updateConnections(int row, int col) {
        Square current = grid[row][col];
        if (current == null)
            return;

        // vérifie les forms vosines et connecte les cotés
        if (isPositionValid(row - 1, col) && grid[row - 1][col] != null) {
            current.connectSide(0, grid[row - 1][col], 2); // Haut avec Bas
        }
        if (isPositionValid(row, col + 1) && grid[row][col + 1] != null) {
            current.connectSide(1, grid[row][col + 1], 3); // Droite avec Gauche
        }
        if (isPositionValid(row + 1, col) && grid[row + 1][col] != null) {
            current.connectSide(2, grid[row + 1][col], 0); // Bas avec Haut
        }
        if (isPositionValid(row, col - 1) && grid[row][col - 1] != null) {
            current.connectSide(3, grid[row][col - 1], 1); // Gauche avec Droite
        }
    }

    /**
     * Vérifie si une position est valide dans la grille.
     */
    public boolean isPositionValid(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    // * Getter

    /**
     * Getter de liste de blackLine.
     */
    public List<BlackLine> getBlackLines() {
        return blackLines;
    }

    /**
     * Getter de la liste endLine.
     */
    public List<EndLine> getEndLines() {
        return endLines;
    }

    /**
     * Getter du square situé à une position donnée.
     */
    public Square getSquare(int row, int col) {
        return isPositionValid(row, col) ? grid[row][col] : null;
    }

    /**
     * Getter de row du square.
     */
    public int getRow(Square square) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == square) {
                    return i;
                }
            }
        }
        return -1;
    }

    /**
     * Getter de col du square.
     */
    public int getCol(Square square) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == square) {
                    return j;
                }
            }
        }
        return -1;
    }

    public Square[][] getGrid() {
        return grid;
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
     * Getter de index.
     */
    public int getIndex() {
        return index;
    }

    /**
     * Setter de index.
     */
    public void setIndex(int index) {
        this.index = index;
    }
}