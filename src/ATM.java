import java.util.List;
import java.util.Scanner;

public class ATM {
    List<Account> clients = List.of(
            new Account(1, "MARTIN", "Pierre", "FR48 1358", 1234, 10000),
            new Account(2, "BERNARD", "Sylvain", "FR48 1982", 6685, 200));
    Account authenticatedClient;
    static Scanner scanner = new Scanner(System.in);

    public static int readInt() {
        return readInt("Entrez un nombre");
    }

    public static int readInt(String prompt) throws NumberFormatException {
        System.out.print(prompt);
        String input = scanner.nextLine();
        int result = Integer.parseInt(input);
        return result;
    }

    public static void main(String[] args) {
        ATM atm = new ATM();
        boolean quit = false;
        boolean auth = atm.authentication();
        while (!quit && auth) {
            int menu = 0;
            System.out.println("Menu Principal, quelle action voulez-vous effectuer ?");
            System.out.println("1 - Voir votre solde.");
            System.out.println("2 - Retirer de l'argent.");
            System.out.println("3 - Déposer de l'argent.");
            System.out.println("4 - Effectuer un virement.");
            System.out.println("5 - Quitter.");
            try {
                menu = readInt("Votre option : ");
                switch (menu) {
                    case 1:
                        atm.seeMoney();
                        break;
                    case 2:
                        atm.withdrawMoney();
                        break;
                    case 3:
                        atm.depositMoney();
                        break;
                    case 4:
                        atm.payment();
                        break;
                    case 5:
                        quit = atm.quit();
                        System.out.println("Merci d'avoir utilisé notre service, à bientôt !");
                        break;
                    default:
                        System.err.println("Erreur, veuillez saisir un entier entre 1 et 5");
                }
            } catch (NumberFormatException e) {
                System.err.println("Erreur de saisie");
            }
        }
        scanner.close();
    }

    public boolean authentication() {
        int id = readInt("Entrez votre carte et saisissez son numero : ");
        for (int i = 0; i < clients.size(); i++) {
            Account client = clients.get(i);
            if (client.card_number == id) {
                Integer secretPin = client.pin;
                for (int nbEssais = 2; nbEssais >= 0; nbEssais--) {
                    int pin = readInt("Saisissez votre code PIN : ");
                    if (pin != secretPin) {
                        System.err.println("Erreur, il vous reste " + nbEssais + " essais.");
                    } else {
                        authenticatedClient = client;
                        System.out.println(
                                "Bienvenue " + authenticatedClient.last_name + " " + authenticatedClient.first_name);
                        return true;
                    }
                }
                System.err.println("Carte avalée.");
                return false;
            }
        }
        System.err.println("Identifiant inconnu.");
        scanner.close();
        return false;
    }

    public void seeMoney() {
        System.out.println("Votre solde : " + authenticatedClient.money + " euro(s).");
    }

    public void withdrawMoney() {
        int withdraw = readInt("Combien d'argent souhaitez vous retirer ?");
        boolean isValid = false;
        while (!isValid) {
            if (withdraw < 0 || withdraw > 500 || withdraw > authenticatedClient.money) {
                isValid = false;
                if (withdraw < 0){
                    withdraw = readInt("Erreur, Vous essayez de retirer un montant négatif, entrez un montant valide");
                } else if (withdraw > 500){
                    withdraw = readInt(
                    "Erreur, la banque autorise un retrait maximum de 500 euro(s), entrez un montant autorisé.");
                } else {
                    withdraw = readInt("Erreur, vous possedez " + authenticatedClient.money
                    + " euro(s), vous ne pouvez pas retirer " + withdraw + " euro(s), entrez un montant retirable");
                }
            } else {
                isValid = true;
            }
        }
        authenticatedClient.money -= withdraw;
        System.out.println(
                "Retrait effectué, il vous reste " + authenticatedClient.money + " euro(s) sur votre compte.");
    }

    public void depositMoney() {
        int deposit = readInt("Combien d'argent souhaitez vous déposer ?");
        while (deposit < 0) {
            deposit = readInt("Erreur, Vous essayez de déposer un montant négatif, entrez un nombre positif.");
        }
        authenticatedClient.money += deposit;
        System.out.println("Dépôt effectué, il vous reste " + authenticatedClient.money + " euro(s) sur votre compte.");
    }

    public void payment() {
        Account client = null;
        System.out.println("Quel est l'IBAN du destinaiaire ?");
        String iban = scanner.nextLine();
        for (int i = 0; i < clients.size(); i++) {
            client = clients.get(i);
            if (client.iban.equals(iban)) {
                System.out.println("Client détecté.");
                break;
            }
            if (i == clients.size() - 1) {
                System.err.println("Identifiant inconnu.");
                return;
            }
        }
        int virement = readInt("Quel est le montant du virement ?");
        boolean isValid = false;
        while (!isValid) {
            if (virement < 0 || virement > 500 || virement > authenticatedClient.money) {
                isValid = false;
                if (virement < 0){
                    virement = readInt("Erreur, Vous essayez de virer un montant négatif, entrez un montant positif.");
                } else if (virement > 500){
                    virement = readInt(
                    "Erreur, la banque autorise un virement maximum de 500 euro(s), entrez un montant autorisé.");
                } else {
                    virement = readInt("Erreur, vous possedez " + authenticatedClient.money
                    + " euro(s), vous ne pouvez pas faire un viremet de " + virement + " euro(s), entrez un montant correct");
                }
            } else {
                isValid = true;
            }
        }    
        client.money += virement;
        authenticatedClient.money -= virement;
        System.out.println(
                "Virement de " + virement + " euro(s) effectué à " + client.last_name + " " + client.first_name + ".");
    }

    public boolean quit() {
        return true;
    }
}
