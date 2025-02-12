package mechanic;

public class BlackLine {
    private Side currentSide; // Côté actuel de la ligne noire

    // constructeur de blacline
    public BlackLine(Side startingSide) {
        this.currentSide = startingSide;
    }

    // méthode qui déplace la ligne noir sur le côté suivant
    public void moveToNext() {
        if (currentSide.getNext() != null) {
            currentSide = currentSide.getNext();
            System.out.println("La ligne noire s'est déplacée vers le côté : " + currentSide.getId());
            handleTeleporter(); // vérifie toujours que le nouveau côté n'est pas un téléporteur
        } else {
            System.out.println("le déplacement est impossible car : aucun côté suivant.");
        }
    }

    // méthode qui déplace la ligne noir sur le côté connecté
    public void moveToConnected() {
        if (currentSide.isConnected()) {
            Side connectedSide = currentSide.getout();
            if (connectedSide != null) {
                currentSide = connectedSide;
                System.out.println("La ligne noire s'est déplacée vers le côté connecté : " + currentSide.getId());
                handleTeleporter(); // vérifie toujours que le nouveau côté n'est pas un téléporteur
            } else {
                System.out.println("le déplacement est impossible car : aucun côté connecté.");
            }
        } else {
            System.out.println("le déplacement est impossible car : ce côté n'est pas connecté.");
        }
    }

    // méthode qui permet de gérer les téléporteurs
    private void handleTeleporter() {
        if (currentSide.isTeleporter() && currentSide.isConnected()) {
            Side teleporterSide = currentSide.getout();
            if (teleporterSide != null) {
                currentSide = teleporterSide;
                System.out.println("la ligne noire a été téléporté vers : " + currentSide.getId());
            }
        }
    }

    // getter pour le coté où se trouve la ligne
    public Side getCurrentSide() {
        return currentSide;
    }

    // permet d'afficher la position de la ligne noir
    public void displayPosition() {
        System.out.println("Ligne noire se trouve actuellement sur : " + currentSide.getId());
    }
}