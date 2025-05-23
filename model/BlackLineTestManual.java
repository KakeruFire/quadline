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
        level.addSquare(2, 1, squareB); // PushSquare au milieu gauche
        level.addSquare(2, 2, pushSquare); // Square B au milieu droit
        level.addSquare(2, 3, squareC); // Square C à l'extrême droite

        // Création de la BlackLine
        BlackLine blackLine = new BlackLine(squareA.getSideByIndex(1)); // BlackLine sur le côté DROIT de Square A
        squareA.getSideByIndex(1).setBlackLine(blackLine);
        level.addBlackLine(blackLine); // Ajouter la BlackLine au niveau

        EndLine endLine7 = new EndLine(squareA.getSideByIndex(3)); // left
        squareA.getSideByIndex(3).setEndLine(endLine7);
        level.addEndLine(endLine7);

        BacktrackingCheck.runBacktrackingCheck(level.getBlackLines());
        System.out.println("=== Test de déplacement de la BlackLine ===");

        // Test 1 : Déplacement au sein du même Square
        System.out.println("Test 1 : Déplacement au sein du même Square...");
        System.out.println(
                "BlackLine est maintenant sur le côté " + blackLine.getCurrentSide().getLabel() + " du Square A");
        for (int i = 0; i <= 3; i++) {
            blackLine.moveToNext(); // Déplace la BlackLine sur le côté suivant
            System.out.println(
                    "BlackLine est maintenant sur le côté " + blackLine.getCurrentSide().getLabel() + " du Square A");
        }

        // Test 2 : Déplacement entre 2 Squares adjacents
        System.out.println("\nTest 2 : Déplacement entre 2 Squares adjacents");
        blackLine.moveToConnectedNext();
        System.out.println(
                "BlackLine est maintenant sur le côté " + blackLine.getCurrentSide().getLabel() + " du Square B");
        for (int i = 0; i <= 3; i++) {
            blackLine.moveToNext(); // Déplace la BlackLine sur le côté suivant
            System.out.println(
                    "BlackLine est maintenant sur le côté " + blackLine.getCurrentSide().getLabel() + " du Square B");
        }

        // Test 3 : Activation du Push
        System.out.println("\nTest 3 : Activation du Push...");
        pushSquare.activatePush(level, 2, 2); // Active le push
        System.out.println("BlackLine est maintenant sur le côté " + blackLine.getCurrentSide().getLabel() + " du "
                + blackLine.getCurrentSide().getParentForm().getClass().getSimpleName());

        System.out.println("=== Fin du test ===");
    }
}