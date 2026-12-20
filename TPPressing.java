/*
 *TESSIER Eva
 *GIRAUD Sarah 
 *GROUPE CA    17/11/2026
 * TP Pressing
 */
package tppressing;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author sarah
 */
public class TPPressing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     
        double[][] tabTarifs = {
            {8.0, 12.0, 14.0},
            {4.2, 4.0, 4.4},
            {4.5, 3.0, 5.25},
            {5.0, 5.0, 8.0}
        };

        Etablissement etablissement = new Etablissement("Pressing EPF", tabTarifs);

        // 1. Chargement des fichiers texte au démarrage (si présents)
        try {
            etablissement.depuisFichierClients();
            etablissement.depuisFichierDepots();
        } catch (IOException e) {
            System.out.println("Info : chargement initial impossible ou fichier inexistant (" + e.getMessage() + ").");
        }

        Scanner sc = new Scanner(System.in);
        int choix;

        // 2. Menu interactif
        do {
            System.out.println("\n=== MENU PRESSING ===");
            System.out.println("1. Enregistrer un dépôt (deposer)");
            System.out.println("2. Enregistrer un retrait (retirer)");
            System.out.println("3. Lister les dépôts à une date donnée");
            System.out.println("4. Lister les dépôts d'un client entre deux dates");
            System.out.println("5. Afficher l'établissement (clients et dépôts)");
            System.out.println("0. Sauvegarder et quitter");
            System.out.print("Votre choix : ");

            choix = Integer.parseInt(sc.nextLine().trim());

            switch (choix) {
                case 1:
                    etablissement.deposer();
                    break;
                case 2:
                    etablissement.retirer();
                    break;
                case 3:
                    System.out.print("Date (format yyyy-MM-dd) : ");
                    LocalDate dateD = LocalDate.parse(sc.nextLine().trim());
                    etablissement.lister(dateD);
                    break;
                case 4:
                    System.out.print("Nom du client : ");
                    String nom = sc.nextLine().trim();
                    System.out.print("Téléphone du client : ");
                    String tel = sc.nextLine().trim();
                    System.out.print("Date de début (yyyy-MM-dd) : ");
                    LocalDate dateDeb = LocalDate.parse(sc.nextLine().trim());
                    System.out.print("Date de fin (yyyy-MM-dd) : ");
                    LocalDate dateFin = LocalDate.parse(sc.nextLine().trim());
                    etablissement.lister(nom, tel, dateDeb, dateFin);
                    break;
                case 5:
                    etablissement.afficher();
                    break;
                case 0:
                    // 3. Sauvegarde dans les fichiers texte avant de quitter
                    try {
                        etablissement.versFichierClients();
                        etablissement.versFichierDepots();
                        System.out.println("Données sauvegardées. Au revoir !");
                    } catch (IOException e) {
                        System.out.println("Erreur lors de la sauvegarde : " + e.getMessage());
                    }
                    break;
                default:
                    System.out.println("Choix invalide, veuillez réessayer.");
                    break;
            }
        } while (choix != 0);

        sc.close();
    }
}
