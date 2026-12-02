package jeuechec.piece;

import jeuechec.Joueur;
import jeuechec.Team;
import jeuechec.Piece;

public class Roi extends Piece{

    public Roi(Team color, int ligne, int colonne) {
        super(color, ligne, colonne);
        this.name = "Roi";
        this.symbole = (color == Team.BLANC) ? "\uD83E\uDD34\uD83C\uDFFB" : "\uD83E\uDD34\uD83C\uDFFF";
    }


    @Override
    public boolean peutSeDeplacer(int destLigne, int destCol, Piece[][] grille, Joueur j) {

        return false;
    }
}
