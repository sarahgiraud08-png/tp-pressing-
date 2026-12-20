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
public class Client {
    private String nom;
    private String tel;
    private String email;
    
public Client(String nom,String tel){
    this.nom=nom;
    this.tel=tel;
    
}

public Client(String nom, String tel, String email ){
    this.nom=nom;
    this.tel=tel;
    this.email=email;
    
}
public boolean placerApres(Client autre){
   int cmpNom = this.nom.compareTo(autre.nom);
   if (cmpNom!=0) {
    if (cmpNom > 0) {
        return true;
    }
    if (cmpNom < 0) {
        return false;
    }
   }
    // Les noms sont identiques : on départage avec le numéro de téléphone
    return this.tel.compareTo(autre.tel) > 0;
}
public String getNom() {
    return nom;
}

public String getTel() {
    return tel;
}

public String toString(){
  return(nom +" "+ tel +" " +email) ;
  
 
}

public String versFichier(){
    String data = nom +":"+ tel;
    if (!(email == null || email.equals(""))){
    data += ":"+ email;
}
    return data;
}
}
