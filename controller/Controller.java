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

    public Controller(int rows, int cols){
        this.rows = 7;
        this.cols = 10;
        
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

        // Associe une action à l'actionnement d'un Square ( ici le JButton )
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int row = i;
                int col = j;
                buttons[row][col].addActionListener(e -> {
                    System.out.println("Coordonnées du Square: (" + row + ", " + col + ")");
                    model.onSquareClick(row,col); 
                    blackLine.moveToNext();
                    view.updateBorders();
                });
            }
        }

    }
    
    public static void main(String[] args) {
        new Controller(7,10);
    }
}
