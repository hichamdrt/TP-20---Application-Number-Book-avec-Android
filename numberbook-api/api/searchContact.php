<?php // Ouvre le fichier PHP de l'endpoint de recherche.
header("Content-Type: application/json; charset=utf-8"); // Indique que la réponse sera du JSON en UTF-8.
require_once __DIR__ . "/../service/ContactService.php"; // Charge le service qui recherche les contacts.

if (!isset($_GET["keyword"]) || trim($_GET["keyword"]) === "") { // Vérifie que le paramètre keyword existe et n'est pas vide.
    echo json_encode([]); // Retourne un tableau vide si aucun mot-clé n'est fourni.
    exit; // Arrête le script car aucune recherche ne doit être lancée.
} // Ferme le test du mot-clé.

try { // Ouvre un bloc try pour gérer les erreurs serveur.
    $keyword = trim($_GET["keyword"]); // Nettoie les espaces autour du mot-clé recherché.
    $service = new ContactService(); // Crée le service des contacts.
    $result = $service->search($keyword); // Recherche les contacts par nom ou numéro.
    echo json_encode($result); // Envoie les résultats de recherche en JSON.
} catch (Exception $exception) { // Attrape une erreur éventuelle de connexion ou de requête.
    http_response_code(500); // Retourne le code HTTP 500 pour erreur serveur.
    echo json_encode([]); // Envoie un tableau vide pour garder une réponse JSON valide.
} // Ferme le bloc try/catch.
