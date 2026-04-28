/**
 * Classe de base représentant un compte bancaire générique.
 * Toutes les classes de comptes spécifiques héritent de cette classe.
 */
public class BankAccount {

    // Numéro unique du compte bancaire
    String account;

    // Solde actuel du compte
    double balance;

    /**
     * Constructeur par défaut.
     * Initialise le compte avec des valeurs vides.
     */
    public BankAccount() {
        this.account = "";
        this.balance = 0.0;
    }

    /**
     * Constructeur avec paramètres.
     * @param account  le numéro de compte
     * @param balance  le solde initial
     */
    public BankAccount(String account, double balance) {
        this.account = account;
        this.balance = balance;
    }

    /**
     * Affiche les informations de base du compte.
     */
    public void afficherInfo() {
        System.out.println("  Numéro de compte : " + account);
        System.out.println("  Solde            : " + balance + " €");
    }
}
