# NumberBook — Android (Java) + PHP/MySQL + Retrofit

NumberBook est un mini-projet pédagogique qui montre un flux complet **Android → API PHP → MySQL**.  
L’application lit les contacts du téléphone, les affiche dans une `RecyclerView`, les envoie vers une API distante avec Retrofit, puis permet une recherche distante par nom ou numéro.

---

## Fonctionnalités

### Android
- Demande de permission `READ_CONTACTS` (runtime).
- Lecture des contacts via `ContentResolver` et `ContactsContract`.
- Affichage de la liste dans une `RecyclerView`.
- Synchronisation des contacts vers le serveur via Retrofit (JSON).
- Recherche distante (nom / téléphone) via l’API.

### Backend
- API PHP (PDO) connectée à MySQL.
- Insertion d’un contact.
- Liste de tous les contacts.
- Recherche avec `LIKE` sur `name` et `phone`.

---

## Technologies

- Android Studio / Java
- RecyclerView
- Retrofit 2 + Gson
- PHP (PDO)
- MySQL (`utf8mb4`)

---

## Structure du projet

```text
NumberBook-main/
├── app/                  # Application Android
├── numberbook-api/       # Backend PHP
├── database.sql          # Script DB
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
numberbook-api/
├── config/Database.php
├── model/Contact.php
├── service/ContactService.php
└── api/
    ├── insertContact.php
    ├── getAllContacts.php
    └── searchContact.php
app/src/main/java/com/example/numberbook/
├── MainActivity.java
├── Contact.java
├── ApiResponse.java
├── ContactApi.java
├── RetrofitClient.java
└── ContactAdapter.java

Base de données (MySQL)
USE numberbook;
SHOW TABLES;
DESCRIBE contact;
SELECT * FROM contact;
```
<img width="184" height="312" alt="Capture d’écran 2026-05-22 154119" src="https://github.com/user-attachments/assets/89406d4e-3b35-4600-9abf-52e234aa2f83" />
<img width="1536" height="2752" alt="remplacer_Med_Ted_par_HICHAM_202605221545" src="https://github.com/user-attachments/assets/52e59dcb-5a22-4f57-9e97-5965826e0821" />


