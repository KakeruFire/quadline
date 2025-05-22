package model;

/**
 * Représente un côté d’une forme. Un côté peut être connecté à un autre côté,
 * contenir une BlackLine, ou être la cible d’un EndLine.
 */
public class Side {
    private final int label;
    private Side next;
    private Side connectedSide;
    private BlackLine blackLine;
    private EndLine endLine;
    private final Form parentForm;

    /**
     * Crée un côté avec un label donné, appartenant à une forme.
     *
     * @param label       index du côté
     * @param parentForm  forme parente
     */
    public Side(int label, Form parentForm) {
        this.label = label;
        this.parentForm = parentForm;
        this.connectedSide = null;
        this.blackLine = null;
        this.next = null;
        this.endLine = null;
    }

    // * Getters et Setters

    /**
     * Getter de label.
     */
    public int getLabel() {
        return label;
    }

    /**
     * Getter de next.
     */
    public Side getNext() {
        return next;
    }

    /**
     * Getter de connectedSide.
     */
    public Side getConnectedSide() {
        return connectedSide;
    }

    /**
     * Getter de blackLine.
     */
    public BlackLine getBlackLine() {
        return blackLine;
    }

    /**
     * Getter de endLine.
     */
    public EndLine getEndLine() {
        return endLine;
    }

    /**
     * Getter de parentForm.
     */
    public Form getParentForm() {
        return parentForm;
    }

    /**
     * Setter de next.
     */
    public void setNext(Side next) {
        this.next = next;
    }

    /**
     * Setter de connectedSide.
     */
    public void setConnectedSide(Side connectedSide) {
        this.connectedSide = connectedSide;
    }

    /**
     * Setter de blackLine.
     */
    public void setBlackLine(BlackLine blackLine) {
        this.blackLine = blackLine;
    }

    /**
     * Setter de endLine.
     */
    public void setEndLine(EndLine endLine) {
        this.endLine = endLine;
    }

    // Méthode spécial pour teleporter
    public void onBlackLineEnter(BlackLine blackLine) {
    }
}