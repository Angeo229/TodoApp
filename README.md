# TodoApp – Application de gestion des tâches

## 1. Présentation du projet

TodoApp est une application mobile Android développée dans le cadre d'un travail pratique en programmation Android.

Elle permet à un utilisateur de créer, consulter, organiser et suivre ses tâches quotidiennes. Les informations sont enregistrées localement dans une base de données SQLite afin de les conserver même après la fermeture de l'application.

## 2. Objectifs du projet

L'objectif principal est de concevoir une application mobile simple et pratique permettant de gérer des tâches.

Les objectifs spécifiques sont :
- Ajouter de nouvelles tâches.
- Afficher la liste des tâches enregistrées.
- Consulter les détails d'une tâche.
- Modifier le statut d'une tâche.
- Cocher ou décocher une tâche pour indiquer son état.
- Supprimer une tâche.
- Enregistrer les données dans une base de données SQLite.

## 3. Technologies utilisées

- **Langage de programmation :** Kotlin
- **Environnement de développement :** Android Studio
- **Interfaces utilisateur :** XML
- **Base de données :** SQLite
- **Système d'exploitation cible :** Android

## 4. Fonctionnalités de l'application

### 4.1. Écran principal
- Affichage de la liste des tâches.
- Accès à l'ajout d'une nouvelle tâche.
- Affichage du titre, de la date limite et du statut.
- Case à cocher pour marquer une tâche comme terminée.
- Possibilité de supprimer une tâche.

### 4.2. Écran d'ajout d'une tâche
- Saisie du titre.
- Saisie de la description.
- Sélection de la date limite.
- Choix du statut.
- Enregistrement ou annulation.

### 4.3. Écran des détails
- Affichage du titre de la tâche.
- Affichage de la description.
- Affichage de la date limite.
- Affichage du statut.
- Modification du statut de la tâche.

## 5. Organisation du projet

Les principaux fichiers du projet sont :

|-----------------------------|------------------------------------------------------|
|          Fichier            |                       Rôle                           |
|-----------------------------|------------------------------------------------------|
|  MainActivity.kt            | Gère l'écran principal et l'affichage des tâches     |
|-----------------------------|------------------------------------------------------|
|  AjoutTacheActivity.kt      | Gère l'ajout de nouvelles tâches                     |
|-----------------------------|------------------------------------------------------|
|  DetailsTacheActivity.kt    | Affiche les détails et permet de modifier le statut  |
|-----------------------------|------------------------------------------------------|
|  DatabaseHelper.kt          | Gère la création et les opérations sur la base SQLite|
|-----------------------------|------------------------------------------------------|
|  Tache.kt                   | Définit le modèle de données d'une tâche             |
|-----------------------------|------------------------------------------------------|
|  activity_main.xml          | Définit l'interface principale                       |
|-----------------------------|------------------------------------------------------|
|  activity_ajout_tache.xml   | Définit l'interface d'ajout                          |
|-----------------------------|------------------------------------------------------|
|  activity_details_tache.xml | Définit l'interface des détails                      |
|-----------------------------|------------------------------------------------------|
|  strings.xml                | Contient les textes de l'application                 |
|-----------------------------|------------------------------------------------------|
|  arrays.xml                 | Contient les différents statuts disponibles          |
|-----------------------------|------------------------------------------------------|

## 6. Base de données

L'application utilise SQLite pour stocker les tâches localement.

La table utilisée est `taches`.

Elle contient les champs suivants :

|-------------|----------|---------------------------------|
|    Champ    |   Type   |           Description           |
|-------------|----------|---------------------------------|
| id          | INTEGER  | Identifiant unique de la tâche  |
|-------------|----------|---------------------------------|
| titre       | TEXT     | Titre de la tâche               |
|-------------|----------|---------------------------------|
| description | TEXT     | Description de la tâche         |
|-------------|----------|---------------------------------|
| date_limite | TEXT     | Date limite de réalisation      |
|-------------|----------|---------------------------------|
| statut      | TEXT     | État actuel de la tâche         |
|-------------|----------|---------------------------------|

Les statuts disponibles sont :
- À faire
- En cours
- Terminée

## 7. Installation et exécution

Pour installer et exécuter le projet :

1. Installer Android Studio.
2. Télécharger ou cloner le dépôt GitHub.
3. Ouvrir le projet dans Android Studio.
4. Attendre la synchronisation de Gradle.
5. Connecter un téléphone Android ou démarrer un émulateur.
6. Cliquer sur le bouton Run pour lancer l'application.

## 8. Utilisation

1. Ouvrir l'application TodoApp.
2. Accéder à l'écran d'ajout.
3. Remplir les informations de la tâche.
4. Enregistrer la tâche.
5. Consulter ses détails si nécessaire.
6. Modifier son statut ou utiliser la case à cocher.
7. Supprimer la tâche lorsqu'elle n'est plus nécessaire.

## 9. Conclusion

La réalisation de TodoApp a permis de mettre en pratique plusieurs notions de programmation Android, notamment l'utilisation de Kotlin, la conception d'interfaces XML, la navigation entre plusieurs activités et la gestion d'une base de données SQLite.

Ce projet constitue une première expérience pratique dans le développement d'applications mobiles Android.

## Vidéo de présentation

La vidéo ci-dessous présente le fonctionnement de l'application TodoApp, ses différentes interfaces, l'organisation du code et le mécanisme de mise à jour du statut des tâches.

[Regarder la vidéo de présentation de TodoApp](https://drive.google.com/file/d/16EZsAwgS8anwlPLgCu8UPZDIJe8mc5xG/view?usp=drive_link)
