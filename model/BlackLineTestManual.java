package model;

public class BlackLineTestManual {
    public static void main(String[] args) {
        Level level = new Level(5, 5); // Crée un niveau 5x5

        // Création des Squares
        PushSquare pushSquare = new PushSquare(false, Direction.LEFT); // Square qui pousse à gauche
        Square squareA = new Square(false); // Carré normal
        Square squareB = new Square(false);
        Square squareC = new Square(false);

        // Ajout des Squares au niveau
        level.addSquare(2, 0, squareA); // Square A à gauche
        level.addSquare(2, 1, pushSquare); // PushSquare au milieu
        level.addSquare(2, 2, squareB); // Square B à droite
        level.addSquare(2, 3, squareC); // Square C à l'extrême droite

        // Création de la BlackLine
        BlackLine blackLine = new BlackLine(squareA.getSideByIndex(1)); // BlackLine sur le côté haut de Square A
        squareA.getSideByIndex(1).setBlackLine(blackLine);
        level.addBlackLine(blackLine); // Ajouter la BlackLine au niveau

        System.out.println("=== Test de déplacement de la BlackLine ===");

        // Test 1 : Déplacement au sein du même Square
        System.out.println("Déplacement au sein du même Square...");
        for (int i = 0; i <= 3; i++) {
            blackLine.moveToNext(); // Déplace la BlackLine sur le côté suivant
            System.out.println("BlackLine est maintenant sur le côté " + blackLine.getCurrentSide().getLabel() + " du Square A");
        }

        // Test 2 : Activation du Push
        System.out.println("Activation du Push...");
        pushSquare.activatePush(level, 2, 1); // Active le push
        System.out.println("BlackLine est maintenant sur le côté " + blackLine.getCurrentSide().getLabel() + " du " + blackLine.getCurrentSide().getParentForm().getClass().getSimpleName());

        System.out.println("=== Fin du test ===");
    }
}