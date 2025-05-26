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
        List<BlackLine> blackLines = level.getBlackLines();
        int dx = 0, dy = 0;
        switch (this.pushDirection) {
            case RIGHT -> dx = 1;
            case LEFT -> dx = -1;
            case UP -> dy = -1;
            case DOWN -> dy = 1;
        }

        for (BlackLine blackLine : blackLines) {
            Side currentSide = blackLine.getCurrentSide();
            if (currentSide != null) {
                Form parentForm = currentSide.getParentForm();

                int currentRow = level.getRow((Square)parentForm);
                int currentCol = level.getCol((Square)parentForm);

                boolean isInPushZone = switch (this.pushDirection) {
                    case RIGHT -> currentRow == row && currentCol >= col;
                    case LEFT -> currentRow == row && currentCol <= col;
                    case UP -> currentCol == col && currentRow <= row;
                    case DOWN -> currentCol == col && currentRow >= row;
                };

                if (isInPushZone) {
                    int nextRow = currentRow + dy;
                    int nextCol = currentCol + dx;

                    if (!level.isPositionValid(nextRow, nextCol)) {
                        // S'assurer de rester dans les bornes de la ligne ou colonne
                        switch (this.pushDirection) {
                            case RIGHT -> {
                                if (nextCol >= level.getCols()) {
                                    nextCol = 2; // retourne au debut de la lign
                                }
                            }
                            case LEFT -> {
                                if (nextCol < 0) {
                                    nextCol = level.getCols() - 1; // retourne a la fin de la ligne
                                }
                            }
                            case DOWN -> {
                                if (nextRow >= level.getRows()) {
                                    nextRow = 2; // retour au debut de la colonne
                                }
                            }
                            case UP -> {
                                if (nextRow < 0) {
                                    nextRow = level.getRows() - 1; // retour a la fin de la colonne
                                }
                            }
                        }
                    }

                    Form nextForm = level.getSquare(nextRow, nextCol);
                    if (nextForm != null) {
                        int sideIndex = parentForm.getSideList().indexOf(currentSide);
                        Side targetSide = nextForm.getSideList().get(sideIndex);
                        blackLine.moveTo(targetSide);
                    } else {
                        if(blackLine.getCurrentSide().getConnectedSide() != null){
                        blackLine.moveToNext();
                        blackLine.moveToNext();}// a optimiser
                        else{
                            // permet de renvoyer au debut
                            blackLine.moveToNext();
                            blackLine.moveToNext();
                            while(blackLine.getCurrentSide().getConnectedSide() != null){
                                blackLine.moveToConnectedNext();
                                blackLine.moveToNext();
                            }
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