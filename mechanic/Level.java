package mechanic;

import java.util.ArrayList;
import java.util.List;

public class Level {
    public static final int MAX_ROWS = 7;
    public static final int MAX_COLS = 10;
    private final Square[][] grid;
    private final List<BlackLine> blackLines; // liste de blackLine dans le niveau
    private final List<EndLine> endLines; // liste de endLine dans le niveau

    public Level() {
        this.grid = new Square[MAX_ROWS][MAX_COLS];
        this.blackLines = new ArrayList<>();
        this.endLines = new ArrayList<>();
    }

    // ajoute une blackLine au niveau
    public void addBlackLine(BlackLine blackLine) {
        if (blackLine != null) {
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
        return row >= 0 && row < MAX_ROWS && col >= 0 && col < MAX_COLS;
    }

    private void updateConnections(int row, int col) {
        Square current = grid[row][col];
        if (current == null) {
        System.out.println("Erreur de connection entre côté");
        return;
        }
        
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
        for (int i = 0; i < MAX_ROWS; i++) {
            for (int j = 0; j < MAX_COLS; j++) {
                if (grid[i][j] == square) {
                    return i;
                }
            }
        }
        return -1;
    }

    public int getCol(Square square) {
        for (int i = 0; i < MAX_ROWS; i++) {
            for (int j = 0; j < MAX_COLS; j++) {
                if (grid[i][j] == square) {
                    return j;
                }
            }
        }
        return -1;
    }

    public int getMaxRows() {
        return MAX_ROWS;
    }

    public int getMaxCols() {
        return MAX_COLS;
    }
}