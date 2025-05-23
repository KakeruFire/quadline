package model;

import java.util.*;

public class BacktrackingCheck {

    // tu crée une classe qui gere la rechecherche
    private static class State {
        Side current;//ta position 
        int distance;//la distance parcourut jusqu'a elle

        State(Side current, int distance) {
            this.current = current;
            this.distance = distance;
        }
    }

    public static void runBacktrackingCheck(List<BlackLine> blackLines) {
        if (blackLines == null || blackLines.isEmpty()) {  //si y'a rien dans la liste bah on a pas solution
            System.out.println("Aucune BlackLine fournie.");
            return;
        }

        int minDistance = Integer.MAX_VALUE;    // défini la fin minimal avec une grande valeur (évite que le programme tourne sans fin car il trouve pas de solution)
        boolean pathFound = false;  // indique si on a fini


        for (BlackLine bl : blackLines) { // on récupére les blacklines 
            Side startSide = bl.getCurrentSide();// sa position sur la grid
            if (startSide == null) continue;

            Set<Side> visited = new HashSet<>();    // dans cette liste on met les cote qu'on a deja visité sa évite de tourner en rond
            Stack<State> stack = new Stack<>();     // on utilise une pile pour récuperer la valeur précedente et eviter de crée des liste qui stock des valeur gigantesque

            stack.push(new State(startSide, 0));    //le cote de depart on l'ajoute a la liste et au stack
            visited.add(startSide); 
            //tant que la pile est pas vide donc tant qu'on a pas fait tous les chemins 
            while (!stack.isEmpty()) {
                State state = stack.pop();  // on récupère l'état en haut de la pile
                Side current = state.current;   // la ou on est la position 

                // cas de base : si ce cote mene à une endline on mets a jours la distance minimal et on dit avoir trouver un chemin
                if (current.getEndLine() != null) {
                    pathFound = true;
                    minDistance = Math.min(minDistance, state.distance);
                    continue;
                }

                // cas ou veux acceder au next de la liste on récupere sa valeur et on le visite
                Side next = current.getNext();
                if (next != null && !visited.contains(next)) {
                    visited.add(next);
                    stack.push(new State(next, state.distance + 1));
                }


                // cas ou on veut acceder aux next en passant par la forme adjacente on fait la meme chose on verifie juste qu'elle existe
                Side connectedSide = current.getConnectedSide();
                if (connectedSide != null && !visited.contains(connectedSide)) {
                    Side connected = connectedSide.getNext();
                    if (connected != null && !visited.contains(connected)) {
                        visited.add(connected);
                        stack.push(new State(connected, state.distance + 1));}
                }
            }
        }

        if (pathFound) {// tu affiche la distance minimal si tu as trouvé au moin une route
            System.out.println(minDistance);
        } 
    }
}
