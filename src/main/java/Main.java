/**
 * Classe principale du programme BankManager.
 * Crée une instance de chaque type de compte et accède à leurs attributs.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("          BankManager       ");
        System.out.println("========================================\n");

        // -------------------------------------------------------
        // 1. Création d'une instance de CheckingAccount (Compte Courant)
        // -------------------------------------------------------
        CheckingAccount compteCourant = new CheckingAccount();

        // Définir les attributs hérités account et balance
        compteCourant.account = "CC-001";
        compteCourant.balance = 2500.00;

        // Définir l'attribut spécifique à CheckingAccount
        compteCourant.limit = 500.00;

        // Lire et afficher les attributs account et balance
        System.out.println("--- Compte Courant ---");
        compteCourant.afficherInfo();
        System.out.println("  [Lecture directe] account = " + compteCourant.account);
        System.out.println("  [Lecture directe] balance = " + compteCourant.balance);

        // -------------------------------------------------------
        // 2. Création d'une instance de SavingsAccount (Compte Epargne)
        // -------------------------------------------------------
        SavingsAccount compteEpargne = new SavingsAccount();

        // Définir les attributs hérités account et balance
        compteEpargne.account = "CE-002";
        compteEpargne.balance = 10000.00;

        // Définir l'attribut spécifique à SavingsAccount
        compteEpargne.tauxInteret = 3.5;

        // Lire et afficher les attributs account et balance
        System.out.println("\n--- Compte Epargne ---");
        compteEpargne.afficherInfo();
        System.out.println("  [Lecture directe] account = " + compteEpargne.account);
        System.out.println("  [Lecture directe] balance = " + compteEpargne.balance);

        // -------------------------------------------------------
        // 3. Création d'une instance de COD (Certificat de Dépôt)
        // -------------------------------------------------------
        COD certificatDepot = new COD();

        // Définir les attributs hérités account et balance
        certificatDepot.account = "COD-003";
        certificatDepot.balance = 50000.00;

        // Définir l'attribut spécifique à COD
        certificatDepot.dureeEnMois = 24;

        // Lire et afficher les attributs account et balance
        System.out.println("\n--- Certificat de Depot (COD) ---");
        certificatDepot.afficherInfo();
        System.out.println("  [Lecture directe] account = " + certificatDepot.account);
        System.out.println("  [Lecture directe] balance = " + certificatDepot.balance);

        System.out.println("\n========================================");
        System.out.println("        Programme terminé             ");
        System.out.println("========================================");
    }
}