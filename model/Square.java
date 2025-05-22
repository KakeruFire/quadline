package model;

/**
 * Représente une forme carrée standard composée de 4 côtés.
 */
public class Square extends Form {

    /**
     * Crée un carré avec un ordre de côtés normal ou inversé.
     *
     * @param reverse si l'ordre des côtés est inversé
     */
    public Square(boolean reverse) {
        super(4, reverse);
    }
}