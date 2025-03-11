package mechanic;

public enum Direction {
    UP, DOWN, LEFT, RIGHT;

    public int[] nextPosition(int row, int col) {
        switch (this) {
            case UP:    return new int[]{row - 1, col};
            case DOWN:  return new int[]{row + 1, col};
            case LEFT:  return new int[]{row, col - 1};
            case RIGHT: return new int[]{row, col + 1};
            default:    return new int[]{row, col};
        }
    }
}
