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
public class PrestationStandard extends Prestation {
    
public PrestationStandard(char categorie) {
        super(categorie);
    }

    private int getIndiceCategorie() {
    return switch (Character.toUpperCase(this.categorie)) {
        case 'A' -> 0;
        case 'B' -> 1;
        case 'C' -> 2;
        default -> 0;
    };
    }


    public String toString() {
        return super.toString() + " - Prestation Standard";
    }

  
    public double lavage(double[][] tabTarifs) {
        return tabTarifs[0][getIndiceCategorie()];
    }

   
    public double sechage(double[][] tabTarifs) {
        return tabTarifs[1][getIndiceCategorie()];
    }

  
    public double detachage(double[][] tabTarifs) {
        return tabTarifs[2][getIndiceCategorie()];
    }

    
    public double nettoyage(double[][] tabTarifs) {
        int idx = getIndiceCategorie();
        return detachage(tabTarifs) + lavage(tabTarifs) + sechage(tabTarifs) + tabTarifs[3][idx];
    }
}