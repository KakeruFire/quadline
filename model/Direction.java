package model;

/**
 * Enumération des directions possibles dans la grille.
 * Sert à calculer les nouvelles positions lors des déplacements.
 */
public enum Direction {
    UP, DOWN, LEFT, RIGHT;

    /**
     * Calcule la prochaine position dans la grille à partir d'une position donnée.
     *
     * @param row Ligne actuelle.
     * @param col Colonne actuelle.
     * @return Un tableau contenant les nouvelles coordonnées [ligne, colonne].
     */
    public int[] nextPosition(int row, int col) {
        return switch (this) {
            case UP -> new int[] { row - 1, col };
            case DOWN -> new int[] { row + 1, col };
            case LEFT -> new int[] { row, col - 1 };
            case RIGHT -> new int[] { row, col + 1 };
            default -> new int[] { row, col };
        };
    }
}