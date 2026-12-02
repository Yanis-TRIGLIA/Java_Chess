package jeuechec;


public abstract class Piece implements IPiece {

    public String name;
    protected String symbole;
    protected int value;
    protected boolean bloquer;
    protected int ligne;
    protected int colonne;
    public Team color;


    public Piece(Team color, int ligne, int colonne) {
        this.color = color;
        this.ligne = ligne;
        this.colonne = colonne;
    }


    public boolean deplacement_diagonalle(int destLigne, int destCol, Piece[][] grille, Joueur j) {
        if (ligne > destLigne && colonne < destCol) {
            for (int i = 1; i < Math.abs(colonne - destCol) + 1; ++i) {
                if (grille[ligne - i][colonne + i] != null && grille[ligne - i][colonne + i].color == color) {
                    System.out.println("On peut pas passer a travers une piéce alliée");
                    return false;
                }
                if (grille[ligne - i][colonne + i] != null) {
                    Piece p = grille[ligne - i][colonne + i];
                    ligne = ligne - i;
                    colonne = colonne + i;
                    bloquer = true;
                    System.out.println("Le "+ name + " " + color + " récupére la pièce "+ p.name + " " + p.color );
                    is_dead(p,j);
                    return false;
                }
            }
        }
        if (ligne > destLigne && colonne > destCol) {
            for (int i = 1; i < Math.abs(colonne - destCol) + 1; ++i) {

                if (grille[ligne - i][colonne - i] != null && grille[ligne - i][colonne - i].color == color) {
                    System.out.println("On peut pas passer a travers une piéce alliée");
                    return false;
                }

                if (grille[ligne - i][colonne - i] != null) {
                    Piece p = grille[ligne - i][colonne - i];
                    ligne = ligne - i;
                    colonne = colonne - i;
                    bloquer = true;
                    System.out.println("Le "+ name + " " + color + " récupére la pièce "+ p.name + " " + p.color );
                    is_dead(p,j);
                    return false;
                }
            }

        }
        if (ligne < destLigne && colonne < destCol) {
            for (int i = 1; i < Math.abs(colonne - destCol) + 1; ++i) {

                if (grille[ligne + i][colonne + i] != null && grille[ligne + i][colonne + i].color == color) {
                    System.out.println("On peut pas passer a travers une piéce alliée");
                    return false;
                }

                if (grille[ligne + i][colonne + i] != null) {
                    Piece p = grille[ligne + i][colonne + i];
                    ligne = ligne + i;
                    colonne = colonne + i;
                    bloquer = true;
                    System.out.println("Le "+ name + " " + color + " récupére la pièce "+ p.name + " " + p.color );
                    is_dead(p,j);
                    return false;
                }
            }
        }
        if (ligne < destLigne && colonne > destCol) {
            for (int i = 1; i < Math.abs(colonne - destCol) + 1; ++i) {

                if (grille[ligne + i][colonne - i] != null && grille[ligne + i][colonne - i].color == color) {
                    System.out.println("On peut pas passer a travers une piéce alliée");
                    return false;
                }

                if (grille[ligne + i][colonne - i] != null) {
                    Piece p = grille[ligne + i][colonne - i];
                    ligne = ligne + i;
                    colonne = colonne - i;
                    bloquer = true;
                    System.out.println("Le "+ name + " " + color + " récupére la pièce "+ p.name + " " + p.color );
                    is_dead(p,j);
                    return false;
                }
            }
        }

        if (ligne == destLigne || colonne == destCol) {
            return false;
        }

        ligne = destLigne;
        colonne = destCol;
        return true;
    }





    public boolean deplacement_xy(int destLigne, int destCol, Piece[][] grille, Joueur j) {
        if (ligne > destLigne) {
            for (int i = 1; i < Math.abs(ligne - destLigne) + 1; ++i) {

                if (grille[ligne - i][colonne] != null && grille[ligne - i][colonne].color == color) {
                    System.out.println("On peut pas passer a travers une piéce alliée");
                    return false;
                }
                if (grille[ligne - i][colonne] != null) {
                    Piece p = grille[ligne - i][colonne];
                    ligne = ligne - i;
                    bloquer = true;
                    System.out.println("Le "+ name + " " + color + " récupére la pièce "+ p.name + " " + p.color );
                    is_dead(p,j);
                    return false;
                }

            }
        }
        //si on descend
        if (ligne < destLigne) {
            for (int i = 1; i < Math.abs(ligne - destLigne) + 1; ++i) {
                if (grille[ligne + i][colonne] != null && grille[ligne + i][colonne].color == color) {
                    System.out.println("On peut pas passer a travers une piéce alliée");
                    return false;
                }
                if (grille[ligne + i][colonne] != null) {
                    Piece p = grille[ligne + i][colonne];
                    ligne = ligne + i;
                    bloquer = true;
                    System.out.println("Le "+ name + " " + color + " récupére la pièce "+ p.name + " " + p.color );
                    is_dead(p,j);
                    return false;
                }
            }
        }

        //si on va droite
        if (colonne < destCol) {
            for (int i = 1; i < Math.abs(colonne - destCol) + 1; ++i) {
                if (grille[ligne][colonne + i] != null && grille[ligne][colonne + i].color == color) {
                    System.out.println("On peut pas passer a travers une piéce alliée");
                    return false;
                }
                if (grille[ligne][colonne + i] != null) {
                    Piece p = grille[ligne][colonne + i];
                    colonne = colonne + i;
                    bloquer = true;
                    System.out.println("Le "+ name + " " + color + " récupére la pièce "+ p.name + " " + p.color );
                    is_dead(p,j);
                    return false;
                }
            }
        }

        //si on va a gauche
        if (colonne > destCol) {
            for (int i = 1; i < Math.abs(colonne - destCol) + 1; ++i) {
                if (grille[ligne][colonne - i] != null && grille[ligne][colonne - i].color == color) {
                    System.out.println("On peut pas passer a travers une piéce alliée");
                    return false;
                }
                if (grille[ligne][colonne - i] != null) {
                    Piece p = grille[ligne][colonne - i];
                    colonne = colonne - i;
                    bloquer = true;
                    System.out.println("Le "+ name + " " + color + " récupére la pièce "+ p.name + " " + p.color );
                    is_dead(p,j);
                    return false;
                }

            }
        }

        if (grille[destLigne][destCol] != null) {
            System.out.println("piéce énemie tuer");
            ligne = destLigne;
            colonne = destCol;
            return true;
        } else {
            System.out.println("on avance juste");
            ligne = destLigne;
            colonne = destCol;
            return true;
        }

    }

    public void is_dead(Piece p, Joueur j){
        j.score += p.value;
        System.out.println("le score de" + j.name + " et de " + j.score);

    }


}
