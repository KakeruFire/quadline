package mechanic;

public class PushSquare extends Square {
    private final Direction pushDirection;

    public PushSquare(boolean reverse, Direction pushDirection) {
        super(reverse);
        this.pushDirection = pushDirection;
    }

    public Direction getPushDirection() { 
        return pushDirection; 
    }

    public void activatePush(Level level, int row, int col) {
        int dx = 0, dy = 0;
        switch (this.pushDirection) {
            case RIGHT: dx = 1; break;
            case LEFT:  dx = -1; break;
            case UP:    dy = -1; break;
            case DOWN:  dy = 1; break;
        }
    
        for (int i = 0; i < level.getMaxRows(); i++) {
            for (int j = 0; j < level.getMaxCols(); j++) {
                Square square = level.getSquare(i, j);
                if (square instanceof PushSquare && ((PushSquare) square).getPushDirection() == this.pushDirection) {
                    for (Side side : square.getSideList()) {
                        BlackLine bl = side.getBlackLine();
                        if (bl != null) {
                            int sideIndex = square.getSideIndex(side);
    
                            int nextRow = i + dy;
                            int nextCol = j + dx;
    
                            if (!level.isPositionValid(nextRow, nextCol)) {
                                if (pushDirection == Direction.RIGHT || pushDirection == Direction.LEFT) {
                                    nextRow = i;
                                    nextCol = (pushDirection == Direction.RIGHT) ? 0 : level.getMaxCols() - 1;
                                } else {
                                    nextCol = j;
                                    nextRow = (pushDirection == Direction.DOWN) ? 0 : level.getMaxRows() - 1;
                                }
                            }
    
                            Square nextSquare = level.getSquare(nextRow, nextCol);
                            if (nextSquare == null) {
                                nextSquare = square;
                            }
    
                            Side targetSide = nextSquare.getSideByIndex(sideIndex);
                            bl.moveTo(targetSide);
                            bl.handleTeleport();
                        }
                    }
                }
            }
        }
    }
}
