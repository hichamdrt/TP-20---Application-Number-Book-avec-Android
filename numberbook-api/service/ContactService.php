<?php // Ouvre le fichier PHP qui contient le service des contacts.
require_once __DIR__ . "/../config/Database.php"; // Charge la classe Database nécessaire pour se connecter à MySQL.

class ContactService // Déclare la classe qui regroupe les opérations SQL des contacts.
{ // Ouvre le bloc de la classe ContactService.
    private PDO $connection; // Stocke la connexion PDO utilisée par toutes les méthodes.
    private string $table = "contact"; // Stocke le nom de la table MySQL utilisée par le service.

    public function __construct() // Déclare le constructeur appelé quand le service est créé.
    { // Ouvre le bloc du constructeur.
        $database = new Database(); // Crée un objet Database pour préparer la connexion.
        $this->connection = $database->getConnection(); // Récupère et stocke la connexion PDO.
    } // Ferme le constructeur.

    public function insert(string $name, string $phone, string $source = "mobile"): bool // Déclare la méthode qui insère un contact.
    { // Ouvre le bloc de la méthode insert.
        $sql = "INSERT INTO {$this->table} (name, phone, source) VALUES (:name, :phone, :source)"; // Prépare la requête SQL avec des paramètres nommés.
        $statement = $this->connection->prepare($sql); // Prépare la requête pour éviter les injections SQL.
        $statement->bindValue(":name", $name); // Lie la valeur du nom au paramètre SQL.
        $statement->bindValue(":phone", $phone); // Lie la valeur du téléphone au paramètre SQL.
        $statement->bindValue(":source", $source); // Lie la valeur de la source au paramètre SQL.
        return $statement->execute(); // Exécute l'insertion et retourne true ou false.
    } // Ferme la méthode insert.

    public function getAll(): array // Déclare la méthode qui récupère tous les contacts.
    { // Ouvre le bloc de la méthode getAll.
        $sql = "SELECT id, name, phone, source, created_at FROM {$this->table} ORDER BY name ASC"; // Prépare la requête qui trie les contacts par nom.
        $statement = $this->connection->prepare($sql); // Prépare la requête SQL même sans paramètre pour garder une structure simple.
        $statement->execute(); // Exécute la requête de lecture.
        return $statement->fetchAll(PDO::FETCH_ASSOC); // Retourne tous les résultats sous forme de tableaux associatifs.
    } // Ferme la méthode getAll.

    public function search(string $keyword): array // Déclare la méthode qui recherche par nom ou téléphone.
    { // Ouvre le bloc de la méthode search.
        $sql = "SELECT id, name, phone, source, created_at FROM {$this->table} WHERE name LIKE :keyword OR phone LIKE :keyword ORDER BY name ASC"; // Prépare la recherche SQL avec LIKE.
        $statement = $this->connection->prepare($sql); // Prépare la requête pour protéger la valeur recherchée.
        $statement->bindValue(":keyword", "%" . $keyword . "%"); // Ajoute les caractères joker autour du mot-clé recherché.
        $statement->execute(); // Exécute la recherche dans MySQL.
        return $statement->fetchAll(PDO::FETCH_ASSOC); // Retourne les résultats sous forme de tableaux associatifs.
    } // Ferme la méthode search.
} // Ferme la classe ContactService.
