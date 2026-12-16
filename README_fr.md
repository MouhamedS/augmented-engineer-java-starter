# La Buvette de Bel'Air : construire un backend pour la célèbre buvette du festival eXalt. Avec Java, IA, et amour.

Version anglaise : [README.md](README.md)  
Version española : [README_es.md](README_es.md)

>[!note]
> 
> Ce projet fait partie du parcours d'apprentissage eXalt IT augmented engineer, disponible dans son [academy](https://academy.exalt-company.com/paths/699c49f3a1dffef24c46c739/home).

Bonjour et bienvenue dans le dépôt du projet La Buvette de Bel'Air !

Ce projet est votre terrain de jeu pour créer un backend robuste de gestion des boissons et snacks !

Vous allez construire le meilleur backend possible en utilisant Java.

Mais plus important encore, votre nouveau meilleur ami : GitHub Copilot, votre canard en caoutchouc / stagiaire trop enthousiaste pour le pair programming !

## Structure du projet

```
belairs-buvette/
 domain/           # Logique métier et modèle de domaine
 application/      # Cas d'usage et services applicatifs
 infrastructure/   # Adaptateurs, persistance, intégrations externes
```

## Installation de la chaîne d'outils

| Outil | Version | Documentation |
|-------|---------|---------------|
| Java | 21+ | [adoptium.net](https://adoptium.net/) |
| Git | latest | [git-scm.com](https://git-scm.com/downloads) |

> Le wrapper Gradle (`gradlew` / `gradlew.bat`) est inclus — pas besoin d'installer Gradle séparément.

## Stack technique

- Le module Application utilise Spring Boot 4.2.0. Sa version est gérée dans `gradle/libs.versions.toml`.
- La persistance des commandes utilise PostgreSQL, Spring Data JPA, MapStruct et Liquibase.

## Démarrage

### Prérequis

- Java 21+
- Git
- Docker Desktop ou un runtime compatible Docker pour exécuter les tests d'intégration PostgreSQL

### Fork & Clone

Forkez ce dépôt sur votre propre compte Gitlab (branche main uniquement), puis clonez-le :

```bash
git clone <URL_DE_VOTRE_FORK>
cd belairs-buvette
```

Ouvrez ensuite le dossier dans VS Code ou tout autre IDE de votre choix.

### Miroir vers GitHub

Pour pouvoir utiliser correctement les fonctionnalités IA avancées avec Copilot, miroir ce dépôt sur votre compte GitHub :

```bash
git remote add github <the URL of your new GitHub repository>
git branch -M main
git push -u github main
```

### Compiler

```bash
./gradlew build
```

### Lancer les tests

```bash
./gradlew test
```

## Étapes suivantes

Commencez par suivre le reste du matériel de formation dans l'[academy](https://academy.exalt-company.com/paths/699c49f3a1dffef24c46c739/home).

Consultez le fichier [FEATURES_fr.md](./FEATURES_fr.md) pour la liste des user stories et des critères d'acceptation.

Bon codage !
