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
public class PrestationIntensive extends PrestationStandard {
    private int typeTache;
    private static final double[] MAJORATION={0.1,0.2,0.3,0.4};
   
    
public PrestationIntensive(char categorie,int typeTache){
    this.typeTache=typeTache;
    super(categorie);
    
}
public String toString(){
    return (typeTache +" "+ MAJORATION+""+super.toString());
   
}
private double tauxMajoration() {
    if (typeTache >= 1 && typeTache <= MAJORATION.length) {
        return MAJORATION[typeTache - 1];
    }
    return 0.0;
}

public double lavage(double[][] tabTarifs) {
    return super.lavage(tabTarifs) * (1.0 + tauxMajoration());
}


public double detachage(double[][] tabTarifs) {
    return super.detachage(tabTarifs) * (1.0 + tauxMajoration());
}
}
