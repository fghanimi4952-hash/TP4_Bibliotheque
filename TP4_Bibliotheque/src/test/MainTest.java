package test;

import java.util.Scanner;
import entities.*;

public class MainTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Capacité de la bibliothèque : ");
        int n = sc.nextInt();
        Bibliotheque biblio = new Bibliotheque(n);

        // Initialisation avec deux documents
        biblio.ajouter(new Livre("Le Petit Prince", 1943, "Saint-Exupéry", 120));
        biblio.ajouter(new Magazine("Science et Vie", 2023, 512, "Mai"));

        int choix;
        do {
            System.out.println("\n=== Menu ===");
            System.out.println("1. Afficher documents");
            System.out.println("2. Ajouter un livre");
            System.out.println("3. Supprimer un document");
            System.out.println("4. Rechercher par numEnreg");
            System.out.println("5. Afficher auteurs");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    biblio.afficherDocuments();
                    break;
                case 2:
                    System.out.print("Titre : "); String titre = sc.nextLine();
                    System.out.print("Année : "); int annee = sc.nextInt(); sc.nextLine();
                    System.out.print("Auteur : "); String auteur = sc.nextLine();
                    System.out.print("Nb pages : "); int pages = sc.nextInt();
                    biblio.ajouter(new Livre(titre, annee, auteur, pages));
                    break;
                case 3:
                    System.out.print("Numéro enregistrement : ");
                    int num = sc.nextInt();
                    Document d = biblio.document(num);
                    if (d != null && biblio.supprimer(d)) {
                        System.out.println("Supprimé !");
                    } else {
                        System.out.println("Document introuvable.");
                    }
                    break;
                case 4:
                    System.out.print("Numéro enregistrement : ");
                    int numR = sc.nextInt();
                    Document doc = biblio.document(numR);
                    System.out.println(doc != null ? doc : "Introuvable !");
                    break;
                case 5:
                    biblio.afficherAuteurs();
                    break;
            }
        } while (choix != 0);

        sc.close();
    }
}
