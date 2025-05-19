package model;

import view.*;

import controller.*;

public class GridModel {
    private final int rows, cols;
    private final Form[][] forms;

    public GridModel(int rows, int cols, Controller controller, GridView view) {
        this.rows = rows;
        this.cols = cols;
        this.forms = new Form[rows][cols];
    }

    /**
     * Gère le clic sur une cellule de la grille.
     */
    public int onSquareClick(int x, int y, BlackLine blackLine) {
            if (blackLine == null || blackLine.getCurrentSide() == null || forms[x][y] == null) {
                System.out.println("Erreur Start OnSquareClick");
                return 0;
            }

            Side currentSide = blackLine.getCurrentSide();
            Form currentForm = currentSide.getParentForm();

            if (currentSide == null){
                System.out.println("Currentside est nul");
            }

            if (forms[x][y] == currentForm) {
                System.out.println("Clicked: (" + x + ", " + y + ") - Form: " + forms[x][y]);
                return 1;
            }

            boolean moved = tryMoveToAdjacentSide(x + 1, y, 0, currentSide, blackLine) ||
                    tryMoveToAdjacentSide(x - 1, y, 2, currentSide, blackLine) ||
                    tryMoveToAdjacentSide(x, y - 1, 1, currentSide, blackLine) ||
                    tryMoveToAdjacentSide(x, y + 1, 3, currentSide, blackLine);

            if (moved) {
                return 2;
            }
        System.out.println("Erreur fin OnSquareClick");
        return 0;
    }

    /**
     * Essaie de déplacer une ligne noire vers une cellule adjacente,
     * en vérifiant la validité de la connexion.
     *
     * @param nx         coordonnée x cible
     * @param ny         coordonnée y cible
     * @param sideIndex  index du côté à vérifier
     * @param currentSide côté actuel de la ligne noire
     * @param blackLine  ligne noire à déplacer
     * @return true si le déplacement est effectué, false sinon
     */
    private boolean tryMoveToAdjacentSide(int nx, int ny, int sideIndex, Side currentSide, BlackLine blackLine) {
        if (nx >= 0 && nx < rows && ny >= 0 && ny < cols && forms[nx][ny] != null) {
            Side adjacentSide = forms[nx][ny].getSideByIndex(sideIndex);
            if (adjacentSide != null && adjacentSide.getBlackLine() != null &&
                    adjacentSide.getBlackLine().getCurrentSide() == currentSide) {
                blackLine.moveTo(currentSide.getConnectedSide().getNext());
                System.out.println("Déplacement réalisé");
                return true;
            }
        }
        System.out.println("Erreur déplacement tryMoveToAdjacentSide");
        return false;
    }
}


