package jeuechec.piece;

import jeuechec.Joueur;
import jeuechec.Piece;
import jeuechec.Team;

public class Tour extends Piece {


    public Tour(Team color, int ligne, int colonne) {
        super(color, ligne, colonne);
        this.name = "Tour";
        this.symbole = (color == Team.BLANC) ? "\uD83C\uDFF0" : "\uD83C\uDFEF";
        this.value = 5;
        this.bloquer = false;
    }


    @Override
    public boolean peutSeDeplacer(int destLigne, int destCol, Piece[][] grille, Joueur j) {
        //Si la piece dépasse la grille


        if (destLigne > 7 || destLigne < 0) {
            System.out.println("Hors de la grille");
            return false;
        }

        if (grille[destLigne][destCol] != null && grille[destLigne][destCol].color == color) {
            System.out.println("On peut pas tuer une piéce alliée");
            return false;
        }

        //Si l'intersection entre collone et ligne et leur point d'arrive sont différent c'est pas bon
        if (ligne != destLigne && colonne != destCol) {
            System.out.println("les coordonées donnée a la tour ne sont pas bons");
            return false;
        }

        return deplacement_xy(destLigne,destCol,grille, j);


    }


}
