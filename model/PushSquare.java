package model;

import java.util.List;

/**
 * Représente un carré spécial qui pousse les BlackLines dans une direction donnée.
 */
public class PushSquare extends Square {
    private final Direction pushDirection;

    /**
     * Crée un PushSquare avec une direction de poussée donnée.
     *
     * @param reverse        si l’ordre des côtés est inversé
     * @param pushDirection  direction vers laquelle les BlackLines sont poussées
     */
    public PushSquare(boolean reverse, Direction pushDirection) {
        super(reverse);
        this.pushDirection = pushDirection;
    }

    /**
     * Active l'effet de poussée sur les BlackLines présentes dans le niveau.
     * Méthode pour activer le push.
     *
     * @param level le niveau en cours
     * @param row   ligne du PushSquare
     * @param col   colonne du PushSquare
     */
    @Override
    public void activatePush(Level level, int row, int col) {
        System.err.println("jjjjjjjjjjj");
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
                if (parentForm instanceof PushSquare currentSquare) {
                    int currentRow = level.getRow(currentSquare);
                    int currentCol = level.getCol(currentSquare);

                    // Vérifier si la BlackLine est dans la direction du PushSquare
                    boolean isInPushDirection = switch (this.pushDirection) {
                        case RIGHT -> currentCol < col;
                        case LEFT -> currentCol > col;
                        case UP -> currentRow > row;
                        case DOWN -> currentRow < row;
                    };

                    if (isInPushDirection) {
                        // Calculer la prochaine position
                        int nextRow = currentRow + dy;
                        int nextCol = currentCol + dx;

                        // Si la prochaine position est hors de la grille, revenir au début
                        if (!level.isPositionValid(nextRow, nextCol)) {
                            switch (this.pushDirection) {
                                case RIGHT -> nextCol = 0;
                                case LEFT -> nextCol = level.getCols() - 1;
                                case UP -> nextRow = level.getRows() - 1;
                                case DOWN -> nextRow = 0;
                            }
                        }

                        // Trouver le Form à la prochaine position
                        Form nextForm = level.getSquare(nextRow, nextCol);
                        if (nextForm != null) {
                            // Déplacer la BlackLine vers le côté correspondant du nextForm
                            int sideIndex = currentSquare.getSideList().indexOf(currentSide);
                            Side targetSide = nextForm.getSideList().get(sideIndex);
                            blackLine.moveTo(targetSide);
                        } else {
                            // Si aucun Form n'existe à la prochaine position, la BlackLine sort de la
                            // grille
                            blackLine.moveTo(null);
                        }
                    }
                }
            }
        }
    }

    /**
     * Getter de pushDirection.
     */
    public Direction getPushDirection() {
        return pushDirection;
    }
}