package model;

public enum Direction {
    UP, DOWN, LEFT, RIGHT;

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
