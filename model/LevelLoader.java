package model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;

/**
 * Classe utilitaire chargée de lire et de construire un niveau à partir d'un fichier texte.
 */
public class LevelLoader {

    /**
     * Charge un niveau depuis un fichier donné.
     *
     * @param filePath chemin vers le fichier contenant la définition du niveau
     * @return le niveau construit à partir du fichier
     * @throws IOException si le fichier est mal formé ou introuvable
     */
    public static Level loadFromFile(String filePath) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        List<String> lines = reader.lines().toList();
        reader.close();

        int gridHeight = 0;
        int gridWidth = 0;
        List<List<String>> gridLetters = new ArrayList<>();

        // Commence par lire la grille
        int i = 0;
        while (i < lines.size() && !lines.get(i).startsWith("#")) {
            String[] tokens = lines.get(i).trim().split("\\s+");
            gridWidth = tokens.length;
            gridLetters.add(Arrays.asList(tokens));
            i++;
        }
        gridHeight = gridLetters.size();

        Level level = new Level(gridHeight, gridWidth);

        // A chacune des lettres il va associer différentes configurations
        Map<String, Square> letterToSquare = new HashMap<>();
        Map<String, String[]> sideDefinitions = new HashMap<>();
        Map<String, String[]> blackLineDefinitions = new HashMap<>();

        List<TeleporterSide> teleporters = new ArrayList<>(); // pour connecter les teleporters plus tard

        while (i < lines.size()) {
            if (lines.get(i).startsWith("#")) {
                String letter = lines.get(i).substring(2).trim();
                String[] sideTypes = lines.get(i + 1).trim().split("\\s+"); // Lit la ligne décrivant les types de
                                                                            // chaques sides (.trim() va retire les
                                                                            // potentiels espaces au début et à la fin
                                                                            // de ligne et .split("\\s+") coupe la ligne
                                                                            // pour chaque espace(s) entre)
                String[] blackLinePositions = lines.get(i + 2).trim().split("\\s+");
                String reverseFlag = lines.get(i + 3).trim(); // récupère reverse ou normal

                boolean isReverse;
                if (reverseFlag.equalsIgnoreCase("reverse")) {
                    isReverse = true;
                } else if (reverseFlag.equalsIgnoreCase("normal")) {
                    isReverse = false;
                } else {
                    throw new IOException(
                            "Erreur de format : la ligne " + (i + 3) + " doit être 'reverse' ou 'normal'");
                }

                Square square = new Square(isReverse);
                sideDefinitions.put(letter, sideTypes);
                blackLineDefinitions.put(letter, blackLinePositions);
                letterToSquare.put(letter, square);
                i += 4;
            } else {
                i++;
            }
        }

        // Place les Square sur la grille
        for (int row = 0; row < gridHeight; row++) {
            for (int col = 0; col < gridWidth; col++) {
                String letter = gridLetters.get(row).get(col);
                if (!letter.equals("0")) {
                    Square square = letterToSquare.get(letter);
                    level.addSquare(row, col, square);
                }
            }
        }

        // Applique les différents types de Sides et rajoute les blackLines
        for (Map.Entry<String, Square> entry : letterToSquare.entrySet()) {
            String letter = entry.getKey();
            Square square = entry.getValue();
            String[] sides = sideDefinitions.get(letter);
            String[] blackLinePos = blackLineDefinitions.get(letter);

            for (int j = 0; j < 4; j++) {
                String type = sides[j];
                if (type.equalsIgnoreCase("goal")) {
                    EndLine endLine = new EndLine(square.getSideList().get(j));
                    level.addEndLine(endLine);
                } else if (type.equalsIgnoreCase("teleporter")) {
                    TeleporterSide tp = new TeleporterSide(j, square);
                    square.replaceSide(j, tp);
                    teleporters.add(tp);
                }
            }

            for (int j = 0; j < 4; j++) {
                if (blackLinePos[j].equalsIgnoreCase("black")) {
                    Side side = square.getSideList().get(j);
                    BlackLine blackLine = new BlackLine(side);
                    level.addBlackLine(blackLine);
                }
            }
        }

        // Connecte les téléporters deux par deux
        if (teleporters.size() % 2 != 0) {
            throw new IOException("Nombre impair de TeleporterSide détecté : chaque téléporteur doit avoir une paire.");
        }

        for (int j = 0; j < teleporters.size(); j += 2) {
            TeleporterSide a = teleporters.get(j);
            TeleporterSide b = teleporters.get(j + 1);
            a.setConnectedSide(b);
            b.setConnectedSide(a);
        }

        return level;
    }
    
}
