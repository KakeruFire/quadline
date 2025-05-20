# Projet de Programmation - 2024-YJ1-C-Quadline

## Comment lancer le jeu?

'On va refaire cette partie plus tard'
- Pour pouvoir installer le jeu, depuis le terminal de votre éditeur ou de votre machine, exécutez la commande suivante afin de récupérer le jeu:
``` git clone git@moule.informatique.univ-paris-diderot.fr:groupe-i-projet-programmation/projet-programmation-i.git ```
Dans le cas où vous utilisez VSCode ou Intellij, vous pouvez également installer le jeu depuis le git en utilisant l'option "Ouvrir dans votre IDE" disponible via le bouton 'Code' en bleu.

## Lancer le jeu

Notre 'Main' est Launcher.java. Le lancement du jeu se fera donc à partir de ce fichier sur votre IDE ou dans votre terminal.

## Comment jouer?

Lors du lancement du jeu, vous serez face à l'écran d'accueil qui donne accès aux paramètres ( à préciser ), au dessus vous trouverez trois boutons à votre disposition en permanence sur le haut de votre fenêtre:
- ### Menu #### 
    Permet d'accéder à l'écran d'accueil.

- ### Niveau ###
    Contient la liste des niveaux. Cliquer sur le niveau chargera ce dernier dans l'écran de jeu.

- ### Jeu ###
    Accès vers l'écran de jeu, où est généré le niveau précédemment choisit.

## Comment jouer?

SquidLine est un jeu de type Puzzle, afin de gagner vous devrez donc emmener une BlackLine sur une voie de garage aussi appelée EndLine.
La zone de jeu est un ensemble de Squares et la BlackLine ainsi que l'EndLine seront toujours placés sur une des arrêtes d'un Square. 

Un clic sur un Square peut entraîner deux types d'actions qui permettent le déplacement de la BlackLine:
-   pivoter la BlackLine autour du Square dans le sens horaire ou anti-horaire.
-   si c'est un PushSquare, la BlackLine sera déplacé sur le côté du Square parallèle à celui où il est situé.

Lorsque la BlackLine est entre deux Squares, les deux Squares peuvent être cliqués et la BlackLine se déplacera sur l'arrête suivante du Square actionné.
Il est possible qu'il y ait plusieurs BlackLine et par conséquent plusieurs EndLine dans un seul niveau.


## Auteurs et Contributions
-	LIN Catherine
-	PAUSE Willy
-	YASIN Nassim
-	HING Davyna
-	BEASLEY Justin Tyrell

Remerciement à M. Jurski pour nous avoir guidé.
