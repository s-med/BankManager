BankManager est une application Java qui met en pratique le concept d'héritage. Le projet s'articule autour d'une classe de base, BankAccount, dont dérivent trois types de comptes spécifiques : CheckingAccount (compte courant), SavingsAccount (compte épargne) et COD (certificat de dépôt).

Parcours du projet
Le développement a été structuré étape par étape pour construire une hiérarchie de classes cohérente :

J'ai commencé par créer la classe parente BankAccount pour gérer le numéro de compte et le solde.

Ensuite, j'ai ajouté la classe CheckingAccount qui introduit la notion de limite de découvert.

La classe SavingsAccount a été intégrée pour gérer un taux d'intérêt spécifique.

J'ai également ajouté la classe COD pour les placements avec une durée fixe.

Pour tester l'ensemble, la méthode principale crée des instances de chaque compte et affiche leurs informations.

Enfin, le projet a été configuré avec Gradle et Docker pour faciliter la compilation et le déploiement.

Environnement technique
Le projet utilise Java 21 pour profiter des dernières fonctionnalités du langage. La gestion du build est confiée à Gradle 8.5. Pour garantir une exécution identique partout, un Dockerfile permet de créer une image du programme.

Comment utiliser le programme
Pour compiler et lancer l'application avec Gradle, utilisez les commandes suivantes dans votre terminal :
./gradlew jar puis java -jar build/libs/BankManager.jar.

Avec Docker, vous pouvez construire l'image avec docker build -t bank-manager . et l'exécuter via docker run bank-manager.

Ce que le programme affiche
Une fois lancé, le programme simule la création de plusieurs comptes. Il affiche pour chacun le numéro de compte et le solde (issus de la classe parente), ainsi que les attributs spécifiques (découvert, taux ou durée) propres à chaque type de compte. Cela permet de vérifier visuellement que l'héritage et l'accès aux données fonctionnent correctement.

Organisation des fichiers
Les fichiers Java se trouvent dans le dossier src/main/java/.

Le fichier BankAccount.java contient la logique commune.

Les classes filles (CheckingAccount, SavingsAccount, COD) étendent cette logique.

Main.java sert de point d'entrée pour l'exécution.

La configuration technique est regroupée dans build.gradle et le Dockerfile.