package mechanic;

import java.util.List;

public class PushSquare extends Square {
    private final Direction pushDirection;

    public PushSquare(boolean reverse, Direction pushDirection) {
        super(reverse);
        this.pushDirection = pushDirection;
    }

    public Direction getPushDirection() {
        return pushDirection;
    }

    // Méthode pour activer le push
    public void activatePush(Level level, int row, int col) {
        List<BlackLine> blackLines = level.getBlackLines();
        int dx = 0, dy = 0;
        switch (this.pushDirection) {
            case RIGHT -> dx = 1;
            case LEFT -> dx = -1;
            case UP -> dy = -1;
            case DOWN -> dy = 1;
        }

        // Parcourir toutes les BlackLine
        for (BlackLine blackLine : blackLines) {
            Side currentSide = blackLine.getCurrentSide();
            if (currentSide != null) {
                Form parentForm = currentSide.getParentForm();
                if (parentForm instanceof Square currentSquare) {
                    int currentRow = level.getRow(currentSquare);
                    int currentCol = level.getCol(currentSquare);

                    // Vérifier si la BlackLine est dans la direction du PushSquare
                    boolean isInPushDirection = false;
                    switch (this.pushDirection) {
                        case RIGHT -> isInPushDirection = currentCol < col;
                        case LEFT -> isInPushDirection = currentCol > col;
                        case UP -> isInPushDirection = currentRow > row;
                        case DOWN -> isInPushDirection = currentRow < row;
                    }

                    if (isInPushDirection) {
                        // Calculer la prochaine position
                        int nextRow = currentRow + dy;
                        int nextCol = currentCol + dx;

                        // Si la prochaine position est hors de la grille, revenir au début
                        if (!level.isPositionValid(nextRow, nextCol)) {
                            switch (this.pushDirection) {
                                case RIGHT -> nextCol = 0; // Revenir à la première colonne
                                case LEFT -> nextCol = level.getMaxCols() - 1; // Revenir à la dernière colonne
                                case UP -> nextRow = level.getMaxRows() - 1; // Revenir à la dernière ligne
                                case DOWN -> nextRow = 0; // Revenir à la première ligne
                            }
                        }

                        // Trouver le Square à la prochaine position
                        Square nextSquare = level.getSquare(nextRow, nextCol);
                        if (nextSquare != null) {
                            // Déplacer la BlackLine vers le côté correspondant du nextSquare
                            int sideIndex = currentSquare.getSideIndex(currentSide);
                            Side targetSide = nextSquare.getSideByIndex(sideIndex);
                            blackLine.moveTo(targetSide);
                            blackLine.handleTeleport(); // Gérer les téléporteurs si nécessaire
                        } else {
                            // Si aucun Square n'existe à la prochaine position, la BlackLine sort de la grille
                            blackLine.moveTo(null);
                        }
                    }
                }
            }
        }
    }
}