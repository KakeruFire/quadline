package model;

public class Side {
    private final int label;
    private Side next;
    private Side connectedSide;
    private BlackLine blackLine;
    private EndLine endLine;
    private final Form parentForm;

    public Side(int label, Form parentForm) {
        this.label = label;
        this.parentForm = parentForm;
        this.connectedSide = null;
        this.blackLine = null;
        this.next = null;
        this.endLine = null;
    }

    public int getLabel() {
        return label;
    }

    public Side getNext() {
        return next;
    }

    public void setNext(Side next) {
        this.next = next;
    }

    public Side getConnectedSide() {
        return connectedSide;
    }

    public void setConnectedSide(Side connectedSide) {
        this.connectedSide = connectedSide;
    }

    public BlackLine getBlackLine() {
        return blackLine;
    }

    public void setBlackLine(BlackLine blackLine) {
        this.blackLine = blackLine;
    }

    public EndLine getEndLine() {
        return endLine;
    }

    public void setEndLine(EndLine endLine) {
        this.endLine = endLine;
    }

    public Form getParentForm() {
        return parentForm;
    }

    // Méthode spécial pour teleporter
    public void onBlackLineEnter(BlackLine blackLine) {
    }
}