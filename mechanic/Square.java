package mechanic;
public class Square extends Form {
    // Constructeur
    public Square() {
        super(4);
    }

    // Implémentation methode rotate du carre
    @Override
    public void rotate() {
        System.out.println("Rotation d'un carré de 90 degrés.");
    }
}