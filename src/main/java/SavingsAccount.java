/**
 * Classe représentant un compte d'épargne (Savings Account).
 * Hérite de BankAccount et ajoute un taux d'intérêt annuel.
 */
public class SavingsAccount extends BankAccount {

    // Taux d'intérêt annuel appliqué au compte d'épargne (en pourcentage)
    double tauxInteret;

    /**
     * Constructeur par défaut.
     * Initialise le taux d'intérêt à 0.
     */
    public SavingsAccount() {
        // Appel du constructeur parent BankAccount
        super();
        this.tauxInteret = 0.0;
    }

    /**
     * Constructeur avec paramètres.
     * @param account       le numéro de compte (hérité)
     * @param balance       le solde initial (hérité)
     * @param tauxInteret   le taux d'intérêt annuel en %
     */
    public SavingsAccount(String account, double balance, double tauxInteret) {
        // Initialisation des attributs hérités via le constructeur parent
        super(account, balance);
        this.tauxInteret = tauxInteret;
    }

    /**
     * Affiche les informations du compte d'épargne,
     * incluant les infos héritées de BankAccount.
     */
    @Override
    public void afficherInfo() {
        System.out.println("  [Compte Epargne]");
        // Appel de la méthode parent pour afficher account et balance
        super.afficherInfo();
        System.out.println("  Taux d'intérêt   : " + tauxInteret + " %");
    }
}