package model;

/**
 * Représente une ligne de fin (garage) qui doit être atteinte par une BlackLine.
 */
public class EndLine {
    private Side side;

    /**
     * Crée une ligne de fin associée à un côté donné.
     *
     * @param endSide Le côté cible de fin.
     */
    public EndLine(Side endSide) {
        this.side = endSide;
        endSide.setEndLine(this);
    }

    /**
     * Setter de side.
     */
    public void setSide(Side side) {
        this.side = side;
    }

    /**
     * Getter de side.
     */
    public Side getSide() {
        return side;
    }
}