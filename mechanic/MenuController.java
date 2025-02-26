package mechanic;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class MenuController {
    private MenuView menu;

    public MenuController(MenuView menu){
        this.menu = menu;
        initController();
    }

    private void initController() {
        menu.getMenuButton().addActionListener(e -> {
                menu.getCardLayout().show(menu.getMainPanel(),"Menu");
        });

        menu.getLevelsButton().addActionListener(e -> {
            menu.getCardLayout().show(menu.getMainPanel(),"Niveaux");
            menu.getMenuButton().setBackground(new Color(237,27,120));
            menu.getLevelsButton().setBackground(new Color(237,27,120));
        });

        menu.getGameButton().addActionListener(e -> {
            menu.getCardLayout().show(menu.getMainPanel(), "Jeu");
        });
    }
    
    public static void main(String[] args) {
        MenuView menu = new MenuView();
        new MenuController(menu);
        menu.setVisible(true);
    }
}
