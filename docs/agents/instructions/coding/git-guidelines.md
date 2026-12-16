# Git Guidelines

## 1. Objectif

Ces directives définissent les conventions Git du projet **Bel'Air's Buvette**.
Elles s'appliquent aux changements des modules `application`, `domain`, `infrastructure`,
`build-logic`, `docs` et `gradle`.

Toute modification doit être :

- limitée à un objectif identifiable ;
- intégrable fréquemment ;
- vérifiée avant push ;
- accompagnée des tests nécessaires ;
- accompagnée de la documentation nécessaire ;
- enregistrée avec un historique lisible.

## 2. Sources de référence

Avant de créer une branche, un commit ou une revue, consulter :

- `AGENTS.md` pour les directives générales du dépôt ;
- [Java Coding Guidelines](./java-coding-guidelines.md) ;
- [Code Review Guidelines](./code-review-guidelines.md) ;
- [Documentation Guidelines](./documentation-guidelines.md) ;
- `FEATURES.md` et `docs/features/` pour les exigences fonctionnelles ;
- les directives de test du module concerné.

## 3. Règles générales

- ne jamais committer directement des secrets, identifiants ou fichiers locaux ;
- ne pas committer les fichiers générés sous `build/` ;
- ne pas committer les fichiers IDE locaux ;
- ne pas inclure de modifications sans rapport dans un même commit ;
- vérifier `git status` avant chaque commit ;
- vérifier les fichiers modifiés avec `git diff` ;
- tester au minimum les modules concernés ;
- exécuter `./gradlew build` lorsque plusieurs modules ou la configuration Gradle sont impactés ;
- sur Windows, utiliser `.\gradlew.bat build` ;
- supprimer les branches locales ou distantes fusionnées lorsqu'elles ne sont plus nécessaires.

## 4. Modèle de branches

Le dépôt utilise un modèle orienté trunk-based development.

- `main` est la branche principale et commune ;
- `main` doit toujours être intégrable ;
- les branches personnelles doivent être courtes ;
- une branche doit être fusionnée en quelques heures ou quelques jours ;
- éviter les branches contenant plusieurs fonctionnalités indépendantes ;
- utiliser une branche dédiée pour une mise à jour technique lorsqu'elle doit être revue séparément ;
- utiliser des feature flags lorsqu'une fonctionnalité incomplète doit être intégrée ;
- ne jamais pousser directement sur `main` ; créer une branche dédiée et soumettre une Pull Request ou Merge Request lorsque cela est possible.

### 4.1 Noms de branches

Les branches doivent suivre ce format :

```text
<type>/<scope>-<description>
```

Exemples :

```text
feat/order-confirmation
fix/payment-duplicate-request
test/domain-order-use-case
docs/java-coding-guidelines
build/gradle-toolchain
refactor/application-mappers
```

Règles :

- utiliser des minuscules ;
- utiliser des tirets pour séparer les mots ;
- utiliser un scope métier ou technique clair ;
- éviter les noms personnels comme `john-dev` ;
- éviter les noms vagues comme `fix`, `changes` ou `test2` ;
- limiter la longueur lorsque possible ;
- supprimer les caractères spéciaux.

### 4.2 Branches courtes

Avant de créer une branche :

1. mettre à jour `main` ;
2. vérifier l'état du dépôt ;
3. définir un objectif unique ;
4. limiter les modules concernés ;
5. identifier les tests nécessaires ;
6. définir les fichiers de documentation associés.

Ne pas conserver une branche ouverte lorsqu'elle attend une validation impossible à obtenir.

### 4.3 Synchronisation avec `main`

Avant de soumettre une branche locale :

```bash
git switch main
git pull --ff-only origin main
git switch <branch-name>
git rebase main
```

Après un rebase, vérifier que la branche reste cohérente :

```bash
./gradlew build
./gradlew test
```

Sur Windows :

```powershell
.\gradlew.bat build
.\gradlew.bat test
```

Ne pas réécrire une branche déjà partagée ou utilisée par plusieurs contributeurs.
Utiliser `git merge` uniquement lorsqu'un merge commit est explicitement nécessaire.

