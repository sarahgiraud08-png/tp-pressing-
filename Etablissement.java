/*
 *TESSIER Eva
 *GIRAUD Sarah 
 *GROUPE CA    17/11/2026
 * TP Pressing
 */
package tppressing;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

/**
 *
 * @author sarah
 */
public class Etablissement {private String nom;
    private int nbreClients;
    private int nbreDepots;
    private Client[] tabClients;
    private Depot[] tabDepots;
    private double[][] tabTarifs;
    private static final int MAX_CLIENTS = 6;
    private static final int MAX_DEPOTS = 18;
    private static final String FICH_Client = null;
    private static final String FICH_DEPOTS = null;

    
    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
        this.nbreClients = 0;
        this.nbreDepots = 0;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
    }

    public void afficher() {
        System.out.println("Etablissement : " + nom);
        System.out.println("Clients (" + nbreClients + ") :");
        for (int i = 0; i < nbreClients; i++) {
            System.out.println("  " + tabClients[i]);
        }
        System.out.println("Depots (" + nbreDepots + ") :");
        for (int i = 0; i < nbreDepots; i++) {
            System.out.println("  " + tabDepots[i]);
        }
    }

    

    public Client ajouter(String nom, String tel) {
        if (nbreClients >= MAX_CLIENTS) {
            return null;
        }
        Client c = new Client(nom, tel);
        int i = nbreClients - 1;
        while (i >= 0 && tabClients[i].placerApres(c)) {
            tabClients[i + 1] = tabClients[i];
            i--;
        }
        tabClients[i + 1] = c;
        nbreClients++;
        return c;
    }

    public Client ajouter(String nom, String tel, String email) {
        if (nbreClients >= MAX_CLIENTS) {
            return null;
        }
        Client c = new Client(nom, tel, email);
        int i = nbreClients - 1;
        while (i >= 0 && tabClients[i].placerApres(c)) {
            tabClients[i + 1] = tabClients[i];
            i--;
        }
        tabClients[i + 1] = c;
        nbreClients++;
        return c;
    }

    public Client rechercher(String nom, String tel) {
        for (int i = 0; i < nbreClients; i++) {
            if (tabClients[i].getNom().equals(nom) && tabClients[i].getTel().equals(tel)) {
                return tabClients[i];
            }
        }
        return null;
    }

  

    private double enregistrerDepot(Client client, Prestation prest) {
        if (nbreDepots >= MAX_DEPOTS || client == null) {
            return 0.0;
        }
        double prix = prest.nettoyage(tabTarifs);
        int numero = nbreDepots + 1;
        LocalDateTime dateDepot = LocalDateTime.now();
        Depot nouveau = new Depot(numero, client, prest, prix, dateDepot);

        int i = nbreDepots - 1;
        while (i >= 0 && tabDepots[i].getDateD().isAfter(nouveau.getDateD())) {
            tabDepots[i + 1] = tabDepots[i];
            i--;
        }
        tabDepots[i + 1] = nouveau;
        nbreDepots++;
        return prix;
    }

    public double ajouter(Client client, char categorie, boolean repassage) {
        return enregistrerDepot(client, new PrestationExpress(categorie, repassage));
    }

    public double ajouter(Client client, char categorie) {
        return enregistrerDepot(client, new PrestationStandard(categorie));
    }

    public double ajouter(Client client, char categorie, int typeTache) {
        return enregistrerDepot(client, new PrestationIntensive(categorie, typeTache));
    }
    
    
    
    
    public void deposer(){
      Scanner sc = new Scanner(System.in);

        System.out.print("Nom du client : ");
        String nomClient = sc.nextLine().trim();
        System.out.print("Telephone du client : ");
        String telClient = sc.nextLine().trim();

        Client client = rechercher(nomClient, telClient);
        if (client == null) {
            System.out.println("Nouveau client.");
            System.out.print("Email (laisser vide si absent) : ");
            String email = sc.nextLine().trim();
            if (email.isEmpty()) {
                client = ajouter(nomClient, telClient);
            } else {
                client = ajouter(nomClient, telClient, email);
            }
            if (client == null) {
                System.out.println("Impossible d'ajouter le client (capacite maximale atteinte).");
                return;
            }
        }

        String rep;
        do {
            System.out.print("Categorie du vetement (A, B ou C) : ");
            char cat = Character.toUpperCase(sc.nextLine().trim().charAt(0));

            System.out.println("Type de prestation : 1=Express, 2=Standard, 3=Intensive");
            System.out.print("Choix : ");
            int choix = Integer.parseInt(sc.nextLine().trim());

            double prix = 0.0;
            if (choix == 1) {
                System.out.print("Repassage (true/false) : ");
                boolean repassage = Boolean.parseBoolean(sc.nextLine().trim());
                prix = ajouter(client, cat, repassage);
            } else if (choix == 2) {
                prix = ajouter(client, cat);
            } else if (choix == 3) {
                System.out.print("Type de tache (1=sueur, 2=vin, 3=graisse, 4=encre) : ");
                int typeTache = Integer.parseInt(sc.nextLine().trim());
                prix = ajouter(client, cat, typeTache);
            } else {
                System.out.println("Choix invalide, prestation standard appliquee.");
                prix = ajouter(client, cat);
            }

            System.out.printf("Prix de la prestation : %.2f €%n", prix);
            System.out.print("Ajouter un autre vetement ? (o/n) : ");
            rep = sc.nextLine().trim();
        } while (rep.equalsIgnoreCase("o") || rep.equalsIgnoreCase("oui"));
    }
    
    public void retirer(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Nom du client : ");
        String nomClient = sc.nextLine().trim();
        System.out.print("Telephone du client : ");
        String telClient = sc.nextLine().trim();

        Client client = rechercher(nomClient, telClient);
        if (client == null) {
            System.out.println("Client introuvable.");
            return;
        }

        boolean trouve = false;
        System.out.println("Vetements a recuperer :");
        for (int i = 0; i < nbreDepots; i++) {
            Depot d = tabDepots[i];
            if (d != null && d.getClient() == client && d.getDateR() == null) {
                System.out.println("  " + d);
                d.retirer();
                trouve = true;
            }
        }

        if (!trouve) {
            System.out.println("Aucun vetement en attente de recuperation pour ce client.");
        } else {
            System.out.println("Retrait enregistre.");
        }
    }
    
    
    
    
    
    public void versFichierClients () throws IOException {
        FileWriter fw = new FileWriter (FICH_Client);
        for (int i=0;i<nbreClients;i++){
            String data = tabClients[i].versFichier();
            fw.write(data + System.lineSeparator());
        }
        fw.close();
    }
    
    public void depuisFichierClients() throws IOException{
        FileReader fr = new FileReader(FICH_Client);
        BufferedReader br= new BufferedReader (fr);
        String line = br.readLine();
        nbreClients=0;
        while (line != null){
        Client cl= null;
        String [] infos = line.split (":");
        if (infos.length==2){
            cl = new Client (infos[0],infos [1]);
        }
        else{
            cl = new Client(infos[0], infos[1],infos[2]);     
        }
        tabClients[nbreClients++] = cl;
        line=br.readLine();
        
        }
        fr.close();
    }
    
