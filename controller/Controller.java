package controller;
import java.awt.*;

import javax.swing.JButton;

import model.BlackLine;
import model.GridModel;
import view.GridView;
import view.MenuView;

public class Controller {
    private MenuView menu;
    private GridView view;
    private GridModel model;
    private BlackLine blackLine;
    
    JButton[][] buttons;
    private int rows, cols;

    public Controller(){
        
        this.view = new GridView(rows, cols);
        this.blackLine = view.getBlackLine();
        this.model = new GridModel(rows, cols, view, blackLine);
        this.menu = new MenuView(view);


        this.buttons = view.getButtons();
        initController();
        initButtonsController();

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
    
    private void initButtonsController() {
        for (int i = 0; i < buttons.length; i++) {
            for (int j = 0; j < buttons[i].length; j++) {
                int row = i;
                int col = j;
                buttons[row][col].addActionListener(e -> handleSquareClick(row, col));
            }
        }
    }

    private void handleSquareClick(int row, int col) {
        System.out.println("Coordonnées du Square: (" + row + ", " + col + ")");
        model.onSquareClick(row, col);
        blackLine.moveToNext();
        view.updateBorders();
    }
    
    public static void main(String[] args) {
        new Controller();
    }
}