package model;

import java.util.List;
import view.GridView;

/**
 * Modèle de la grille contenant des formes interactives.
 * Gère les clics et les interactions entre les lignes noires et les formes.
 */
public class GridModel {
    private final int rows, cols;
    private final Form[][] forms;
    private GridView view;
    private Level level ; 
    /**
     * Initialise le modèle de la grille.
     *
     * @param rows Nombre de lignes.
     * @param cols Nombre de colonnes.
     * @param view Vue associée à ce modèle.
     */
    public GridModel(int rows, int cols, GridView view,Level level) {
        this.rows = rows;
        this.cols = cols;
        this.forms = new Form[rows][cols];
        this.view = view;
        this.level=level;
    }

    /**
     * Gère le clic sur une cellule de la grille.
     * 
     * @param x entier indiquant le x de la cellule.
     * @param y entier indiquant le x de la cellule.
     * @param blackLines List de blacklines qui seraient sur la grille.
     */
    public void onSquareClick(int x, int y, List<BlackLine> blackLines) {
        for (BlackLine blackLine : blackLines) {
            if (blackLine == null || blackLine.getCurrentSide() == null || view.getForms()[x][y] == null) {
                System.out.println("Erreur Start OnSquareClick");
            }

            Side currentSide = blackLine.getCurrentSide();
            Form currentForm = currentSide.getParentForm();
            if (!(view.getForms()[x][y] instanceof PushSquare)){
            if (view.getForms()[x][y] == currentForm) {
                blackLine.moveToNext();
                view.updateBorders();
            }

            boolean moved = tryMoveToAdjacentSide(x + 1, y, 0, currentSide, blackLine) ||
                    tryMoveToAdjacentSide(x - 1, y, 2, currentSide, blackLine) ||
                    tryMoveToAdjacentSide(x, y - 1, 1, currentSide, blackLine) ||
                    tryMoveToAdjacentSide(x, y + 1, 3, currentSide, blackLine);

            if (moved) {
                view.updateBorders();
            }
            }
            else{
                int xx = level.getRow((Square)view.getForms()[x][y]);
                int yy = level.getCol((Square)view.getForms()[x][y]);
                view.getForms()[x][y].activatePush(this.level,xx,yy);
                
                view.updateBorders(); 
            }
        }
    }

    /**
     * Essaie de déplacer une ligne noire vers une cellule adjacente,
     * en vérifiant la validité de la connexion.
     *
     * @param nx          coordonnée x cible
     * @param ny          coordonnée y cible
     * @param sideIndex   index du côté à vérifier
     * @param currentSide côté actuel de la ligne noire
     * @param blackLine   ligne noire à déplacer
     * @return true si le déplacement est effectué, false sinon
     */
    private boolean tryMoveToAdjacentSide(int nx, int ny, int sideIndex, Side currentSide, BlackLine blackLine) {
        if (nx >= 0 && nx < rows && ny >= 0 && ny < cols && view.getForms()[nx][ny] != null) {
            Side adjacentSide = view.getForms()[nx][ny].getSideByIndex(sideIndex);
            if (adjacentSide.getBlackLine() != null &&
                    adjacentSide.getBlackLine().getCurrentSide() == currentSide) {
                blackLine.moveTo(currentSide.getConnectedSide().getNext());
                return true;
            }
        }
        return false;
    }

    /**
     * Getter de forms.
     */
    public Form[][] getForms() {
        return forms;
    }
}