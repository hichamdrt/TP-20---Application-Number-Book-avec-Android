<?php // Ouvre le fichier PHP qui contient la classe de connexion à MySQL.
class Database // Déclare la classe Database responsable de la connexion PDO.
{ // Ouvre le bloc de la classe Database.
    private string $host = "localhost"; // Définit le nom du serveur MySQL local.
    private string $database = "numberbook"; // Définit le nom de la base de données utilisée par le projet.
    private string $username = "root"; // Définit l'utilisateur MySQL utilisé en environnement local.
    private string $password = ""; // Définit le mot de passe MySQL vide utilisé par défaut en local.
    private string $charset = "utf8mb4"; // Définit l'encodage pour bien gérer les accents et caractères spéciaux.

    public function getConnection(): PDO // Déclare une méthode qui retourne une connexion PDO.
    { // Ouvre le bloc de la méthode getConnection.
        $dsn = "mysql:host={$this->host};dbname={$this->database};charset={$this->charset}"; // Construit la chaîne de connexion PDO.
        $options = [ // Ouvre le tableau des options PDO.
            PDO::ATTR_ERRMODE => PDO::ERRMODE_EXCEPTION, // Active les exceptions PDO en cas d'erreur SQL.
            PDO::ATTR_DEFAULT_FETCH_MODE => PDO::FETCH_ASSOC, // Retourne les résultats sous forme de tableaux associatifs.
        ]; // Ferme le tableau des options PDO.
        return new PDO($dsn, $this->username, $this->password, $options); // Crée et retourne la connexion PDO.
    } // Ferme la méthode getConnection.
} // Ferme la classe Database.
