:::writing{variant="document" id="62841"}
# SOS Intervention

## Présentation du projet
SOS Intervention est une application Android développée en Java dans le cadre d'un projet universitaire.

Elle permet de consulter une liste d'experts spécialisés dans différents domaines d'intervention.

## Fonctionnalités principales
- Affichage d'une liste de 12 experts.
- Filtrage des experts selon leur disponibilité.
- Affichage des informations détaillées de chaque expert.
- Appel téléphonique direct.
- Localisation GPS des experts.
- Demande de devis par e-mail.
- Affichage conditionnel des tarifs selon la disponibilité.

## Technologies utilisées
- Java
- Android Studio
- XML
- Git et GitHub

## Développeur
**Nour Douzi**

**Filière :** 3ème année BI

**Projet :** SOS Intervention
:::
:::writing{variant="standard" id="73519"}
## Structure du projet

L'application est organisée autour de quatre classes principales :

- **Expert.java :** représente un expert et contient ses informations personnelles, sa spécialité, son tarif et sa disponibilité.
- **ExpertAdapter.java :** assure l'affichage personnalisé des experts dans la liste.
- **MainActivity.java :** gère l'écran principal, la liste des experts et le filtrage selon leur disponibilité.
- **DetailActivity.java :** affiche les informations détaillées d'un expert et permet d'utiliser les différentes actions.
:::
:::writing{variant="standard" id="84621"}
## Modèle de données : Expert
:::writing{variant="standard" id="84622"}
:::writing{variant="standard" id="59382"}
## Interface principale : MainActivity
## Fiche détaillée : DetailActivity

La fiche détaillée présente les informations complètes de l'expert sélectionné :

- Nom et spécialité.
- Tarif horaire.
- Numéro de téléphone.
- Adresse e-mail.
- Coordonnées GPS.
- État de disponibilité.
- Position de l'expert dans la liste affichée.

L'utilisateur peut également accéder aux actions suivantes :
- Appeler l'expert.
- Consulter sa localisation sur une carte.
- Préparer une demande de devis par e-mail.
## Filtrage et affichage conditionnel

L'application permet de filtrer les experts selon leur disponibilité.

Une présentation visuelle spécifique est appliquée aux experts indisponibles dont le tarif horaire est supérieur à 50 DT :
## Environnement de développement

Le projet a été réalisé avec :

- **Android Studio :** environnement de développement.
- **Java :** langage de programmation utilisé.
- **XML :** conception des interfaces graphiques.
- **Android SDK :** outils nécessaires au développement et à l'exécution de l'application.
- **Git :** gestion des versions du projet.
- **GitHub :** hébergement du code source.

- La ligne de l'expert apparaît en gris clair.
- Le tarif horaire apparaît en rouge et barré.

Les experts disponibles restent affichés normalement, quel que soit leur tarif.
