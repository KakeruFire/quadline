package mechanic;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*;

import model.BlackLine;
import model.EndLine;
import model.Form;
import model.Level;
import model.Side;
import model.Square;

public class Grid extends JPanel {
    private final int rows;
    private final int cols;
    private final JButton[][] buttons;
    private final Form[][] forms;
    private static final int CELL_SIZE = 50;
    private final Map<JButton, int[]> buttonPositions = new HashMap<>();
    private final Level level = new Level();
    private BlackLine blackLine;
    private EndLine endLine;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.buttons = new JButton[rows][cols];
        this.forms = new Form[rows][cols];

        setLayout(new GridLayout(rows, cols));
        initializeButtons();
    }

    private void initializeButtons() {

        // Créé la taille maximal du monde ou on peut placer des cases squares
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
                button.setBackground(Color.WHITE);
                button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                button.setVisible(false);
                button.addActionListener((ActionEvent e) -> { // C'est la fonction qui permet de paramétrer ce que tu
                                                              // veux qu'il se passe lorsque tu clic sur un carré
                                                              // (visible plus tard)
                    int[] position = buttonPositions.get(button);
                    onSquareClick(position[0], position[1]);
                });

                buttons[i][j] = button;
                buttonPositions.put(button, new int[] { i, j });
                add(button);
            }
        }

        // Ici tu places les carrés à la position que tu desires et tu les mets dans la
        // liste
        Map<List<Integer>, Square> squareMap = new HashMap<>();
        for (int x = 1; x <= 4; x++) {
            for (int y = 1; y <= 4; y++) {
                squareMap.put(List.of(x, y), new Square(false));
            }
        }

        // Ajout de la blackline
        Square squareB = squareMap.get(List.of(2, 2)); // ça c'est le carré que tu souhaites selectionner
        blackLine = new BlackLine(squareB.getSideByIndex(2)); // Ici tu récupères le côté (pour une raison 2 c'est le
                                                              // coté gauche)

        level.addBlackLine(blackLine);

        // Ajout de l'endline (Merci Willy)
        Square squareE = squareMap.get(List.of(2, 3));
        endLine = new EndLine(squareE.getSideByIndex(1));

        level.addEndLine(endLine);

        // Là ça rend visible les boutons à la position de la liste avant ligne 34-52
        squareMap.forEach((pos, square) -> {
            level.addSquare(pos.get(0), pos.get(1), square);
            buttons[pos.get(0)][pos.get(1)].setVisible(true);
            forms[pos.get(0)][pos.get(1)] = square;
        });

        updateBorders(); // Raffraichi la page
    }

    private void onSquareClick(int x, int y) {
        if (blackLine == null || blackLine.getCurrentSide() == null || forms[x][y] == null) {
            return;
        }

        Side currentSide = blackLine.getCurrentSide();
        Form currentForm = currentSide.getParentForm();

        //checkVictory();

        if (forms[x][y] == currentForm) { // Partie qui gère quand la blackline est sur le carré que t'as cliqué autour
                                          // du carré
            blackLine.moveToNext();
            updateBorders();
            return;
        }

        // Ajouter un indicateur pour savoir si la BlackLine a été déplacée pour éviter
        // la superposition d'action

        ////////////////////////////////////////////////// TODO: Code à Simplifier plus tard avec des fonctions lisibles si vous avez du temps /////////////////////////////////////////////////////////
        boolean moved = false;

        // Vérification côté superieur du carré
        if (x > 0 && forms[x - 1][y] != null && forms[x - 1][y].getSideByIndex(1) != null) {
            Side side = forms[x - 1][y].getSideByIndex(1);
            if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                moved = true;
            }
        }

        if (moved) {
            //checkVictory();
            updateBorders();
            return;
        }

        // Vérification côté inférieur
        if (x < rows - 1 && forms[x + 1][y] != null && forms[x + 1][y].getSideByIndex(3) != null) {
            Side side = forms[x + 1][y].getSideByIndex(3);
            if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                moved = true;
            }
        }

        if (moved) {
            //checkVictory();
            updateBorders();
            return;
        }

        // Vérification côté gauche
        if (y > 0 && forms[x][y - 1] != null && forms[x][y - 1].getSideByIndex(0) != null) {
            Side side = forms[x][y - 1].getSideByIndex(0);
            if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                moved = true;
            }
        }

        if (moved) {
            //checkVictory();
            updateBorders();
            return;
        }

        // Vérification côté droit
        if (y < cols - 1 && forms[x][y + 1] != null && forms[x][y + 1].getSideByIndex(1) != null) {
            Side side = forms[x][y + 1].getSideByIndex(2);
            if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                moved = true;
            }
        }

        //checkVictory();
        updateBorders();

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    }

    private void checkVictory(){
        if (blackLine.getCurrentSide() == endLine.getSide() || 
        blackLine.getCurrentSide() == endLine.getSide().getNext().getConnectedSide()) {
            JOptionPane.showMessageDialog(this, "BRAVO ! T'AS FINI LE NIVEAU", "Victoire", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void updateBorders() {
        // Ca c'est pour supprimer les anciennes bordures rouges 
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                buttons[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            }
        }

        if (blackLine == null || blackLine.getCurrentSide() == null) {
            return;
        }

        if (endLine == null || endLine.getSide() == null) {
            return;
        }

        Form parentForm = blackLine.getCurrentSide().getParentForm();
        int formX = -1, formY = -1;

        Form parentFormEnd = endLine.getSide().getParentForm();
        int endX = -1, endY = -1;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (forms[i][j] == parentForm) {
                    formX = i;
                    formY = j;
                    break;
                }
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (forms[i][j] == parentFormEnd) {
                    endX = i;
                    endY = j;
                    break;
                }
            }
        }

        if (formX == -1 || formY == -1) {
            return;
        }

        if (endX == -1 || endY == -1){
            return;
        }
        
        if(forms[endX][endY].getSideByIndex(endLine.getSide().getLabel())==
        forms[formX][formY].getSideByIndex(blackLine.getCurrentSide().getLabel())
        &&(forms[formX][formY] == forms[endX][endY]// marche dans le cas ou blackline est sur le meme carré que endline faudra changer
        )){
            checkVictory();
            // mettre un changement d'ecran ou autre
        }

         
        // Affichage de la ligne rouge en fonction d'où est la blackline
        int sideIndex = parentForm.getSideIndex(blackLine.getCurrentSide());
        setBorderColor(buttons[formX][formY], sideIndex, Color.RED);

        int sideEndIndex = parentFormEnd.getSideIndex(endLine.getSide());
        // Affichage de la ligne verte en fonction d'où est la endLine (Merci Willy) :)
        setBorderColor(buttons[endX][endY], sideEndIndex, Color.GREEN);
    }


    /**
     * Méthode qui sert à colorier les arrêtes (BlackLine et EndLine).
     * 
     * @param JButton button (carré)
     * @param int entier indiquant sur quel carré il faut afficher
     * @param color couleur de l'arrête
     */
    // ! Il faut Mettre des conditions partout qui serviront à afficher les 2 arrêtes (par pitié aide moi Willy)
    // ! WILLY A FAIT UNE BETISE IL A TOUT CHANGE. Regarde sur Discord.
    private void setBorderColor(JButton button, int sideIndex, Color color) {
        switch (sideIndex) {
            case 0:
                button.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 5, color));
                break;
            case 1:
                button.setBorder(BorderFactory.createMatteBorder(0, 0, 5, 0, color));
                break;
            case 2: 
                button.setBorder(BorderFactory.createMatteBorder(0, 5, 0, 0, color));
                break;
            case 3:
                button.setBorder(BorderFactory.createMatteBorder(5, 0, 0, 0, color));
                break;
        }
    }
}