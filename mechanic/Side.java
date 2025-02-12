package mechanic;

public class Side {
    private int id; // identifiant du côté
    private Side next; // cote suivant (dans le sens des aiguilles d'une montre ou inverse)
    private boolean teleporter; // est ce un teleporter ?
    private Form connectedForm; // A quelle forme est-il connecté
    private Side out; // A quel coté de la forme connectée est-il relié

    // Constructeur
    public Side(int id, boolean teleporter) {
        this.id = id;
        this.teleporter = teleporter;
        this.next = null;
        this.connectedForm = null;
        this.out = null;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public Side getNext() {
        return next;
    }

    public void setNext(Side next) {
        this.next = next;
    }

    public boolean isTeleporter() {
        return teleporter;
    }

    public Form getConnectedForm() {
        return connectedForm;
    }

    public void setConnectedForm(Form connectedForm) {
        this.connectedForm = connectedForm;
    }

    public Side getout() {
        return out;
    }

    public void setConnectedSideIndex(Side newout) {
        this.out = newout;
    }

    // Méthode pour vérifier si le côté est connecté
    public boolean isConnected() {
        return connectedForm != null && out != null;
    }
}