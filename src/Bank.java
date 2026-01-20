import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bank {
    private String nomDeBank;
    private String adress;
    private List<Client> client;
    private List<Account> account;
    static Scanner scanner = new Scanner(System.in);

    public Bank(String nomDeBank, String adress) {
        this.nomDeBank = nomDeBank;
        this.adress = adress;
        this.client = new ArrayList<>();
        this.account = new ArrayList<>();
    }

    public String getNomDeBank() {
        return nomDeBank;
    }

    public void setNomDeBank(String nomDeBank) {
        this.nomDeBank = nomDeBank;
    }

    public String getAdress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public List<Client> getClient() {
        return client;
    }

    public void setClient(List<Client> client) {
        this.client = client;
    }

    public List<Account> getAccount() {
        return account;
    }

    public void setAccount(List<Account> account) {
        this.account = account;
    }

    public void AfficherLesComptes(){
        if (account.isEmpty()){
            System.out.println("Aucun Compte bancaire.");
        }
        for (Account a : account){
            System.out.println("Numéro de compte :" + a.getNbAccount() +
                    " solde : " + a.getSolde() + " Type De Compte : " + a.getTypeCompte());
        }
    }
    public void AjouterClient(Client c){
        if (c != null) {
            client.add(c);
            System.out.println("Ajouter avec success.");
        }else{
            System.out.println("Saisir les donnes.");
        }
    }

    public void CreationDeCompteBancaire(Account compte) {
        account.add(compte);
    }

    public void consulterSolde(String numeroCompte) {
        for (Account c : account) {
            if (c.getNbAccount().equals(numeroCompte)) {
                System.out.println("Solde: " + c.getSolde());
                return;
            }
        }
        System.out.println("Compte introuvable !");
    }

    public Client getClientByNumero(int numeroClient) {
        for (Client c : client) {
            if (c.getNbClient() == numeroClient) {
                return c;
            }
        }
        return null;
    }

    public void Deposer(String accNum, double montant) {
        for (Account a : account) {
            if (accNum.equals(a.getNbAccount())) {
                if (montant > 0){
                    double nouveauSolde = a.getSolde() + montant;
                    a.setSolde(nouveauSolde);
                    System.out.println("Deposer Avec Success.");
                    System.out.println("Nouveau solde : " + a.getSolde());
                }else {
                System.out.println("Dépôt réussi.");
                }
            }else {
                System.out.println("Account n'est pas exists");
            }
                return;
        }

    }
    public void Retrait(String accNum, double montant) {
        for (Account a : account) {
            if (accNum.equals(a.getNbAccount())) {
                if (montant > 0 && montant < a.getSolde()){
                    double nouveauSolde = a.getSolde() - montant;
                    a.setSolde(nouveauSolde);
                    System.out.println("Retrait Avec Success.");
                    System.out.println("Nouveau solde : " + a.getSolde());
                }else {
                    System.out.println("Retrait reussi.");
                }
            }else {
                System.out.println("Account n'est pas exists");
            }
                return;
        }

    }

    public void supprimerUnCompte() {
        System.out.print("Donner le numéro du compte : ");
        String numCompte = scanner.next();

        for (Account a : account) {
            if (numCompte.equals(a.getNbAccount())) {
                account.remove(a);
                System.out.println("Compte supprime avec succes.");
                return;
            }
        }

        System.out.println("Compte n'existe pas !");
    }

    public void creerCompteEpargne(String numeroCompte, double solde, Client client, double tauxInteret) {
        SavingsAccount compte = new SavingsAccount(numeroCompte, solde, client, tauxInteret);

        account.add(compte);

        System.out.println("Compte epargne cree avec succes pour le client " + client.getNomComplet());
    }

}
