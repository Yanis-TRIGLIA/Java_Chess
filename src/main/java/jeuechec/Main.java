package jeuechec;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Grille gri = new Grille();
        gri.initilaze_matrix_begin_game();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nom du joueur 1: ");
        String nom_j1 = scanner.nextLine();
        System.out.print("Nom du joueur 2: ");
        String nom_j2 = scanner.nextLine();
        System.out.print("Quel équipe choisi tu joueur 1: ");
        Team color_j1 = Team.valueOf(scanner.nextLine());
        System.out.print("Quel équipe choisi tu joueur 2: ");
        Team color_j2 = Team.valueOf(scanner.nextLine());

        Joueur j1 = new Joueur(nom_j1,color_j1);
        Joueur j2 = new Joueur(nom_j2,color_j2);

        while (gri.roi_mort() == 2) {
            System.out.println("------- Joueur 1 ------- : ");
            System.out.print("Quel Pions jouer: ");
            int numero_pieceligne_j1 = scanner.nextInt();
            int numero_piececollone_j1 = scanner.nextInt();

            System.out.print("Destination : ");
            int destination_pieceligne_j1 = scanner.nextInt();
            int destination_piececollone_j1 = scanner.nextInt();

            gri.deplacerpiece(numero_pieceligne_j1, numero_piececollone_j1, destination_pieceligne_j1, destination_piececollone_j1,j1);

            System.out.println("------- Joueur 2 ------- : ");
            System.out.print("Quel Pions jouer: ");
            int numero_pieceligne_j2 = scanner.nextInt();
            int numero_piececollone_j2 = scanner.nextInt();

            System.out.print("Destination : ");
            int destination_pieceligne_j2 = scanner.nextInt();
            int destination_piececollone_j2 = scanner.nextInt();

            gri.deplacerpiece(numero_pieceligne_j2, numero_piececollone_j2, destination_pieceligne_j2, destination_piececollone_j2,j2);
        }
        scanner.close();
    }
}