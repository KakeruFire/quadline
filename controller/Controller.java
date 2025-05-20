package controller;

import java.awt.*;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JPanel;
import model.*;
import ressources.Sound.*;
import view.GridView;
import view.MenuView;;

public class Controller {
    private MenuView menu;
    private GridView view;
    private GridModel model;
    private LevelManager levelManager;
    private Level currentLevel;
    private String folder = "ressources\\Sound\\res\\";
    JPanel[][] panels;
    private boolean isMuted = false;
    private Sound backgroundMusic;

    public Controller(){
        
        this.levelManager = new LevelManager(2,this);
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
            Sound sound0 = new Sound(folder + "level_entry.wav");
            sound0.play();
        });

        menu.getLevelsCard().addActionListener(e -> {
            menu.getCardLayout().show(menu.getMainPanel(), "Niveaux");
            menu.getMenuCard().setBackground(new Color(237, 27, 120));
            menu.getLevelsCard().setBackground(new Color(237, 27, 120));
            Sound sound0 = new Sound(folder + "level_entry.wav");
            sound0.play();
        });

        menu.getGameCard().addActionListener(e -> {
            menu.getCardLayout().show(menu.getMainPanel(), "Jeu");
            Sound sound0 = new Sound(folder + "level_entry.wav");
            sound0.play();
        });
        menu.getMuteButton().addActionListener(e -> {
            isMuted = !isMuted;
            menu.getMuteButton().setText(isMuted ? "Unmute" : "Mute");

            if (backgroundMusic != null) {
                if (isMuted) {
                    System.out.println("Musique muette.");
                    backgroundMusic.setVolume(0f);  // silence mais clip continue
                } else {
                    System.out.println("Musique activée.");
                    backgroundMusic.setVolume(1f);  // volume max
                    if (!backgroundMusic.isIsPlaying()) {
                        backgroundMusic.play();
                    }
                }
            }
        });
    }

    public void initSound() {
        Sound sound1 = new Sound(folder + "backtheme.wav");
        Sound sound2 = new Sound(folder + "back1.wav");
        Sound sound3 = new Sound(folder + "back2.wav");
        sound2.setNext(sound1);
        sound1.setNext(sound3);
        sound3.setNext(sound2);
        backgroundMusic = sound2 ;
        if (!isMuted && !backgroundMusic.isIsPlaying()) {
            backgroundMusic.play();
        }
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