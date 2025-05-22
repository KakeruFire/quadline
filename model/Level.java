package model;

import java.util.ArrayList;
import java.util.List;

public class Level {
    private int rows, cols, index;
    private final Square[][] grid;
    private final List<BlackLine> blackLines; // liste de blackLine dans le niveau
    private final List<EndLine> endLines; // liste de endLine dans le niveau

    public Level(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.index = 1;
        this.grid = new Square[rows][cols];
        this.blackLines = new ArrayList<>();
        this.endLines = new ArrayList<>();
    }

    // ajoute une blackLine au niveau
    public void addBlackLine(BlackLine blackLine) {
        if (blackLine != null) {
            System.out.println("YOLOOOOOOOOOOOOOO WOUHOU");
            blackLines.add(blackLine);
        }
    }

    // ajoute une endLine au niveau (Merci Willy)
    public void addEndLine(EndLine endLine) {
        if (endLine != null) {
            endLines.add(endLine);
        }
    }

    // getter liste blackLine
    public List<BlackLine> getBlackLines() {
        return blackLines;
    }

    // Getter de la liste EndLines
    public List<EndLine> getEndLines() {
        return endLines;
    }

    public void addSquare(int row, int col, Square square) {
        if (isPositionValid(row, col)) {
            grid[row][col] = square;
            updateConnections(row, col);
        }
    }

    public Square getSquare(int row, int col) {
        return isPositionValid(row, col) ? grid[row][col] : null;
    }

    public boolean isPositionValid(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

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

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }
    
    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public void updateBorders(){
        updateBorders();
    }
}