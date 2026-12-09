# SOS Intervention

## 1. Présentation du projet

SOS Intervention est une application Android développée en Java dans le cadre d'un projet universitaire.

Elle permet de consulter une liste d'experts spécialisés dans différents domaines d'intervention.

## 2. Fonctionnalités principales

- Affichage d'une liste de 12 experts.
- Filtrage des experts selon leur disponibilité.
- Affichage des informations détaillées de chaque expert.
- Appel téléphonique direct.
- Localisation GPS des experts.
- Préparation d'une demande de devis par e-mail.
- Affichage conditionnel des tarifs selon la disponibilité.

## 3. Technologies utilisées

- Java
- Android Studio
- XML
- Android SDK
- Git et GitHub

## 4. Structure du projet

L'application est organisée autour de quatre classes principales :

- **Expert.java :** représente un expert et contient ses informations.
- **ExpertAdapter.java :** assure l'affichage personnalisé des experts dans la liste.
- **MainActivity.java :** gère l'écran principal, la liste des experts et le filtrage.
- **DetailActivity.java :** affiche les informations détaillées d'un expert et permet d'utiliser les différentes actions.

## 5. Modèle de données : Expert

Chaque expert possède les attributs suivants :

- `nom` : nom complet de l'expert.
- `specialite` : domaine d'intervention.
- `tarifHoraire` : tarif horaire en dinars tunisiens.
- `telephone` : numéro de téléphone.
- `email` : adresse électronique.
- `latitude` et `longitude` : coordonnées GPS.
- `estDisponible` : indique si l'expert est disponible.
- `iconeResId` : identifiant de l'icône associée à l'expert.

## 6. Interface principale : MainActivity

L'activité principale permet à l'utilisateur de consulter les experts.

Elle comprend :
- Une liste personnalisée des experts.
- Une case à cocher pour afficher uniquement les experts disponibles.
- Le nom et la spécialité de chaque expert.
- Le tarif horaire.
- Un indicateur visuel de disponibilité.

## 7. Fiche détaillée : DetailActivity

La fiche détaillée présente les informations complètes de l'expert sélectionné :

- Nom et spécialité.
- Tarif horaire.
- Numéro de téléphone.
- Adresse e-mail.
- Coordonnées GPS.
- État de disponibilité.
- Position de l'expert dans la liste affichée.

L'utilisateur peut également :
- Appeler l'expert.
- Consulter sa localisation sur une carte.
- Préparer une demande de devis par e-mail.

## 8. Filtrage et affichage conditionnel

L'application permet de filtrer les experts selon leur disponibilité.

Une présentation visuelle spécifique est appliquée aux experts indisponibles dont le tarif horaire est supérieur à 50 DT :

- La ligne de l'expert apparaît en gris clair.
- Le tarif horaire apparaît en rouge et barré.

Les experts disponibles restent affichés normalement, quel que soit leur tarif.

## 9. Environnement de développement

Le projet a été réalisé avec :

- **Android Studio :** environnement de développement.
- **Java :** langage de programmation utilisé.
- **XML :** conception des interfaces graphiques.
- **Android SDK :** outils nécessaires au développement et à l'exécution de l'application.
- **Git :** gestion des versions du projet.
- **GitHub :** hébergement du code source.

## 10. Développeur

**Nom :** Nour Douzi

**Filière :** 3ème année BI

**Projet :** SOS Intervention
