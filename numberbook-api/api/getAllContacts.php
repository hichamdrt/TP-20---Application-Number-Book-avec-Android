<?php // Ouvre le fichier PHP de l'endpoint de lecture complète.
header("Content-Type: application/json; charset=utf-8"); // Indique que la réponse sera du JSON en UTF-8.
require_once __DIR__ . "/../service/ContactService.php"; // Charge le service qui récupère les contacts.

try { // Ouvre un bloc try pour gérer les erreurs serveur.
    $service = new ContactService(); // Crée le service des contacts.
    $result = $service->getAll(); // Récupère tous les contacts depuis MySQL.
    echo json_encode($result); // Envoie directement le tableau de contacts en JSON.
} catch (Exception $exception) { // Attrape une erreur éventuelle de connexion ou de requête.
    http_response_code(500); // Retourne le code HTTP 500 pour erreur serveur.
    echo json_encode([]); // Envoie un tableau vide pour garder une réponse JSON valide.
} // Ferme le bloc try/catch.
