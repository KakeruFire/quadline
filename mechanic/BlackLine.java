package mechanic;

public class BlackLine {
    private boolean isConnected; // verifie si c entre 2 carre

    public BlackLine() {
        this.isConnected = false;
    }

    public boolean isConnected() {
        return isConnected;
    }

    public void connect() {
        this.isConnected = true;
    }

    public void disconnect() {
        this.isConnected = false;
    }
}
