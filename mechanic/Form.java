package mechanic;

import java.util.ArrayList;
import java.util.List;

public abstract class Form {
    protected int sides; // nombre de côtés de la forme
    protected List<Side> sideList; // liste contenant tous les côtés de la forme
    protected boolean reverse; // direction de rotation (si true alors les next des slides pointent dans le sens inverse d'une montre)

    // constructeur de form
    public Form(int sides, boolean reverse) {
        this.sides = sides;
        this.reverse = reverse;
        this.sideList = new ArrayList<>();

        // creation des cotes
        for (int i = 0; i < sides; i++) {
            sideList.add(new Side(i + 1, false)); // Par défaut, aucun côté n'est un téléporteur
        }

        // Relie les cotéss entre eux
        linkSides();
    }

    // méthode pour relier les cotes entre eux
    private void linkSides() {
        for (int i = 0; i < sides; i++) {
            Side currentSide = sideList.get(i);
            Side nextSide;

            if (reverse) {
                // dans sens inverse d'une montre
                nextSide = sideList.get((i - 1 + sides) % sides);
            } else {
                // sens des aiguilles d'une montre
                nextSide = sideList.get((i + 1) % sides);
            }

            currentSide.setNext(nextSide);
        }
    }

    // methode pour connecter deux téléporteurs (pour l'instant inutiliser)
    public void connectTeleporters(int sideIndex1, Form otherForm, int sideIndex2) { //Vérifie que les cotes existent
        if (sideIndex1 >= 0 && sideIndex1 < sides && sideIndex2 >= 0 && sideIndex2 < otherForm.getSides()) {
            Side thisSide = this.sideList.get(sideIndex1);
            Side otherSide = otherForm.getSideList().get(sideIndex2);

            // verifie que les deux cotes sont teleporteurs
            if (thisSide.isTeleporter() && otherSide.isTeleporter()) {
                thisSide.setConnectedForm(otherForm);
                thisSide.setConnectedSideIndex(otherSide);

                otherSide.setConnectedForm(this);
                otherSide.setConnectedSideIndex(thisSide);
            } else {
                System.out.println("Les deux côtés doivent être des téléporteurs.");
            }
        } else {
            System.out.println("Index de côté invalide.");
        }
    }

    // getter de la list des cote
    public List<Side> getSideList() {
        return sideList;
    }

    // méthode permettant de connecter un coté à un autre (d'une autre forme)
    public void connectSide(int sideIndex, Form otherForm, int otherSideIndex) {
        if (sideIndex >= 0 && sideIndex < sides && otherSideIndex >= 0 && otherSideIndex < otherForm.getSides()) {
            Side thisSide = this.sideList.get(sideIndex);
            Side otherSide = otherForm.getSideList().get(otherSideIndex);

            // connecte le coté à l'autre forme et vise-versa
            thisSide.setConnectedForm(otherForm);
            thisSide.setConnectedSideIndex(otherSide);

            otherSide.setConnectedForm(this);
            otherSide.setConnectedSideIndex(thisSide);
        } else { // Message d'erreur si les index renseigne sont errones
            System.out.println("Index de côté invalide.");
        }
    }

    // methode abstraite pour réaliser la rotation (Pas grand utilite pour l'instant)
    public abstract void rotate();

    // Getter du nombre de côtés
    public int getSides() {
        return sides;
    }

    // méthode pour afficher les informations de la forme
    public void displayInfo() {
        System.out.println("Cette forme a " + sides + " côtés.");
        for (Side side : sideList) {
            if (side.isConnected()) {
                System.out.println("Côté " + side.getId() + " connecté au côté " +
                        side.getout().getId() + " de la forme " +
                        side.getConnectedForm().getClass().getSimpleName());
            } else {
                System.out.println("Côté " + side.getId() + " non connecté.");
            }
        }
    }
}