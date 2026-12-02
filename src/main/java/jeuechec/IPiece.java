package jeuechec;

public interface IPiece {

    public boolean peutSeDeplacer(int destLigne, int destCol, Piece[][] grille, Joueur j);
}