public void versFichierDepots() throws IOException {
        FileWriter fw = new FileWriter(FICH_DEPOTS);
        for (int i = 0; i < nbreDepots; i++) {
            fw.write(tabDepots[i].versFichier() + System.lineSeparator());
        }
        fw.close();
    }

    public void depuisFichierDepots() throws IOException {
        FileReader fr = new FileReader(FICH_DEPOTS);
        BufferedReader br = new BufferedReader(fr);
        nbreDepots = 0;
        String ligne1;
        while ((ligne1 = br.readLine()) != null) {
            String ligne2 = br.readLine();
            String ligne3 = br.readLine();
            if (ligne2 == null || ligne3 == null) break;

            String[] p1 = ligne1.split(":");
            int num = Integer.parseInt(p1[0].trim());
            LocalDateTime dateD = LocalDateTime.parse(p1[1].trim() + ":" + p1[2].trim().substring(0, 2));
            LocalDateTime dateR = (p1.length >= 5) ? LocalDateTime.parse(p1[3].trim() + ":" + p1[4].trim()) : null;

            String[] p2 = ligne2.split(":");
            Client cl = rechercher(p2[0].trim(), p2[1].trim());
            if (cl == null) cl = ajouter(p2[0].trim(), p2[1].trim());

            String[] p3 = ligne3.split(":");
            Prestation prest = creerPrestation(p3);
            double prix = Double.parseDouble(p3[p3.length - 1].trim());

            Depot dp = new Depot(num, cl, prest, prix, dateD);
            if (dateR != null) dp.setDateR(dateR);
            tabDepots[nbreDepots++] = dp;
        }
        br.close();
        fr.close();
    }

    private Prestation creerPrestation(String[] p3) {
        char cat = p3[0].trim().charAt(0);
        if (p3.length == 2) return new PrestationStandard(cat);
        if (p3[1].trim().equalsIgnoreCase("true") || p3[1].trim().equalsIgnoreCase("false")) {
            return new PrestationExpress(cat, Boolean.parseBoolean(p3[1].trim()));
        }
        return new PrestationIntensive(cat, Integer.parseInt(p3[1].trim()));
    }
    public void lister(LocalDate dateD) {
    System.out.println("Depots effectues le " + dateD + " :");
    boolean trouve = false;

    for (int i = 0; i < nbreDepots; i++) {
        Depot d = tabDepots[i];
        if (d != null && d.getDateD() != null && d.getDateD().toLocalDate().equals(dateD)) {
            System.out.println("  " + d);
            trouve = true;
        }
    }

    if (!trouve) {
        System.out.println("  Aucun depot a cette date.");
    }
    }
    
    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {
    System.out.println("Depots de " + nom + " (" + tel + ") entre " + dateDeb + " et " + dateFin + " :");
    boolean trouve = false;

    for (int i = 0; i < nbreDepots; i++) {
        Depot d = tabDepots[i];
        if (d != null && d.getClient() != null && d.getDateD() != null) {
            Client c = d.getClient();
            LocalDate jourDepot = d.getDateD().toLocalDate();
            boolean memeClient = c.getNom().equals(nom) && c.getTel().equals(tel);
            boolean dansIntervalle = !jourDepot.isBefore(dateDeb) && !jourDepot.isAfter(dateFin);

            if (memeClient && dansIntervalle) {
                System.out.println("  " + d);
                trouve = true;
            }
        }
    }

    if (!trouve) {
        System.out.println("  Aucun depot trouvé pour ce client sur cette periode.");
    }
}
}


    







