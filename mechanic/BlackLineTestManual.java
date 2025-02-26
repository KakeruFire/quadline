package mechanic;

public class BlackLineTestManual {
    public static void main(String[] args) {
        Level level = new Level(); // Crée un niveau 5x5

        // Création des Squares
        PushSquare pushSquare = new PushSquare(false, Direction.RIGHT); //Square crée pour pousser
        Square squareA = new Square(false); // Carré normal (le reverse décide si le sens d'orientation est inversé)
        Square squareB = new Square(false);
        Square teleportSquare = new Square(false);

        // Ajout des squares au niveau
        level.addSquare(2, 2, squareA); // Place les Square r le niveaux avec coordonnées x,y 
        level.addSquare(2, 3, squareB);
        level.addSquare(3, 3, teleportSquare);
        level.addSquare(0, 0, pushSquare); // PushSquare

        // Création de la BlackLine
        BlackLine blackLine = new BlackLine(squareA.getSideByIndex(1)); //Crée un blackline sur le side donné en parametre
        squareA.getSideByIndex(1).setBlackLine(blackLine);

        System.out.println("=== Test de déplacement de la BlackLine ===");

        // Test 1 : Déplacement au sein du même Square
        System.out.println("Déplacement au sein du même Square...");
        for (int i=0; i<=3; i++){
            blackLine.moveToNext(); //Déplace le blackline sur le côté suivant (donc du même carré)
            System.out.println("BlackLine est maintenant sur le côté " + blackLine.getCurrentSide().getLabel() + " du Square A");
        }
        // Test 2 : Passage entre deux Squares connectés
        System.out.println(" Passage de Square A à Square B...");
        blackLine.moveToConnectedNext(); // Déplace le blackline sur le côté connecté (donc d'un autre carré) et directement à son next
        System.out.println(" BlackLine est maintenant sur le Square B, côté " + blackLine.getCurrentSide().getLabel());

        // Test 3 : Téléportation
        System.out.println("Téléportation...");
        blackLine.moveTo(teleportSquare.getSideByIndex(2)); //Déplace le blacline sur n'importe quel side souhaité
        System.out.println("BlackLine a été téléportée sur le Square teleportSquare, côté " + blackLine.getCurrentSide().getLabel());

        // Test 4 : Push Mechanism
        System.out.println("Test du mécanisme de Push...");
        blackLine.moveTo(null); // Sortie de la grille
        if (blackLine.getCurrentSide() == null) {
            pushSquare.activatePush(level, 0, 0); //Active le push de la ligne (contient encore des erreurs FIX BIENTOT)
            System.out.println("BlackLine a été repoussée par le PushSquare et est maintenant sur le côté " + blackLine.getCurrentSide().getLabel());
        }

        System.out.println("=== Fin du test ===");
    }
}
