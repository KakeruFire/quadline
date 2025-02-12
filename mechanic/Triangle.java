package mechanic;
public class Triangle extends Form {
    // Constructeur
    public Triangle(boolean reverse) {
        super(3,reverse); // Un triangle a 3 côtés
    }

    // Implémentation de rotate pour un triangle
    @Override
    public void rotate() {
        System.out.println("Rotation d'un triangle de 120 degrés.");
    }
}