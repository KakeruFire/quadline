public class QuadLine {
    private JeuView view;

    public QuadLine(JeuView view){
        this.view = view;
    }

    public static void main(String[] args) {
        JeuView view = new JeuView();
        new QuadLine(view);
        view.setVisible(true);
    }

}
