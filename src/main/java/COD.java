/**
 * Classe représentant un Certificat de Dépôt (COD - Certificate of Deposit).
 * Hérite de BankAccount et ajoute une durée de placement en mois.
 */
public class COD extends BankAccount {

    // Durée du certificat de dépôt (en mois)
    int dureeEnMois;

    /**
     * Constructeur par défaut.
     * Initialise la durée à 0 mois.
     */
    public COD() {
        // Appel du constructeur parent BankAccount
        super();
        this.dureeEnMois = 0;
    }

    /**
     * Constructeur avec paramètres.
     * @param account       le numéro de compte (hérité)
     * @param balance       le solde initial (hérité)
     * @param dureeEnMois   la durée du certificat en mois
     */
    public COD(String account, double balance, int dureeEnMois) {
        // Initialisation des attributs hérités via le constructeur parent
        super(account, balance);
        this.dureeEnMois = dureeEnMois;
    }

    /**
     * Affiche les informations du certificat de dépôt,
     * incluant les infos héritées de BankAccount.
     */
    @Override
    public void afficherInfo() {
        System.out.println("  [Certificat de Depot (COD)]");
        // Appel de la méthode parent pour afficher account et balance
        super.afficherInfo();
        System.out.println("  Durée placement  : " + dureeEnMois + " mois");
    }
}