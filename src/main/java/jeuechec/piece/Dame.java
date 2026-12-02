package jeuechec.piece;

import jeuechec.Joueur;
import jeuechec.Team;
import jeuechec.Piece;

public class Dame extends Piece {

    public Dame(Team color, int ligne, int colonne) {
        super(color, ligne, colonne);
        this.name = "Reine";
        this.symbole = (color == Team.BLANC) ? "\uD83D\uDC78\uD83C\uDFFB" : "\uD83D\uDC78\uD83C\uDFFF";
        this.value = 9;
    }

    @Override
    public boolean peutSeDeplacer(int destLigne, int destCol, Piece[][] grille, Joueur j) {
        //Si la piece dépasse la grille
        if (destLigne > 7 || destLigne < 0) {
            System.out.println("Hors de la grille");
            return false;
        }


        //Si l'intersection entre collone et ligne et leur point d'arrive sont différent c'est pas bon ou que on sort de sa collone ou sa ligne
        if ((Math.abs(ligne - destLigne) != Math.abs(colonne - destCol)) && (ligne != destLigne && colonne != destCol)) {
            System.out.println("La dame ne se déplace que depart les collones ou il a accées");
            return false;
        }

        if (grille[destLigne][destCol] != null && grille[destLigne][destCol].color == color) {
            System.out.println("On peut pas tuer une piéce alliée");
            return false;
        }

        if (deplacement_diagonalle(destLigne, destCol, grille,j)) {
            return true;
        } else return deplacement_xy(destLigne, destCol, grille,j);


    }
}