En cas de conflit :

- résoudre uniquement les lignes relatives à la modification ;
- vérifier que l'intégration conserve les conventions du dépôt ;
- relancer les tests après résolution ;
- vérifier les dépendances Gradle ;
- vérifier les liens documentaires ;
- ne pas accepter automatiquement une résolution `theirs` ou `ours` sans lecture.

### 4.4 Feature flags

Les feature flags sont recommandés lorsqu'une modification incomplète doit être intégrée à `main`.

Ils doivent :

- être limités à une fonctionnalité clairement identifiable ;
- avoir un nom stable ;
- être documentés ;
- avoir une durée de vie limitée ;
- être supprimés après activation ou abandon ;
- ne pas introduire de logique métier dupliquée ;
- ne pas servir à masquer une dette technique permanente.

## 5. Convention des commits

Tous les commits doivent suivre Conventional Commits.

### 5.1 Format

```text
<type>(<scope>): <short description>

<optional body>

<optional footer>
```

Le type décrit la nature de la modification. Le scope décrit la partie principale du projet affectée.
La description doit être courte, impérative et au présent.

### 5.2 Types autorisés

Types courants :

- `feat` : ajout d'une fonctionnalité ;
- `fix` : correction d'un comportement ;
- `docs` : documentation ;
- `style` : formatage sans modification du comportement ;
- `refactor` : modification interne sans changement fonctionnel ;
- `perf` : amélioration de performance ;
- `test` : ajout ou correction de tests ;
- `chore` : maintenance technique ;
- `build` : configuration Gradle ou build ;
- `ci` : intégration continue ;
- `revert` : annulation d'une modification précédente.

### 5.3 Scopes du projet

Utiliser un scope correspondant au module ou au sujet concerné :

- `domain` ;
- `application` ;
- `infrastructure` ;
- `gradle` ;
- `build-logic` ;
- `docs` ;
- `feature` ;
- `test` ;
- `git` ;
- `readme` ;
- `api`.

Pour une modification touchant plusieurs modules liés, utiliser le scope dominant :

```text
feat(domain): add order confirmation use case
fix(application): prevent invalid order status mapping
build(gradle): configure Java 21 toolchain
docs(readme): update build instructions
test(infrastructure): verify port adapter mapping
```

Lorsque plusieurs scopes sont réellement nécessaires, préférer plusieurs commits indépendants.
Un scope global comme `project` ne doit être utilisé que lorsqu'aucune partie dominante n'existe.

Éviter :

```text
feat: update everything
fix: miscellaneous corrections
docs: various changes
chore: work in progress
```

### 5.4 Sujet du commit

Le sujet doit :

- commencer par un verbe à l'impératif ;
- être écrit en anglais ;
- être inférieur ou égal à 72 caractères ;
- ne pas terminer par un point ;
- décrire le résultat plutôt que l'action mécanique.

Exemples conformes :

```text
feat(order): add order confirmation use case
fix(payment): reject duplicate payment requests
docs(review): clarify blocking comment priorities
test(domain): add order validation scenarios
build(gradle): apply Java 21 toolchain
refactor(application): extract order response mapper
```

Exemples à éviter :

```text
feat(order): Adding order confirmation
fix(payment): Fixed duplicate payment bug
docs(review): Some documentation updates
test(domain): Tests
build: Gradle changes
```

### 5.5 Corps du commit

Le corps doit être utilisé lorsque le sujet ne suffit pas.
Il doit expliquer la motivation, le comportement précédent, le comportement attendu,
les contraintes importantes et les changements incompatibles.

Exemple :

```text
fix(order): prevent duplicate order confirmation

An order could be confirmed several times through the REST API.
Reject subsequent confirmation attempts once the order is confirmed.

Affected module: domain
```

Ne pas utiliser le corps pour recopier le diff, décrire chaque ligne modifiée
ou répéter le sujet.

### 5.6 Pied de page

Le pied de page doit référencer une issue, une breaking change, une décision de migration
ou un commit annulé.

