<?php // Ouvre le fichier PHP qui contient le modèle Contact.
class Contact // Déclare une classe simple représentant un contact.
{ // Ouvre le bloc de la classe Contact.
    public int $id; // Stocke l'identifiant du contact venant de la base de données.
    public string $name; // Stocke le nom du contact.
    public string $phone; // Stocke le numéro de téléphone du contact.
    public string $source; // Stocke l'origine du contact, par exemple mobile.
    public string $created_at; // Stocke la date de création du contact.
} // Ferme la classe Contact.
