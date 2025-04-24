package controller;
import java.awt.*;
import java.util.Map;

import javax.swing.JButton;

import model.GridModel;
import view.GridView;
import view.MenuView;

public class Controller {
    private MenuView menu;
    private GridView view;
    private GridModel model;
    private LevelManager level;
    
    JButton[][] buttons;

    public Controller(){
        
        this.level = new LevelManager(1, this);
        this.view = level.getGrid();
        this.menu = new MenuView(view);


        this.buttons = view.getButtons();
        initController();

        menu.setVisible(true);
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

    public void initButtons(Map<JButton, int[]> buttonPositions, JButton button) {
        int[] position = buttonPositions.get(button);
        model.onSquareClick(position[0], position[1]); 
    }

    public GridView getView(){
        return view;
    }
    
    public static void main(String[] args) {
        new Controller();
    }
}