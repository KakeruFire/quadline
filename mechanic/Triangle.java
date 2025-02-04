package mechanic;
public class Triangle extends Form {
    // Constructeur
    public Triangle() {
        super(3); // Un triangle a 3 côtés
    }

    // Implémentation de rotate pour un triangle
    @Override
    public void rotate() {
        System.out.println("Rotation d'un triangle de 120 degrés.");
    }
}