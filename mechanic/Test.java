package mechanic;

public class Test {
    public static void main(String[] args) {
        Square square = new Square(false);

        Triangle triangle = new Triangle(true);

        square.connectSide(1, triangle, 2); //A Ne Pas Oublie !! sideIndex:1 désigne le côté 2 et otherSideIndex:2 désigne le coté 3 !!!

        // créationde la ligne noir sur le côté 0 du carré
        BlackLine blackLine = new BlackLine(square.getSideList().get(0));
        blackLine.displayPosition();

        blackLine.moveToNext();
        blackLine.displayPosition();

        // On déplace la ligne noir sur le côté connecté (celui du triangle)
        blackLine.moveToConnected();
        blackLine.displayPosition();

        // on déplace la ligne noir vers le next du triangle sans oublier que la valeur doit passer de 3 à 2 car sens inversé
        blackLine.moveToNext();
        blackLine.displayPosition();
    }
}