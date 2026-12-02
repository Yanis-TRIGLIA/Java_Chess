package jeuechec.piece;

import jeuechec.Joueur;
import jeuechec.Piece;
import jeuechec.Team;

public class Fou extends Piece {


    public Fou(Team color, int ligne, int colonne) {
        super(color, ligne, colonne);
        this.name = "Fou";
        this.symbole = (color == Team.BLANC) ? "\uD83E\uDDD9\uD83C\uDFFB\u200D♂\uFE0F" : "\uD83E\uDDD9\uD83C\uDFFF\u200D♂\uFE0F";
        this.value = 3;
        this.bloquer = false;
    }



    @Override
    public boolean peutSeDeplacer(int destLigne, int destCol, Piece[][] grille, Joueur j) {
        //Si la piece dépasse la grille
        if (destLigne > 7 || destLigne < 0) {
            System.out.println("Hors de la grille");
            return false;
        }
        if (ligne == destLigne || colonne == destCol) {
            System.out.println("le déplacement se fait en diagonale");
            return false;
        }
        //Si l'intersection entre collone et ligne et leur point d'arrive sont différent c'est pas bon
        if (Math.abs(ligne - destLigne) != Math.abs(colonne - destCol)) {
            System.out.println("Le fou ne se déplace que depart les collones ou il a accées");
            return false;
        }

        if (grille[destLigne][destCol] != null && grille[destLigne][destCol].color == color) {
            System.out.println("On peut pas tuer une piéce alliée");
            return false;
        }

        return deplacement_diagonalle(destLigne, destCol, grille,j);

    }

}
