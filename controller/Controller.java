package controller;

import java.awt.*;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JPanel;
import model.*;
import view.GridView;
import view.MenuView;
import ressources.Sound.*;

public class Controller {
    private MenuView menu;
    private GridView view;
    private GridModel model;
    private LevelManager levelManager;
    private Level currentLevel;

    JPanel[][] panels;

    public Controller() {

        this.levelManager = new LevelManager(1, this);
        this.currentLevel = levelManager.getLevel();
        this.view = levelManager.getGrid();
        this.menu = new MenuView(view, this);
        this.model = new GridModel(view.getRows(), view.getCols());

        this.panels = view.getPanels();
        initController();
        initSound();
        menu.setVisible(true);
    }

    private void initController() {
        menu.getMenuCard().addActionListener(e -> {
            menu.getCardLayout().show(menu.getMainPanel(), "Menu");
        });

        menu.getLevelsCard().addActionListener(e -> {
            menu.getCardLayout().show(menu.getMainPanel(), "Niveaux");
            menu.getMenuCard().setBackground(new Color(237, 27, 120));
            menu.getLevelsCard().setBackground(new Color(237, 27, 120));
        });

        menu.getGameCard().addActionListener(e -> {
            menu.getCardLayout().show(menu.getMainPanel(), "Jeu");
        });
    }

    public void initSound() {
        String folder = "ressources\\Sound\\res\\";
        Sound sound1 = new Sound(folder + "backtheme.wav");
        Sound sound2 = new Sound(folder + "level_entry.wav");
        sound2.setNext(sound1);
        sound1.setNext(sound2);
        sound2.play();
    }

    public void levelClicked(JButton button) { // Permet d'initier le niveau choisit
        Object choosenLevel = button.getClientProperty("level");
        int levelIndex = (int) choosenLevel;

        this.levelManager.loadLevel(levelIndex);
        // levelManager.levelChoice((int) choosenLevel);
        this.currentLevel = levelManager.getLevel(); // Actualise le niveau actuel
        this.view = levelManager.getGrid();
        this.model = new GridModel(view.getRows(), view.getCols());

        this.panels = view.getPanels();
        menu.setGamePanel(view);
        menu.getCardLayout().show(menu.getMainPanel(), "Jeu");
    }

    public void initPanel(Map<JPanel, int[]> panelPositions, JPanel panel) {
        int[] position = panelPositions.get(panel);
        for (BlackLine blackLine : currentLevel.getBlackLines()) {
            switch (model.onSquareClick(position[0], position[1], blackLine)) { // Met à jour la vue si les conditions
                                                                                // dans onSquareClick sont respectés
                case 0:
                    break;
                case 1:
                    blackLine.moveToNext();
                    view.updateBorders();
                    break;
                case 2:
                    view.setHasStarted(true);
                    view.updateBorders();
                    break;
                default:
                    break;

            }
        }
    }

    public GridView getView() {
        return view;
    }

    public List<BlackLine> getBlackLines() {
        return currentLevel.getBlackLines();
    }

    public List<EndLine> getEndLines() {
        return currentLevel.getEndLines();
    }

    public void setCurrentLevel(Level currentLevel) {
        this.currentLevel = currentLevel;
    }

    public Level getCurrentLevel() {
        return currentLevel;
    }

    public GridModel getModel() {
        return model;
    }
}