Exemples :

```text
Refs #123
BREAKING CHANGE: REST endpoint /orders/{id}/confirm now requires a customer token
Reverts: a1b2c3d
Co-authored-by: Firstname Lastname <email@example.com>
```

Lorsqu'un changement casse un contrat :

- ajouter `BREAKING CHANGE:` ;
- décrire le changement ;
- expliquer la migration ;
- mettre à jour la documentation et les tests ;
- référencer l'issue ou l'élément associé.

### 5.7 Contenu du commit

Un commit doit contenir :

- les fichiers nécessaires à sa finalité ;
- les tests liés ;
- la documentation directement affectée ;
- les fichiers Gradle lorsque la dépendance ou le build change ;
- aucune modification locale ou générée accidentelle.

Un commit ne doit pas contenir :

- des fichiers sous `build/` ;
- des fichiers IDE locaux ;
- des secrets ;
- des logs locaux ;
- des résultats temporaires ;
- plusieurs fonctionnalités indépendantes ;
- du formatage massif sans relation avec l'objectif ;
- des changements temporaires ajoutés uniquement pour faciliter une revue ultérieure.

### 5.8 Atomicité

Préférer plusieurs commits atomiques à un commit unique lorsque les changements sont indépendants.

Exemple :

```text
feat(domain): add order confirmation state
test(domain): verify invalid order confirmation
docs(features): document order confirmation rules
```

Éviter :

```text
feat(order): add domain rule, REST endpoint, test, docs and Gradle dependency
```

### 5.9 Amendement et rebase

Lorsqu'un commit personnel contient une erreur :

- corriger le dernier commit avec `git commit --amend` ;
- écraser uniquement l'historique personnel ;
- ne pas amender une branche partagée ;
- ne pas réécrire l'historique de `main` ;
- annoncer un rebase lorsqu'il impacte une branche utilisée par d'autres.

Après un amendement :

```bash
git status
./gradlew test
git diff main...HEAD
git push --force-with-lease
```

Sur Windows :

```powershell
.\gradlew.bat test
```

Utiliser `--force-with-lease` au lieu de `--force` lorsqu'une branche personnelle doit être mise à jour
après rebase ou amendement.

## 6. Validation avant commit

Avant tout commit, vérifier l'état du dépôt :

```bash
git status
git diff --stat
git diff
```

### 6.1 Vérifications obligatoires

Avant de committer :

- vérifier qu'aucun secret n'est ajouté ;
- vérifier qu'aucun fichier local n'est ajouté ;
- vérifier qu'aucun fichier généré sous `build/` n'est ajouté ;
- vérifier que les imports Java sont utilisés ;
- vérifier qu'aucune variable locale ne déclare `var` ;
- vérifier les dépendances Gradle ;
- vérifier les fichiers de test concernés ;
- vérifier les liens documentaires ;
- vérifier les traductions lorsque `README` ou `FEATURES` est modifié ;
- exécuter les tests du module concerné ;
- exécuter le build complet lorsque plusieurs modules ou la configuration Gradle sont impactés.

Exemple pour les changements du module Domain :

```bash
./gradlew :domain:test
```

Exemple pour les changements du module Application :

```bash
./gradlew :application:test
```

Exemple pour les changements du module Infrastructure :

```bash
./gradlew :infrastructure:test
```

Exemple pour une modification transversale :

```bash
./gradlew build
```

Sur Windows :

```powershell
.\gradlew.bat :domain:test
.\gradlew.bat :application:test
.\gradlew.bat :infrastructure:test
.\gradlew.bat build
```

### 6.2 Contrôle des fichiers générés

Ne pas ajouter :

- `application/build/` ;
- `domain/build/` ;
- `infrastructure/build/` ;
- `build-logic/build/` ;
- `.gradle/` ;
- les archives ou distributions générées ;
- les rapports locaux ;
- les fichiers temporaires de l'IDE.

### 6.3 Contrôle des secrets

Avant chaque commit :

