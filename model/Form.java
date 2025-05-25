package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente une forme géométrique composée de plusieurs côtés (Side).
 * Chaque côté peut être connecté à un autre, y compris via des téléporteurs.
 */
public abstract class Form {
    protected List<Side> sideList;
    protected boolean reverse;

    /**
     * Initialise une forme avec un nombre donné de côtés.
     *
     * @param numberOfSides Nombre de côtés à créer.
     * @param reverse True pour les lier en sens inverse, false sinon.
     */
    public Form(int numberOfSides, boolean reverse) {
        this.reverse = reverse;
        this.sideList = new ArrayList<>();

        for (int i = 0; i < numberOfSides; i++) {
            sideList.add(new Side(i, this));
        }
        linkSides();
    }

    /**
     * Relie les côtés entre eux selon leur rotation.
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
     * Connecte deux côtés de formes différentes en tant que téléporteurs.
     * 
     * @param sideIndex1 Index du côté de cette forme.
     * @param otherForm Forme cible.
     * @param sideIndex2 Index du côté dans la forme cible.
     */
    public void connectTeleporters(int sideIndex1, Form otherForm, int sideIndex2) {
        if (validateIndexes(sideIndex1, otherForm, sideIndex2)) {
            TeleporterSide thisSide = new TeleporterSide(sideIndex1, this);
            TeleporterSide otherSide = new TeleporterSide(sideIndex2, otherForm);

            replaceSide(sideIndex1, thisSide);
            otherForm.replaceSide(sideIndex2, otherSide);

            thisSide.setConnectedSide(otherSide);
            otherSide.setConnectedSide(thisSide);
        } else {
            throw new IllegalArgumentException("l'index du cote est invalide pour le téléporteur");
        }
    }

    /**
     * Connecte deux côtés entre eux (non téléporteur).
     * 
     * @param sideIndex Index du côté de cette forme.
     * @param otherForm Forme cible.
     * @param otherSideIndex Index du côté cible.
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

    /**
     * Remplace un côté par un nouveau (utilisé pour insérer un téléporteur).
     *
     * @param index Index du côté à remplacer.
     * @param newSide Nouveau côté à insérer.
     */
    protected void replaceSide(int index, Side newSide) {
        Side oldSide = sideList.get(index);
        newSide.setNext(oldSide.getNext());
        newSide.setConnectedSide(oldSide.getConnectedSide());
        sideList.set(index, newSide);
    }

    /**
     * Vérifie que les index fournis sont valides dans les deux formes.
     * 
     * @param sideIndex Index du côté de cette forme.
     * @param otherForm Forme cible.
     * @param otherSideIndex Index du côté cible.
     */
    private boolean validateIndexes(int sideIndex1, Form otherForm, int sideIndex2) {
        return sideIndex1 >= 0 && sideIndex1 < sideList.size() &&
                sideIndex2 >= 0 && sideIndex2 < otherForm.getNumSides();
    }

    /**
     * Affiche les infos de la forme.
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

    // * Getter 

    /**
     * Getter de sideList.
     */
    public List<Side> getSideList() {
        return sideList;
    }

    /**
     * Getter de la taille de sideList (nombre de side).
     */
    public int getNumSides() {
        return sideList.size();
    }

    /**
     * Getter du side avec son indice.
     */
    public Side getSideByIndex(int index) {
        if (index >= 0 && index < sideList.size()) {
            return sideList.get(index);
        }
        throw new IllegalArgumentException("Index de côté invalide : " + index);
    }

    /**
     * Getter de l'indice du side.
     */
    public int getSideIndex(Side side) {
        return sideList.indexOf(side);
    }
    public void activatePush(Level level, int row, int col) {}
}
