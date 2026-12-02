package jeuechec;

import jeuechec.piece.*;

import java.util.Objects;

public class Grille {

    Piece[][] grille_de_jeux = new Piece[8][8];


    public void initilaze_matrix_begin_game() {

        //gestion des pions et placement
        for (int i = 0; i <= 7; ++i) {
            grille_de_jeux[1][i] = new Pion(Team.BLANC, 1, i);
            grille_de_jeux[6][i] = new Pion(Team.NOIR, 6, i);
        }
        //gestion de la tour et placement
        grille_de_jeux[0][0] = new Tour(Team.BLANC, 0, 0);
        grille_de_jeux[0][7] = new Tour(Team.BLANC, 0, 7);
        grille_de_jeux[7][0] = new Tour(Team.NOIR, 7, 0);
        grille_de_jeux[7][7] = new Tour(Team.NOIR, 7, 7);

        //gestion cavalier
        grille_de_jeux[0][1] = new Cavalier(Team.BLANC, 0, 1);
        grille_de_jeux[0][6] = new Cavalier(Team.BLANC, 0, 6);
        grille_de_jeux[7][1] = new Cavalier(Team.NOIR, 7, 1);
        grille_de_jeux[7][6] = new Cavalier(Team.NOIR, 7, 6);

        //gestion fou
        grille_de_jeux[0][2] = new Fou(Team.BLANC, 0, 2);
        grille_de_jeux[0][5] = new Fou(Team.BLANC, 0, 5);
        grille_de_jeux[7][2] = new Fou(Team.NOIR, 7, 2);
        grille_de_jeux[7][5] = new Fou(Team.NOIR, 7, 5);

        //gestion Roi
        grille_de_jeux[0][4] = new Roi(Team.BLANC, 0, 4);
        grille_de_jeux[7][4] = new Roi(Team.NOIR, 7, 4);

        //gestion Reine
        grille_de_jeux[0][3] = new Dame(Team.BLANC, 0, 3);
        grille_de_jeux[7][3] = new Dame(Team.NOIR, 7, 3);


    }

    public void printgrille() {
        for (Piece[] grilleDeJeux : grille_de_jeux) {
            for (Piece deJeux : grilleDeJeux) {
                //visualisation
                if (deJeux != null) {

                    System.out.print(deJeux.symbole + "\t");
                } else {
                    System.out.print("d" + "\t");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public boolean deplacerpiece(int ligne, int col, int destligne, int destcol ,Joueur j) {
        Piece p = grille_de_jeux[ligne][col];

        if (p == null) {
            System.out.println("les point choisis ne contiennent pas de piéce");
        }
        if (p != null && p.peutSeDeplacer(destligne, destcol, grille_de_jeux,j)) {
            grille_de_jeux[destligne][destcol] = p;
            grille_de_jeux[ligne][col] = null;
            printgrille();
        } else if (p != null && p.bloquer) {

            grille_de_jeux[p.ligne][p.colonne] = p;
            grille_de_jeux[ligne][col] = null;
            printgrille();
            p.bloquer = false;

        }
        //sinon si elle doit s'arreter autre par if
        return true;
    }


    public int roi_mort() {
        int cmpt = 0;
        for (Piece[] grilleDeJeux : grille_de_jeux) {
            for (Piece deJeux : grilleDeJeux) {
                if (deJeux != null && Objects.equals(deJeux.name, "Roi")) {
                    ++cmpt;
                }
            }
        }
        return cmpt;
    }


}
