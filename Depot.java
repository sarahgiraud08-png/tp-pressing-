/*
 *TESSIER Eva
 *GIRAUD Sarah 
 *GROUPE CA    17/11/2026
 * TP Pressing
 */
package tppressing;

import java.time.LocalDateTime;

/**
 *
 * @author sarah
 */
public class Depot {
    private int num;
    private Client client;
    private Prestation prest;
    private double prix;
    private LocalDateTime dateD;
    private LocalDateTime  dateR;
    
public Depot(int num,Client client,Prestation prest,double prix,LocalDateTime dateD){
    this.num=num;
    this.client=client;
    this.prest=prest;
    this.prix=prix;
    this.dateD=dateD;
  
}

public LocalDateTime getDateD() {
    return dateD;
}

public  String toString (){
    return ("numero: "+num+" client:"+client+"prestation:"+prest+"prix: "+prix+"dateD: "+dateD);
}

public void retirer(){
    this.dateR = LocalDateTime.now();
}

    Client getClient() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    Object getDateR() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void setDateR(LocalDateTime dateR) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String versFichier() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
