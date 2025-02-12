public class QuadLine {
    private MenuView menu;

    public QuadLine(MenuView menu){
        this.menu = menu;
    }
    
    public static void main(String[] args) {
        MenuView menu = new MenuView();
        new QuadLine(menu);
        menu.setVisible(true);
    }

}
