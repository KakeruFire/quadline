package mechanic;

public class Side {
    private final int label; // utilisé ici comme index
    private Side next;       // pointeur vers le coté suivant de la même forme
    private SideType type;   // NORMAL ou TELEPORTER (Bientot GOAL)
    private Side connectedSide; // Lien vers un autre côté (pour connexion ou téléportation)
    private BlackLine blackLine; // la BlackLine présente sur ce côté, s'il y en a une
    private EndLine endLine; // La EndLine présente sur ce côté, s'il y en a une
    private final Form parentForm; // ref à la forme propriétaire

    public Side(int label, Form parentForm) {
        this.label = label;
        this.parentForm = parentForm;
        this.type = SideType.NORMAL;
        this.connectedSide = null;
        this.blackLine = null;
        this.next = null;
        this.endLine = null;
    }

    // Accesseurs
    public int getLabel() { return label; }
    public Side getNext() { return next; }
    public void setNext(Side next) { this.next = next; }
    public SideType getType() { return type; }
    public void setType(SideType type) { this.type = type; }
    public Side getConnectedSide() { return connectedSide; }
    public void setConnectedSide(Side connectedSide) { this.connectedSide = connectedSide; }
    public BlackLine getBlackLine() { return blackLine; }
    public void setBlackLine(BlackLine blackLine) { this.blackLine = blackLine; }
    public EndLine getEndLine() { return endLine; }
    public void setEndLine(EndLine endLine) { this.endLine = endLine; }
    public Form getParentForm() { return parentForm; }
}
