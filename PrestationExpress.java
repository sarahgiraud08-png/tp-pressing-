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
public class PrestationExpress extends Prestation {
   private boolean repassage;
   
   protected int indiceCategorie() {
    switch (Character.toUpperCase(categorie)) {
        case 'A':
            return 0;
        case 'B':
            return 1;
        case 'C':
            return 2;
        default:
            return 0;
    }
}

    public PrestationExpress(char categorie, boolean repassage) {
        super(categorie);
        this.repassage = repassage;
    }

    
    public double lavage(double[][] tabTarifs) {
        return tabTarifs[0][indiceCategorie()];
    }

    public double sechage(double[][] tabTarifs) {
        return tabTarifs[1][indiceCategorie()];
    }

   
    public double detachage(double[][] tabTarifs) {
        return 0.0;
    }

    
    public double nettoyage(double[][] tabTarifs) {
        double total = lavage(tabTarifs) + sechage(tabTarifs);
        if (repassage) {
            total += tabTarifs[3][indiceCategorie()];
        }
        return total;
    }

   
    public String toString() {
        return repassage + " " + super.toString();
    }
}