- vérifier les fichiers de configuration ;
- vérifier les chaînes de connexion ;
- vérifier les tokens ou mots de passe ;
- vérifier les fichiers `application.properties`, `application.yml` ou équivalents ;
- vérifier les exemples contenant une valeur réelle ;
- vérifier les scripts CI ;
- vérifier les variables d'environnement documentées.

Utiliser des variables d'environnement ou des profils externes.
Ne jamais inclure un secret réel dans un fichier suivi.

### 6.4 Fichiers à exclure

Ajouter les fichiers locaux à `.gitignore` lorsque cela est nécessaire :

```text
.gradle/
**/build/
.idea/
*.iml
*.log
.DS_Store
```

Ne pas modifier `.gitignore` uniquement pour masquer un secret déjà suivi.
Révoquer le secret si nécessaire puis supprimer son historique.

## 7. Remotes et dépôt distant

GitHub est le dépôt principal du projet. GitLab peut être configuré comme remote secondaire,
mais ses branches ne doivent pas être considérées comme synchronisées automatiquement.

### 7.1 Remote principal

Identifier les remotes avant toute opération :

```bash
git remote -v
```

`origin` doit désigner le dépôt GitHub principal. Utiliser `gitlab` pour le remote GitLab
lorsqu'il est configuré. Comparer les branches distantes avant de synchroniser les dépôts.

### 7.2 Origin GitHub

Configurer le fork GitHub comme `origin` :

```bash
git remote add origin <GITHUB_FORK_URL>
git remote -v
git switch main
git pull --ff-only origin main
```

Les pulls et pushes ordinaires doivent cibler `origin`.

### 7.3 Remote GitLab secondaire

Ajouter GitLab uniquement comme remote secondaire :

```bash
git remote add gitlab <GITLAB_FORK_URL>
git remote -v
git fetch gitlab
```

Ne pas pousser automatiquement vers GitLab. Avant toute synchronisation explicite, comparer les
historiques et les différences de contenu; ne pas supposer qu'un push ou une fusion sur un remote
est déjà présent sur l'autre.

### 7.4 Push des branches

Pour une nouvelle branche locale :

```bash
git switch -c feat/order-confirmation
git push -u origin feat/order-confirmation
```

Après rebase :

```bash
git push --force-with-lease
```

Ne pas utiliser `--force` sur une branche partagée.
Ne jamais pousser directement sur `main` ; créer une branche dédiée et soumettre une Pull Request ou Merge Request lorsque cela est possible.

### 7.5 Pull/Merge Requests

Toute modification significative doit être soumise à une Pull Request ou Merge Request.

La demande doit contenir :

- l'objectif ;
- les modules impactés ;
- les comportements ajoutés ou corrigés ;
- les tests exécutés ;
- les breaking changes ;
- les migrations ;
- les liens vers les règles ou fonctionnalités concernées.

Minimum attendu :

- au moins une revue avant fusion ;
- aucun test échoué ;
- aucun conflit non résolu ;
- aucun commentaire bloquant non résolu ;
- aucun secret ;
- aucune modification générée accidentelle ;
- une documentation cohérente.

### 7.6 Fusion

Préférer :

- une branche courte ;
- une revue rapide ;
- une intégration fréquente ;
- un historique lisible ;
- un merge ou squash selon les règles du dépôt distant.

Ne pas merger une branche contenant des commits temporaires
comme `WIP`, `fix later`, `update` ou `try`.

Après fusion :

```bash
git switch main
git pull --ff-only origin main
git branch -d <branch-name>
git push origin --delete <branch-name>
```

## 8. Annulation de changements

### 8.1 Règle générale

Ne pas réécrire l'historique partagé de `main`.

Pour annuler une modification déjà intégrée :

- utiliser `git revert` ;
- créer un commit d'annulation distinct ;
- conserver l'explication dans le commit ;
- exécuter les tests du module concerné ;
- mettre à jour la documentation si nécessaire.

Exemple :

```bash
git revert <commit-sha>
git push origin main
```

### 8.2 Commit d'annulation

Le commit d'annulation doit suivre Conventional Commits.

