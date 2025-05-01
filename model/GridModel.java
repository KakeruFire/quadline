package model;

import view.*;
import controller.*;

public class GridModel {
    private final int rows, cols;
    private final Form[][] forms;
    private BlackLine blackLine;
    private GridView view;
    private Controller controller;

    public GridModel(int rows, int cols, Controller controller) {
        this.rows = rows;
        this.cols = cols;
        this.forms = new Form[rows][cols];
        this.controller = controller;
        view = controller.getView();
    }

    public void onSquareClick(int x, int y) {
        if (blackLine == null || blackLine.getCurrentSide() == null || forms[x][y] == null) {
            return;
        }

        Side currentSide = blackLine.getCurrentSide();
        Form currentForm = currentSide.getParentForm();

        if (forms[x][y] == currentForm) {   // Partie qui gere quand la blackline est sur le carré que as cliquer autour du carre
            blackLine.moveToNext();
            view.updateBorders();
            return;
        }


    // Ajouter un indicateur pour savoir si la BlackLine a été déplacée pour éviter la superposition d'action 

    ////////////////////////////////////////////////// TODO: Code à Simplifier plus tard avec des fonction lisible si vous avez du temps /////////////////////////////////////////////////////////
    boolean moved = false;

    // Vérification côté superieur du carré de la blackline
    if (x > 0 && forms[x - 1][y] != null && forms[x - 1][y].getSideByIndex(1) != null) {
        Side side = forms[x - 1][y].getSideByIndex(1);
        if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
            if (forms[x][y].reverse){
                if(!forms[x-1][y].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide().getNext().getNext());
                }
                else{
                    blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide().getNext().getNext());
                }
        }
            else {
                if(!forms[x-1][y].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                }
                else{
                 blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide());
                }
            }
            moved = true;  
        }
    }

    //
    
    if (moved) {
        view.updateBorders();
        return;
    }

    // Vérification côté inférieur du carré de la blackline
    if (x < rows - 1 && forms[x + 1][y] != null && forms[x + 1][y].getSideByIndex(3) != null) {
        Side side = forms[x + 1][y].getSideByIndex(3);
        if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
            if (forms[x][y].reverse){
                if(!forms[x+1][y].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide().getNext().getNext());
                }
                else{
                    blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide().getNext().getNext());
                }
        }
            else {
                if(!forms[x+1][y].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                }
                else{
                 blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide());
                }
            }
            moved = true;  
        }
    }

    if (moved) {
        view.updateBorders();
        return;
    }

    // Vérification côté gauche
    if (y > 0 && forms[x][y - 1] != null && forms[x][y - 1].getSideByIndex(0) != null) {
        Side side = forms[x][y - 1].getSideByIndex(0);
        if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
            if (forms[x][y].reverse){
                if(!forms[x][y-1].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide().getNext().getNext());
                }
                else{
                    blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide().getNext().getNext());
                }
        }
            else {
                if(!forms[x][y-1].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                }
                else{
                 blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide());
                }
            }
            moved = true;  
        }
    }

    if (moved) {
        view.updateBorders();
        return;
    }

    // Vérification côté droit
    if (y < cols - 1 && forms[x][y + 1] != null && forms[x][y + 1].getSideByIndex(1) != null) {
        Side side = forms[x][y + 1].getSideByIndex(2);
        if (side.getBlackLine() != null && side.getBlackLine().getCurrentSide() == currentSide) {
            if (forms[x][y].reverse){
                if(!forms[x][y+1].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide().getNext().getNext());
                }
                else{
                    blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide().getNext().getNext());
                }
        }
            else {
                if(!forms[x][y+1].reverse){
                blackLine.moveTo(currentSide.getNext().getConnectedSide());
                }
                else{
                 blackLine.moveTo(currentSide.getNext().getNext().getNext().getConnectedSide());
                }
            }
            moved = true;  
        }
    }
        view.updateBorders();


        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////(marche avec le sens horaire)
    }
}

    