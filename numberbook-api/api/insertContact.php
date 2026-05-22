<?php // Ouvre le fichier PHP de l'endpoint d'insertion.
header("Content-Type: application/json; charset=utf-8"); // Indique que la réponse sera du JSON en UTF-8.
require_once __DIR__ . "/../service/ContactService.php"; // Charge le service qui gère les contacts en base de données.

if ($_SERVER["REQUEST_METHOD"] !== "POST") { // Vérifie que la requête utilise bien la méthode POST.
    http_response_code(405); // Retourne le code HTTP 405 pour méthode non autorisée.
    echo json_encode(["success" => false, "message" => "Méthode non autorisée"]); // Envoie une erreur JSON simple.
    exit; // Arrête le script après l'erreur.
} // Ferme le test de méthode HTTP.

$json = file_get_contents("php://input"); // Lit le corps JSON brut envoyé par Retrofit ou Postman.
$data = json_decode($json, true); // Convertit le JSON en tableau associatif PHP.

if (!isset($data["name"]) || !isset($data["phone"])) { // Vérifie que le nom et le téléphone existent dans le JSON.
    http_response_code(400); // Retourne le code HTTP 400 pour requête incorrecte.
    echo json_encode(["success" => false, "message" => "Nom et téléphone obligatoires"]); // Envoie un message d'erreur JSON.
    exit; // Arrête le script car les données sont incomplètes.
} // Ferme le test des champs obligatoires.

try { // Ouvre un bloc try pour gérer les erreurs PDO proprement.
    $service = new ContactService(); // Crée le service des contacts.
    $source = $data["source"] ?? "mobile"; // Utilise la source reçue ou mobile par défaut.
    $service->insert($data["name"], $data["phone"], $source); // Insère le contact dans la base de données.
    echo json_encode(["success" => true, "message" => "Contact inséré avec succès"]); // Retourne le message de réussite demandé.
} catch (Exception $exception) { // Attrape une erreur éventuelle de connexion ou de requête SQL.
    http_response_code(500); // Retourne le code HTTP 500 pour erreur serveur.
    echo json_encode(["success" => false, "message" => "Erreur serveur"]); // Envoie une erreur générique sans exposer les détails SQL.
} // Ferme le bloc try/catch.
