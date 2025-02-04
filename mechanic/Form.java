package mechanic;
import java.util.ArrayList;
import java.util.List;

public abstract class Form {
    protected int sides; // nombre coté de forme
    protected List<Side> sideList; // liste des côtés de la forme

    public Form(int sides) {
        this.sides = sides;
        this.sideList = new ArrayList<>();
        for (int i = 0; i < sides; i++) {
            sideList.add(new Side("Side_" + (i + 1)));
        }
    }

    // Getter de la liste des côtés
    public List<Side> getSideList() {
        return sideList;
    }

    // méthode permet de relier un côté à un autre (d'une autre forme)
    public void connectSide(int sideIndex, Form otherForm, int otherSideIndex) {
        if (sideIndex >= 0 && sideIndex < sides && otherSideIndex >= 0 && otherSideIndex < otherForm.getSides()) {
            Side thisSide = this.sideList.get(sideIndex);
            Side otherSide = otherForm.getSideList().get(otherSideIndex);

            // Connecte le côté à l'autre forme et vise-versa
            thisSide.setConnectedForm(otherForm);
            thisSide.setConnectedSideIndex(otherSideIndex);

            otherSide.setConnectedForm(this);
            otherSide.setConnectedSideIndex(sideIndex);
        } else {
            System.out.println("Index de côté invalide.");
        }
    }

    // Méthode abstraite pour réaliser la rotation
    public abstract void rotate();

    // Getter du nombre de cotes
    public int getSides() {
        return sides;
    }

    // methode affiche les informations de la forme
    public void displayInfo() {
        System.out.println("Cette forme a " + sides + " côtés.");
        for (Side side : sideList) {
            if (side.isConnected()) {
                System.out.println("Côté " + side.getId() + " connecté au côté " +
                        (side.getConnectedSideIndex() + 1) + " de la forme " +
                        side.getConnectedForm().getClass().getSimpleName());
            } else {
                System.out.println("Côté " + side.getId() + " non connecté.");
            }
        }
    }
}