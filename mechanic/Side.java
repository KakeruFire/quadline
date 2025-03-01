package mechanic;
public class Side {
    private final String id; // Identifiant du côté
    private Form connectedForm; // Forme connectée à ce côté
    private int connectedSideIndex; // Index du côté de la forme connectée

    // Constructeur
    public Side(String id) {
        this.id = id;
        this.connectedForm = null;
        this.connectedSideIndex = -1; // -1 signifie non connecté
    }

    // Getters et Setters
    public String getId() {
        return id;
    }

    public Form getConnectedForm() {
        return connectedForm;
    }

    public void setConnectedForm(Form connectedForm) {
        this.connectedForm = connectedForm;
    }

    public int getConnectedSideIndex() {
        return connectedSideIndex;
    }

    public void setConnectedSideIndex(int connectedSideIndex) {
        this.connectedSideIndex = connectedSideIndex;
    }

    // Méthode pour vérifier si le côté est connecté
    public boolean isConnected() {
        return connectedForm != null && connectedSideIndex != -1;
    }
}