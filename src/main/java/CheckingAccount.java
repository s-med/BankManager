/**
 * Classe représentant un compte courant (Checking Account).
 * Hérite de BankAccount et ajoute un attribut de limite de découvert.
 */
public class CheckingAccount extends BankAccount {

    // Limite de découvert autorisée sur le compte courant
    double limit;

    /**
     * Constructeur par défaut.
     * Initialise la limite à 0.
     */
    public CheckingAccount() {
        // Appel du constructeur parent BankAccount
        super();
        this.limit = 0.0;
    }

    /**
     * Constructeur avec paramètres.
     * @param account  le numéro de compte (hérité)
     * @param balance  le solde initial (hérité)
     * @param limit    la limite de découvert autorisée
     */
    public CheckingAccount(String account, double balance, double limit) {
        // Initialisation des attributs hérités via le constructeur parent
        super(account, balance);
        this.limit = limit;
    }

    /**
     * Affiche les informations du compte courant,
     * incluant les infos héritées de BankAccount.
     */
    @Override
    public void afficherInfo() {
        System.out.println("  [Compte Courant]");
        // Appel de la méthode parent pour afficher account et balance
        super.afficherInfo();
        System.out.println("  Limite découvert : " + limit + " €");
    }
}