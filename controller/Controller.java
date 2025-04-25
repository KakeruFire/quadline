package controller;
import java.awt.*;
import java.util.Map;
import javax.swing.JButton;
import java.util.List;

import model.*;
import view.GridView;
import view.MenuView;

public class Controller {
    private MenuView menu;
    private GridView view;
    private GridModel model;
    private LevelManager levelManager;
    private Level currentLevel;
    
    JButton[][] buttons;

    public Controller(){
        
        this.levelManager = new LevelManager(1, this);
        this.view = levelManager.getGrid();
        this.model = new GridModel(view.getRows(), view.getCols(), this);
        this.menu = new MenuView(view);
        currentLevel = levelManager.getLevel();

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

    public List<BlackLine> getBlackLines() {
        return currentLevel.getBlackLines();
    }
    
    public static void main(String[] args) {
        new Controller();
    }
}