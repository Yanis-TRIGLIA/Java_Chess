package jeuechec.piece;

import jeuechec.Joueur;
import jeuechec.Piece;
import jeuechec.Team;

public class Pion extends Piece {

    boolean firstcoup = true;

    public Pion(Team color, int ligne, int colonne) {
        super(color, ligne, colonne);
        this.name = "Pion";
        this.symbole = (color == Team.BLANC) ? "⚪" : "♟\uFE0F";
        this.value = 1;
    }


    @Override
    public boolean peutSeDeplacer(int destLigne, int destCol, Piece[][] grille, Joueur j) {

        //Si la piece dépasse la grille
        if (destLigne > 7 || destLigne < 0) {
            System.out.println("Hors de la grille");
            return false;
        }

        //on bloque les collone
        if (destCol != colonne - 1 && destCol != colonne && destCol != colonne + 1) {
            System.out.println("Les collone rentrée ne sont pas bonne ");
        }

        if (color == Team.BLANC) {
            //Si le pion blanc qui n'est pas au premier coup demande a aller plus loin que sa ligne +1

            if (destLigne != ligne + 1 && !firstcoup) {
                System.out.println("Le coup ne peut être jouer probléme de ligne bl");
                return false;
                //Sinon si la ligne de destination et plus loin que deux lors du premier coup
            } else if (destLigne - 2 > ligne) {
                System.out.println("Le coup ne peut être jouer");
                return false;
            } else if (ligne > destLigne) {
                System.out.println("Une piéce ne peut pas reculer  blanc");
                return false;
            } else if (colonne == destCol && grille[ligne + 1][colonne] != null) {
                System.out.println("Il y'a une piéce en face on ne peut pas avancer");
                return false;
            }

        } else {
            if (destLigne != ligne - 1 && !firstcoup) {
                System.out.println("Le coup ne peut être jouer probléme de ligne");
                return false;
            } else if (ligne - 2 >= destLigne) {
                System.out.println("Le coup ne peut être jouer");
                return false;
            } else if (ligne < destLigne) {
                System.out.println("Une piéce ne peut pas reculer noir ");
                return false;
            } else if (colonne == destCol && grille[ligne - 1][colonne] != null) {
                System.out.println("Il y'a une piéce en face on ne peut pas avancer ");
                return false;
            }
        }


        /// Apliquable a tout les pion

        Piece p = grille[destLigne][destCol];

        if (p == null && (destCol == colonne - 1 || destCol == colonne + 1)) {
            System.out.println("Pas de piéce prenable donc ne peux pas changer de collone ");
            return false;
        }

        if (p != null && p.color == color)  {
            System.out.println("On peut pas tuer une piéce alliée");
            return false;
        }

        if (p != null) {
            System.out.println("Le pion" + " " + color + " récupére la pièce "+ p.name + " " + p.color );
            is_dead(p,j);
            // on incrémete les point du joueur
            firstcoup = false;
            ligne =destLigne;
            colonne= destCol;
            return true;
        } else {
            System.out.println("on avance juste");
            firstcoup = false;
            ligne =destLigne;
            return true;
        }


    }

    public void getinfo() {
        System.out.println();
    }
}
