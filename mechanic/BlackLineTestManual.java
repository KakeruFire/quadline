package mechanic;

public class BlackLineTestManual {
    public static void main(String[] args) {
        Level level = new Level(); // Crée un niveau 5x5

        // Création des Squares
        PushSquare pushSquare = new PushSquare(false, Direction.RIGHT);
        Square squareA = new Square(false);
        Square squareB = new Square(false);
        Square teleportSquare = new Square(false);

        // Ajout des squares au niveau
        level.addSquare(2, 2, squareA);
        level.addSquare(2, 3, squareB);
        level.addSquare(3, 3, teleportSquare);
        level.addSquare(0, 0, pushSquare); // PushSquare de récupération

        // Connexions
        squareA.connectSide(1, squareB, 3); // Connexion droite de A à gauche de B
        squareB.connectTeleporters(0, teleportSquare, 2); // Téléporteur entre B et teleportSquare

        // Création de la BlackLine
        BlackLine blackLine = new BlackLine(squareA.getSideByIndex(1));
        squareA.getSideByIndex(1).setBlackLine(blackLine);

        System.out.println("=== Test de déplacement de la BlackLine ===");

        // ➤ Test 1 : Déplacement au sein du même Square
        System.out.println("🔹 Déplacement au sein du même Square...");
        for (int i=0; i<=3; i++){
            blackLine.moveToNext();
            System.out.println("✅ BlackLine est maintenant sur le côté " + blackLine.getCurrentSide().getLabel() + " du Square A");
        }
        // ➤ Test 2 : Passage entre deux Squares connectés
        System.out.println("🔹 Passage de Square A à Square B...");
        blackLine.moveToConnectedNext();
        System.out.println("✅ BlackLine est maintenant sur le Square B, côté " + blackLine.getCurrentSide().getLabel());

        // ➤ Test 3 : Téléportation
        System.out.println("🔹 Téléportation...");
        blackLine.moveTo(teleportSquare.getSideByIndex(2));
        System.out.println("✅ BlackLine a été téléportée sur le Square teleportSquare, côté " + blackLine.getCurrentSide().getLabel());

        // ➤ Test 4 : Push Mechanism
        System.out.println("🔹 Test du mécanisme de Push...");
        blackLine.moveTo(null); // Sortie de la grille
        if (blackLine.getCurrentSide() == null) {
            pushSquare.activatePush(level, 0, 0);
            System.out.println("✅ BlackLine a été repoussée par le PushSquare et est maintenant sur le côté " + blackLine.getCurrentSide().getLabel());
        }

        System.out.println("=== Fin du test ===");
    }
}
