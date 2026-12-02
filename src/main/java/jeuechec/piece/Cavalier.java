package jeuechec.piece;

import jeuechec.Joueur;
import jeuechec.Team;
import jeuechec.Piece;

public class Cavalier extends Piece {

    public Cavalier(Team color, int ligne, int colonne) {
        super(color, ligne, colonne);
        this.name = "Cavalier";
        this.symbole = (color == Team.BLANC) ? "\uD83E\uDD84" : "\uD83D\uDC0E";
        this.value = 3;
    }


    @Override
    public boolean peutSeDeplacer(int destLigne, int destCol, Piece[][] grille, Joueur j) {
        //Si la piece dépasse la grille

        if (destLigne > 7 || destLigne < 0) {
            System.out.println("Hors de la grille");
            return false;
        }

        int dif_lig = Math.abs(ligne - destLigne);
        int dif_col = Math.abs(colonne - destCol);
        Piece p = grille[destLigne][destCol];

        //Si l'intersection entre collone et ligne et leur point d'arrive sont différent c'est pas bon
        if ((dif_lig != 1 && dif_lig != 2) || (dif_col != 1 && dif_col != 2)) {
            System.out.println("Le cavalier ne peut pas se déplacer");
            return false;
        }
        if (dif_lig == 1 && dif_col != 2) {
            System.out.println("Le cavalier n'a pas les bonne coordonée");
            return false;
        }
        if (dif_lig == 2 && dif_col != 1) {
            System.out.println("Le cavalier n'a pas les bonne coordonée");
            return false;
        }

        if (p != null && p.color == color) {
            System.out.println("On peut pas tuer une piéce alliée");
            return false;
        }

        if (p != null) {
            System.out.println("Le cavalier" + " " + color + " récupére la pièce "+ p.name + " " + p.color );
            is_dead(p,j);
            ligne = destLigne;
            colonne = destCol;
            return true;
        } else {
            System.out.println("on se déplace juste");
            ligne = destLigne;
            colonne = destCol;
            return true;
        }


    }
}
