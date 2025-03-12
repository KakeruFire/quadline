package mechanic;

public class BlackLine {
    private Side currentSide;

    public BlackLine(Side startingSide) {
        this.currentSide = startingSide;
        startingSide.setBlackLine(this);
    }

    public void moveTo(Side newSide) {
        if (this.currentSide != null) {
            this.currentSide.setBlackLine(null); // Retire la BlackLine du côté actuel
        }
        if (newSide != null) {
            this.currentSide = newSide;
            newSide.setBlackLine(this); // Place la BlackLine sur le nouveau côté
        } else {
            this.currentSide = null; // Si newSide est null, la BlackLine n'est plus sur aucun côté
        }
    }

    public void handleTeleport() {
        if (currentSide.getType() == SideType.TELEPORTER && currentSide.getConnectedSide() != null) {
            moveTo(currentSide.getConnectedSide().getNext());
        }
    }

    public void moveToNext() {
        if (currentSide.getNext() != null) {
            moveTo(currentSide.getNext());
        }
    }

    public void moveToConnectedNext() {
        if (currentSide.getConnectedSide() != null) {
            moveTo(currentSide.getConnectedSide().getNext());
        }
        else{ System.out.println ("Pas de side connecté");}
    }

    public java.util.List<Side> getPossibleNextSides() {
        java.util.List<Side> nextSides = new java.util.ArrayList<>();
        if (currentSide != null) {
            nextSides.add(currentSide.getNext());
            if (currentSide.getConnectedSide() != null &&
                currentSide.getType() != SideType.TELEPORTER) {
                nextSides.add(currentSide.getConnectedSide().getNext());
            }
        }
        return nextSides;
    }

    public Side getCurrentSide() {
        return currentSide;
    }
}
