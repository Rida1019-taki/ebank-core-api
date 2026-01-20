import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Bank bank = new Bank("E-BANK" , "Oued Zem , MA");


    public static void menu() {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Afficher les comptes.");
            System.out.println("2. Ajouter un client.");
            System.out.println("3. Cree un compte bancaire.");
            System.out.println("4. Consulter le solde.");
            System.out.println("5. Déposer de l’argent.");
            System.out.println("6. Retirer de l’argent.");
            System.out.println("7. Supprimer un compte.");
            System.out.println("8. Compte épargne.");
            System.out.println("0. Quitter.");
            System.out.print("Entrez votre choix : ");
        }
    public static void main(String[] args) {
            String choice;
            while (true){
                menu();
                choice = scanner.next();
                switch (choice){
                    case "1":
                        bank.AfficherLesComptes();
                        break;
                    case "2":
                        System.out.println("ID Client :");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Nom de Client :");
                        String nom = scanner.next();
                        scanner.nextLine();
                        System.out.println("Numero de Client :");
                        int num = scanner.nextInt();
                        scanner.nextLine();
                        if (id > 0 && !nom.isEmpty() && num > 0) {
                            Client c = new Client(id, nom, num);
                            bank.AjouterClient(c);
                        } else {
                            System.out.println("Veuillez saisir des donnees valides.");
                        }
                        break;
                    case "3":
                        System.out.print("Numero Client : ");
                        int nc = scanner.nextInt();
                        scanner.nextLine();

                        Client cl = bank.getClientByNumero(nc);
                        if (cl != null) {
                            System.out.print("Numéro Compte : ");
                            String numCompte = scanner.nextLine();

                            System.out.print("Solde initial : ");
                            double solde = scanner.nextDouble();

                            bank.CreationDeCompteBancaire(new Account(numCompte, solde, cl));
                        } else {
                            System.out.println("Client inexistant !");
                        }

                        break;
                    case "4":
                        System.out.print("Numero Compte : ");
                        String ncpt = scanner.next();
                        bank.consulterSolde(ncpt);
                        break;
                    case "5":
                        System.out.println("Donner Numero Compte : ");
                        String numCompte = scanner.next();
                        System.out.println("Donner Montant : ");
                        double montant = scanner.nextDouble();
                        bank.Deposer(numCompte , montant);
                        break;
                    case "6":
                        System.out.println("Donner Numero Compte : ");
                        String numCompteDeClient = scanner.next();
                        System.out.println("Donner Montant : ");
                        double montantDeLargent = scanner.nextDouble();
                        bank.Retrait(numCompteDeClient , montantDeLargent);
                        break;
                    case "7":
                        bank.supprimerUnCompte();
                        break;
                    case "8":
                        System.out.print("Numero Client : ");
                        int nce = scanner.nextInt();
                        scanner.nextLine();
                        Client clientE = bank.getClientByNumero(nce);
                        if (clientE != null) {
                            System.out.print("Numero Compte : ");
                            String numE = scanner.nextLine();
                            System.out.print("Solde initial : ");
                            double soldeE = scanner.nextDouble();
                            scanner.nextLine();
                            System.out.print("Taux d'interet (ex: 0.03) : ");
                            double taux = scanner.nextDouble();
                            scanner.nextLine();

                            bank.creerCompteEpargne(numE, soldeE, clientE, taux);
                            System.out.println("Compte epargne cree ! ");
                        } else {
                            System.out.println("Client introuvable !");
                        }
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Choix invalide.");
                }
            }
    }
}