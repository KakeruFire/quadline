package model;

/**
 * Représente une ligne rouge qui se déplace sur les côtés des formes.
 * Elle suit un chemin défini par les connexions entre les côtés (Side).
 */
public class BlackLine {
    private Side currentSide;

    /**
     * Crée une BlackLine sur un côté de départ.
     *
     * @param startingSide Le côté de départ de la ligne rouge.
     */
    public BlackLine(Side startingSide) {
        this.currentSide = startingSide;
        startingSide.setBlackLine(this);
    }

    /**
     * Déplace la BlackLine vers un nouveau côté.
     *
     * @param newSide Le nouveau côté cible.
     */
    public void moveTo(Side newSide) {
        if (this.currentSide != null) {
            this.currentSide.setBlackLine(null); // Retire la BlackLine du côté actuel
        }
        if (newSide != null) {
            this.currentSide = newSide;
            newSide.setBlackLine(this); // Place la BlackLine sur le nouveau côté
            newSide.onBlackLineEnter(this);
        } else {
            this.currentSide = null; // Si newSide est null, la BlackLine n'est plus sur aucun côté
        }
    }

    /**
     * Déplace la BlackLine vers le côté suivant, si disponible.
     */
    public void moveToNext() {
        if (currentSide.getNext() != null) {
            moveTo(currentSide.getNext());
        }
    }

    /**
     * Déplace la BlackLine vers le côté connecté, puis vers le suivant.
     * Utile pour passer d'une forme à une autre.
     */
    public void moveToConnectedNext() {
        if (currentSide.getConnectedSide() != null) {
            moveTo(currentSide.getConnectedSide().getNext());
        } else {
            System.out.println("Pas de side connecté");
        }
    }

    /**
     * Getter de currentSide.
     */
    public Side getCurrentSide() {
        return currentSide;
    }

    /*
     * public java.util.List<Side> getPossibleNextSides() {
     * java.util.List<Side> nextSides = new java.util.ArrayList<>();
     * if (currentSide != null) {
     * nextSides.add(currentSide.getNext());
     * if (currentSide.getConnectedSide() != null &&
     * currentSide.getType() != SideType.TELEPORTER) {
     * nextSides.add(currentSide.getConnectedSide().getNext());
     * }
     * }
     * return nextSides;
     * }
     */
}
