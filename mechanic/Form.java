package mechanic;

import java.util.ArrayList;
import java.util.List;

public abstract class Form {
    protected List<Side> sideList;
    protected boolean reverse;

    public Form(int numberOfSides, boolean reverse) {
        this.reverse = reverse;
        this.sideList = new ArrayList<>();

        for (int i = 0; i < numberOfSides; i++) {
            sideList.add(new Side(i, this));
        }
        linkSides();
    }

    /**
     * chaine les cotes entre eux selon leur rotation.
     */
    private void linkSides() {
        int size = sideList.size();
        for (int i = 0; i < size; i++) {
            Side currentSide = sideList.get(i);
            Side nextSide = reverse ? sideList.get((i - 1 + size) % size)
                                    : sideList.get((i + 1) % size);
            currentSide.setNext(nextSide);
        }
    }

    /**
     * connecte deux cote de formes différentes en tant que téléporteurs.
     */
    public void connectTeleporters(int sideIndex1, Form otherForm, int sideIndex2) {
        if (validateIndexes(sideIndex1, otherForm, sideIndex2)) {
            TeleporterSide thisSide = new TeleporterSide(sideIndex1, this);
            TeleporterSide otherSide = new TeleporterSide(sideIndex2, otherForm);
            
            replaceSide(sideIndex1, thisSide);
            otherForm.replaceSide(sideIndex2, otherSide);
            
            thisSide.setConnectedSide(otherSide);
            otherSide.setConnectedSide(thisSide);
        }
        else{
            throw new IllegalArgumentException("l'index du cote est invalide pour le téléporteur");
        }
    }

    /**
     * conencte deux cotés entre eux (non téléporteur)
     */
    public void connectSide(int sideIndex, Form otherForm, int otherSideIndex) {
        if (sideIndex >= 0 && sideIndex < sideList.size() &&
            otherSideIndex >= 0 && otherSideIndex < otherForm.getNumSides()) {

            Side thisSide = sideList.get(sideIndex);
            Side otherSide = otherForm.getSideList().get(otherSideIndex);
            thisSide.setConnectedSide(otherSide);
            otherSide.setConnectedSide(thisSide);
        } else {
            throw new IllegalArgumentException("Index de côté invalide pour la connexion.");
        }
    }

    public void changeSideToGoal(int sideIndex) {
        if (sideIndex >= 0 && sideIndex < sideList.size()) {
            replaceSide(sideIndex, new GoalSide(sideIndex, this));
        } else {
            throw new IllegalArgumentException("L'index de côté est incorrect : " + sideIndex);
        }
    }

    private void replaceSide(int index, Side newSide) {
        Side oldSide = sideList.get(index);
        newSide.setNext(oldSide.getNext());
        newSide.setConnectedSide(oldSide.getConnectedSide());
        sideList.set(index, newSide);
    }

    public List<Side> getSideList() {
        return sideList;
    }

    public int getNumSides() {
        return sideList.size();
    }

    private boolean validateIndexes(int sideIndex1, Form otherForm, int sideIndex2) {
        return sideIndex1 >= 0 && sideIndex1 < sideList.size() &&
               sideIndex2 >= 0 && sideIndex2 < otherForm.getNumSides();
    }

    public Side getSideByIndex(int index) {
        if (index >= 0 && index < sideList.size()) {
            return sideList.get(index);
        }
        throw new IllegalArgumentException("Index de côté invalide : " + index);
    }

    public int getSideIndex(Side side) {
        return sideList.indexOf(side);
    }

    /**
     * affiche les infos de la forme
     */
    public void displayInfo() {
        System.out.println("Cette forme a " + getNumSides() + " côtés.");
        for (Side side : sideList) {
            if (side.getConnectedSide() != null) {
                System.out.println("Côté " + side.getLabel() + " connecté au côté " +
                        side.getConnectedSide().getLabel() + " de " +
                        side.getConnectedSide().getParentForm().getClass().getSimpleName());
            } else {
                System.out.println("Côté " + side.getLabel() + " non connecté.");
            }
        }
    }
}
