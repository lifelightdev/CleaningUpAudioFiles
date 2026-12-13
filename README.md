# CleaningUpAudioFiles

Application Java permettant de nettoyer les noms des fichiers audio et leurs métadonnées (tags).

## Objectif

Le projet vise à rendre les fichiers audio cohérents et faciles à organiser :

- corriger la mise en forme du nom du fichier ;
- compléter ou corriger les tags audio, tels que le titre, l’artiste, l’album, l’année et le genre ;
- supprimer les espaces inutiles au début et à la fin ;
- normaliser les informations afin d’éviter les noms et métadonnées incohérents.

## Fonctionnalités prévues

À terme, le traitement devra analyser un fichier audio et mettre à jour à la fois :

- le nom du fichier ;
- les tags intégrés au fichier.

## Prérequis

- Java 26
- Maven

## Installation

Cloner le dépôt puis se placer à la racine du projet :

```powershell
git clone https://github.com/lifelightdev/CleaningUpAudioFiles.git
cd CleaningUpAudioFiles
```

## Compilation

```powershell
mvn compile
```

## Tests

Exécuter les tests JUnit avec Maven :

```powershell
mvn test
```
