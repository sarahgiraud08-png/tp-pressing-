/*
 *TESSIER Eva
 *GIRAUD Sarah 
 *GROUPE CA    17/11/2026
 * TP Pressing
 */
package tppressing;

/**
 *
 * @author sarah
 */
public abstract class Prestation {
  char categorie;
  
public Prestation(char categorie) {
        this.categorie = categorie;
    }

    // Méthode concrète : l'affichage de base de la catégorie est commun à toutes
    // les prestations (complété ou redéfini dans les sous-classes).
    @Override
    public String toString() {
        return "Catégorie : " + categorie;
    }

    // Méthode abstraite : le prix du lavage dépend du type de prestation (notamment
    // des majorations selon le type de tache dans PrestationIntensive).
    public abstract double lavage(double[][] tabTarifs);

    // Méthode abstraite : le calcul du séchage dépend du type de prestation
    // (chaque sous-classe précise sa propre règle de calcul).
    public abstract double sechage(double[][] tabTarifs);

    // Méthode abstraite : le détachage varie selon la prestation (absent/nul en
    // express, standard en standard, majoré selon la tache en intensive).
    public abstract double detachage(double[][] tabTarifs);

    // Méthode concrète : le prix total d'une prestation est toujours la somme
    // des phases lavage, séchage et détachage (chaque sous-classe définissant
    // la valeur de ses propres phases).
    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs) + detachage(tabTarifs);
    }
}