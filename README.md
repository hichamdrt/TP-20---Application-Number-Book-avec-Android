# NumberBook

NumberBook est un laboratoire éducatif Android Java + PHP/MySQL. L'application lit les contacts du téléphone, les affiche dans une `RecyclerView`, les envoie vers une API PHP avec Retrofit, puis permet une recherche distante par nom ou numéro.

## Objectif

Créer un projet simple pour comprendre la chaîne complète : permission Android, lecture avec `ContentResolver`, affichage avec `RecyclerView`, appel réseau avec Retrofit, API PHP, PDO, et stockage MySQL.

## Technologies utilisées

- Android Java avec `AppCompatActivity`
- Android `ContentResolver` et `ContactsContract`
- `RecyclerView`
- Retrofit 2.11.0 avec Gson
- PHP avec PDO
- MySQL avec encodage `utf8mb4`

## Structure de la base de données

Le fichier `database.sql` crée la base `numberbook` et la table `contact`.

Champs principaux :

- `id` : identifiant automatique.
- `name` : nom du contact.
- `phone` : numéro du contact.
- `source` : origine du contact, par défaut `mobile`.
- `created_at` : date d'insertion automatique.

## Structure backend

```text
numberbook-api/
├── config/
│   └── Database.php
├── model/
│   └── Contact.php
├── service/
│   └── ContactService.php
└── api/
    ├── insertContact.php
    ├── getAllContacts.php
    └── searchContact.php
```

`Database.php` ouvre une connexion PDO. `ContactService.php` contient les requêtes SQL. Les fichiers dans `api/` retournent du JSON pour Android ou Postman.

## Structure Android

Les fichiers Java sont dans `app/src/main/java/com/example/numberbook/`.

- `MainActivity.java` : gère l'écran, la permission, la lecture des contacts, la synchronisation et la recherche.
- `Contact.java` : modèle de contact.
- `ApiResponse.java` : modèle de réponse JSON pour l'insertion.
- `ContactApi.java` : interface Retrofit.
- `RetrofitClient.java` : configuration Retrofit.
- `ContactAdapter.java` : adaptateur `RecyclerView`.

## Permissions

`READ_CONTACTS` est nécessaire pour lire les contacts du téléphone. C'est une permission sensible, donc Android demande l'accord explicite de l'utilisateur à l'exécution.

`INTERNET` est nécessaire pour envoyer les contacts vers l'API PHP et rechercher les contacts distants.

## Retrofit

Retrofit transforme les méthodes Java de `ContactApi.java` en requêtes HTTP. Le convertisseur Gson transforme automatiquement les objets Java en JSON et le JSON en objets Java.

Important : dans `RetrofitClient.java`, remplacez `192.168.1.10` par l'adresse IP réelle de votre serveur backend.

## ContentResolver

`ContentResolver` lit les contacts fournis par Android via `ContactsContract.CommonDataKinds.Phone.CONTENT_URI`. L'application récupère le nom avec `DISPLAY_NAME` et le numéro avec `NUMBER`.

## RecyclerView

`RecyclerView` affiche la liste des contacts. `ContactAdapter` utilise `android.R.layout.simple_list_item_2` pour montrer le nom sur la première ligne et le numéro sur la deuxième ligne.

## Tests

1. Vérifier que MySQL contient la base `numberbook` et la table `contact`.
2. Tester `getAllContacts.php` dans le navigateur.
3. Tester `searchContact.php?keyword=ali` dans le navigateur.
4. Tester `insertContact.php` avec Postman en méthode POST et ce JSON :

```json
{
  "name": "Ali",
  "phone": "+212600000000"
}
```

5. Lancer l'application Android depuis Android Studio.
6. Cliquer sur `Charger les contacts`.
7. Accepter la permission `READ_CONTACTS`.
8. Cliquer sur `Synchroniser vers le serveur`.
9. Rechercher par nom ou par numéro.

## Problèmes fréquents

- Si Android ne contacte pas le serveur, vérifier l'adresse IP dans `RetrofitClient.java`.
- Si l'API retourne une erreur, vérifier que MySQL est démarré.
- Si la table est introuvable, importer `database.sql`.
- Si la recherche retourne `[]`, vérifier que des contacts ont été insérés.
- Si le téléphone et le serveur ne communiquent pas, vérifier qu'ils sont sur le même réseau local.

## Sécurité et bonnes pratiques

- Normaliser les numéros de téléphone avant insertion pour éviter les formats incohérents.
- Éviter les doublons avec une règle métier ou une contrainte SQL adaptée.
- Utiliser des requêtes préparées pour réduire les risques d'injection SQL.
- Ne pas stocker de données sensibles sans consentement clair.
- Expliquer à l'utilisateur pourquoi `READ_CONTACTS` est une permission sensible.
- Utiliser HTTPS dans un vrai projet au lieu de HTTP.
- Ne pas exposer les erreurs de base de données en production.

## Avertissement Gradle

Ne pas lancer automatiquement les commandes Gradle pour ce laboratoire. Les dépendances ont été ajoutées uniquement en modifiant les fichiers.


execution:



<img width="418" height="845" alt="Capture d&#39;écran 2026-05-08 143918" src="https://github.com/user-attachments/assets/8e431cdc-6763-42ef-82a0-cf1548ecd848" />
<img width="421" height="846" alt="Capture d&#39;écran 2026-05-08 144041" src="https://github.com/user-attachments/assets/6d872fc9-241d-4ad4-a2c0-975f161cd0d1" />
<img width="415" height="862" alt="Capture d&#39;écran 2026-05-08 143927" src="https://github.com/user-attachments/assets/f3cdc74b-fb0d-4eab-8ae3-e35c66cd29a4" />