Exemple :

```text
revert(payment): restore payment request validation

Reverts 4f21bd8 because duplicate validation prevented valid orders.
Refs #456
```

Éviter :

```text
Revert changes
Undo previous commit
```

### 8.3 Branche personnellement partagée

Ne pas réécrire une branche après qu'elle a été publiée pour revue
sans prévenir les autres contributeurs.

Avant un rebase ou amendement partagé :

- informer les contributeurs concernés ;
- attendre que leurs modifications locales soient sauvegardées ;
- mettre à jour la branche avec `git pull --rebase` si nécessaire ;
- utiliser `git push --force-with-lease` ;
- ne jamais utiliser `--force`.

Exemple :

```bash
git rebase main
git push --force-with-lease
```

## 9. Conflits Git

### 9.1 Résolution

Lors d'un conflit :

- ne pas accepter automatiquement une résolution complète ;
- conserver uniquement les changements nécessaires ;
- relire les blocs fusionnés ;
- vérifier les imports Java ;
- vérifier les signatures des méthodes ;
- vérifier les dépendances Gradle ;
- vérifier les exemples documentaires ;
- exécuter les tests après résolution.

### 9.2 Outils recommandés

Une résolution peut être réalisée avec IntelliJ IDEA, Visual Studio Code,
`git mergetool` ou `git diff --cc`.

Vérifier les marqueurs résiduels en recherchant dans Git les trois formes suivantes :

```text
left conflict marker
separator conflict marker
right conflict marker
```

Avant de continuer :

```bash
git diff --check
git status
```

## 10. Nettoyage de l'historique

### 10.1 Avant l'intégration

Avant de merger ou squasher une branche :

- supprimer les commits temporaires ;
- renommer les commits sans description claire ;
- supprimer les expériences abandonnées ;
- conserver les tests et la documentation ;
- vérifier qu'un commit représente une unité logique ;
- vérifier que `main` reste intégrable.

Exemples de messages temporaires à corriger :

```text
WIP
Trying something
Fix later
Update
Test
```

### 10.2 Interactive rebase

Un rebase interactif peut être utilisé sur une branche personnelle :

```bash
git rebase -i main
```

Actions possibles :

- `reword` pour améliorer un message ;
- `fixup` pour intégrer une petite correction ;
- `squash` pour fusionner des commits liés ;
- `drop` pour supprimer un commit inutile ;
- `edit` pour modifier un commit isolé.

Ne pas utiliser ces opérations sur `main` ou sur une branche partagée
sans accord explicite.

## 11. Sécurité de l'historique

Ne jamais utiliser :

- `git push --force` ;
- `git reset --hard` on `main` ;
- `git clean -fd` sans vérifier les fichiers supprimés ;
- `git commit --no-verify` pour contourner volontairement une validation ;
- `git rebase main` sur une branche partagée sans coordination.

Pour récupérer une branche ou un commit supprimé :

```bash
git reflog
git status
git branch backup/<branch-name> <commit-sha>
```

Ne pas supprimer un secret simplement du fichier courant.
Révoquer le secret puis nettoyer l'historique si nécessaire.

## 12. Checklist finale Git

- [x] la branche est courte et concerne un seul objectif ;
- [x] la branche locale a été mise à jour avec `git rebase main` ;
- [x] `main` est accessible en fast-forward ;
- [x] aucun secret n'est ajouté ;
- [x] aucun fichier sous `build/` n'est ajouté ;
- [x] aucun fichier IDE local n'est ajouté ;
- [x] aucune variable locale ne déclare `var` ;
- [x] les tests des modules concernés passent ;
- [x] le build complet passe lorsqu'il est nécessaire ;
- [x] les commits suivent Conventional Commits ;
- [x] aucun commit temporaire ne reste ;
- [x] les liens documentaires sont valides ;
- [x] les conflits sont résolus ;
- [x] les commentaires bloquants sont résolus ;
- [x] les remotes sont vérifiés ;
- [x] les branches fusionnées sont supprimées lorsque nécessaires.
