# AGENTS.md Maintenance Guidelines

## 1. Objectif

Ces directives encadrent les modifications apportées à `AGENTS.md` et aux fichiers
de règles associés dans `docs/agents/instructions/`.

Elles garantissent que :

- les instructions globales restent centralisées dans `AGENTS.md` ;
- les détails opérationnels restent dans les fichiers spécialisés ;
- aucune règle du dépôt ne soit dupliquée ;
- les références internes restent valides ;
- les conventions restent cohérentes entre les documents ;
- les modifications soient petites, vérifiables et faciles à relire ;
- les instructions restent adaptées à l'architecture et aux outils du projet.

## 2. Périmètre

La maintenance couvre :

- `AGENTS.md` ;
- les directives dans `docs/agents/instructions/coding/` ;
- les directives dans `docs/agents/instructions/testing/` ;
- le workflow dans `docs/agents/instructions/development-workflow.instructions.md` ;
- les liens depuis `AGENTS.md` ;
- les règles qui affectent le code, les tests, Git ou la documentation.

Cette maintenance ne doit pas introduire de règles propres à un seul contributeur,
IDE ou poste local.

## 3. Rôle de `AGENTS.md`

`AGENTS.md` est le point d'entrée central du dépôt.

Il doit contenir :

- les responsabilités générales ;
- les marqueurs contextuels ;
- les règles majeures applicables globalement ;
- le contexte architectural ;
- la structure du dépôt ;
- les liens vers les directives détaillées ;
- les règles transverses concernant Java, les tests, Git et la documentation.

Il ne doit pas contenir :

- les détails complets d'une convention Java ;
- les stratégies complètes de test par module ;
- les conventions complètes de revue ;
- les procédures Git détaillées ;
- des exemples excessivement volumineux ;
- une copie des instructions présentes dans les fichiers spécialisés.

## 4. Rôle des fichiers spécialisés

Les directives détaillées doivent être placées dans `docs/agents/instructions/`,
organisées selon leur sujet :

- `coding/` pour Java, Git, documentation, revue de code et maintenance ;
- `testing/` pour les conventions propres à chaque module ;
- `development-workflow.instructions.md` pour le déroulement du travail.

Ces fichiers ne décrivent pas un agent particulier.
Ils constituent des règles communes du dépôt.

Chaque fichier spécialisé doit être la source unique de sa convention détaillée.

## 5. Sources de référence

Avant toute modification, vérifier :

- `AGENTS.md` ;
- `docs/agents/instructions/coding/java-coding-guidelines.md` ;
- `docs/agents/instructions/coding/code-review-guidelines.md` ;
- `docs/agents/instructions/coding/documentation-guidelines.md` ;
- `docs/agents/instructions/coding/git-guidelines.md` ;
- `docs/agents/instructions/testing/` ;
- `docs/agents/instructions/development-workflow.instructions.md` ;
- `README.md` ;
- `FEATURES.md` ;
- `docs/features/`.

Une modification doit rester cohérente avec le Java 21, Gradle, les trois modules
et l'architecture hexagonale du projet.

## 6. Principe de source unique

Chaque règle doit avoir une source unique.

Exemples :

- les conventions Java sont maintenues dans `java-coding-guidelines.md` ;
- les conventions Git sont maintenues dans `git-guidelines.md` ;
- les conventions de documentation sont maintenues dans
  `documentation-guidelines.md` ;
- les conventions de revue sont maintenues dans
  `code-review-guidelines.md` ;
- les conventions de test sont maintenues dans
  `docs/agents/instructions/testing/` ;
- les directives transverses sont résumées dans `AGENTS.md`.

Ne pas recopier intégralement une directive spécialisée dans `AGENTS.md`.
En cas de modification, mettre à jour la source officielle puis les liens ou résumés associés.

## 7. Hiérarchie des informations

L'information doit être placée au niveau adapté :

- règle globale : `AGENTS.md` ;
- convention détaillée : fichier spécialisé ;
- justification ou contexte architectural : fichier spécialisé ou documentation de fonctionnalité ;
- exemple spécifique à un module : directive du module concerné ;
- procédure répétitive : fichier dédié ;
- règle locale à un poste : ne pas la placer dans le dépôt.

Lorsqu'une règle existe à plusieurs niveaux :

1. conserver une définition courte dans `AGENTS.md` ;
2. conserver les détails dans le document spécialisé ;
3. vérifier que les deux formulations ne se contredisent pas ;
4. mettre à jour les liens lorsque le document spécialisé change ;
5. supprimer les copies obsolètes.

## 8. Préserver la clarté de `AGENTS.md`

`AGENTS.md` doit rester lisible et rapide à parcourir.

Limiter :

- les listes trop longues ;
- les exemples volumineux ;
- les paragraphes redondants ;
- les règles déjà expliquées dans les fichiers spécialisés ;
- les références sans texte descriptif ;
- les sections devenues obsolètes ;
- les informations propres à une fonctionnalité temporaire.

Privilégier :

- des directives courtes ;
- des liens descriptifs ;
- des sections clairement séparées ;
- des sous-titres stables ;
- une table des matières uniquement si sa maintenabilité reste acceptable ;
- des liens relatifs.

## 9. Cohérence architecturale

Toute modification doit respecter :

- l'architecture hexagonale ;
- l'indépendance du module Domain ;
- les ports primaires et secondaires ;
- les dépendances Gradle explicites ;
- les responsabilités de Application et Infrastructure ;
- Java 21 ;
- Gradle 8.8 ;
- l'utilisation des modules conventionnels existants ;
- les conventions de test actuelles ;
- la convention interdisant `var` ;
- les mocks et stubs acceptés ;
- l'éviction des fakes maison lorsque un mock ou stub suffit.

Une modification ne doit pas introduire une règle qui contredit un document spécialisé existant.

## 10. Cohérence des liens

Chaque modification doit préserver les liens vers :

- les directives Java ;
- les directives Git ;
- les directives de documentation ;
- les directives de revue ;
- les directives de test ;
- le workflow de développement ;
- le README ;
- les fonctionnalités ;
- les autres documents spécialisés.

Lorsqu'un fichier est déplacé ou renommé :

1. modifier `AGENTS.md` ;
2. rechercher toutes les anciennes références ;
3. mettre à jour les liens relatifs ;
4. vérifier les ancres internes ;
5. vérifier les liens depuis les traductions ;
6. supprimer les références vers des fichiers inexistants.

## 11. Ajouter une nouvelle règle

Avant d'ajouter une règle à `AGENTS.md` :

1. déterminer si elle est globale ou spécialisée ;
2. vérifier qu'elle n'existe pas déjà ;
3. identifier la source détaillée appropriée ;
4. décider si `AGENTS.md` doit uniquement la référencer ;
5. rédiger une formulation courte ;
6. vérifier les autres documents qui pourraient être affectés ;
7. ajouter les liens nécessaires ;
8. valider les exemples ;
9. relire les dépendances architecturales ;
10. vérifier la documentation Markdown finale.

Une règle globale peut être ajoutée directement dans `AGENTS.md`.
Une règle détaillée doit être placée dans un fichier spécialisé.

Exemple conforme :

```markdown
- **Java code** : Before writing or reviewing Java code, follow the
  [Java Coding Guidelines](./docs/agents/instructions/coding/java-coding-guidelines.md).
```

Exemple à éviter :

```markdown
- Java variables must use explicit types, except in loop expressions,
  records, constructor expressions and API mappings.
```

Ce deuxième exemple surcharge `AGENTS.md` avec une règle détaillée
qui doit appartenir au document Java.

## 12. Modifier une règle existante

Lorsqu'une règle change :

- modifier la source officielle ;
- modifier les résumés dépendants ;
- vérifier les liens ;
- mettre à jour les exemples ;
- mettre à jour les traductions associées ;
- rechercher les anciennes formulations ;
- supprimer les références obsolètes ;
- vérifier que la nouvelle règle reste cohérente avec les tests ;
- vérifier que `AGENTS.md` ne contient pas une copie contradictoire.

Exemple :

```text
Ancienne règle :
utiliser des fakes dans les tests Domain.

Nouvelle règle :
utiliser mocks ou stubs, sans fake maison par défaut.
```

Dans ce cas :

1. mettre à jour `domain-testing.instructions.md` ;
2. mettre à jour `AGENTS.md` ;
3. mettre à jour `code-review-guidelines.md` ;
4. supprimer les exemples utilisant des fakes ;
5. vérifier tous les fichiers contenant « fake » ou « mock ».

## 13. Ajouter une nouvelle directive spécialisée

Créer un nouveau fichier uniquement lorsqu'il représente un sujet durable :

- Java ;
- Git ;
- documentation ;
- revue de code ;
- maintenance de `AGENTS.md` ;
- tests spécifiques ;
- workflow ;
- autre domaine technique stable.

Ne pas créer un fichier pour :

- une seule fonctionnalité ;
- une modification temporaire ;
- une préférence personnelle ;
- une résolution ponctuelle ;
- une règle déjà couverte ;
- une procédure très courte réutilisable depuis `AGENTS.md`.

Le nouveau fichier doit :

- avoir un titre principal `#` ;
- expliquer son objectif ;
- référencer les sources prioritaires ;
- respecter la hiérarchie Markdown ;
- contenir les règles obligatoires ;
- contenir des exemples lorsqu'ils aident ;
- avoir une checklist finale lorsque cela est utile ;
- être référencé depuis `AGENTS.md`.

## 14. Ajouter un lien depuis `AGENTS.md`

Les liens doivent être :

- relatifs ;
- descriptifs ;
- fonctionnels ;
- cohérents avec les noms réels ;
- organisés par sujet ;
- vérifiés après modification.

Exemple :

```markdown
- [Java Coding Guidelines](./docs/agents/instructions/coding/java-coding-guidelines.md)
- [Git Guidelines](./docs/agents/instructions/coding/git-guidelines.md)
- [Domain Testing Philosophy](./docs/agents/instructions/testing/domain-testing.instructions.md)
```

Éviter :

```markdown
- [Cliquez ici](./docs/agents/instructions/coding/java-coding-guidelines.md)
- [Ici](./docs/agents/instructions/coding/git-guidelines.md)
```

Les liens ne doivent pas dépendre d'un chemin absolu propre à une machine.

## 15. Ajouter une règle liée à Java 21

Une nouvelle règle Java doit être vérifiée contre :

- les fonctionnalités Java 21 ;
- les modules Domain, Application et Infrastructure ;
- les conventions de nommage ;
- les contraintes du module ;
- la stratégie de test ;
- les directives de revue ;
- les exemples documentaires ;
- les tests existants.

Avant d'ajouter la règle :

- déterminer si elle concerne toutes les modules ;
- déterminer si elle concerne uniquement la couche Application ;
- déterminer si elle concerne uniquement la couche Infrastructure ;
- déterminer si elle concerne les tests ;
- vérifier qu'elle ne contredit pas l'architecture hexagonale ;
- vérifier qu'elle ne rend pas les tests plus complexes inutilement.

## 16. Structure recommandée

Le contenu de `AGENTS.md` doit conserver une structure stable :

1. titre principal ;
2. rôle général ;
3. responsabilités ;
4. guidelines générales ;
5. marqueurs contextuels ;
6. contexte architectural ;
7. structure du dépôt ;
8. liens vers les directives détaillées ;
9. guidelines de revue ;
10. guidelines de documentation ;
11. guidelines de maintenance.

Une nouvelle section doit être ajoutée seulement si elle décrit une règle globale,
une responsabilité majeure ou un contexte nécessaire à toute modification.

Éviter :

- une liste exhaustive de conventions Java ;
- une liste exhaustive de commandes Gradle ;
- des scénarios détaillés pour chaque fonctionnalité ;
- des instructions temporaires ;
- des liens vers des fichiers qui n'existent pas ;
- des règles propres à une machine locale.

## 17. Marqueurs contextuels

Les marqueurs contextuels existants doivent être conservés.

Ils permettent d’identifier :

- l’analyse ou la recherche ;
- l’implémentation ;
- la revue de code ;
- la documentation ;
- la maintenance de `AGENTS.md` ;
- les phases TDD ;
- les erreurs, avertissements et décisions nécessaires.

Lorsqu’un marqueur est ajouté, modifié ou supprimé :

- vérifier sa cohérence avec les réponses attendues ;
- vérifier qu’il ne remplace pas les autres marqueurs ;
- vérifier qu’il reste simple à appliquer ;
- éviter une nouvelle règle contradictoire ;
- mettre à jour les exemples associés.

Les marqueurs ne doivent pas être dupliqués dans les directives spécialisées
sans nécessité explicite.

## 18. Contextes architecturaux

Les sections architecturales de `AGENTS.md` doivent refléter :

- les trois modules actuels ;
- les dépendances principales ;
- les responsabilités de chaque module ;
- les ports primaires et secondaires ;
- les adaptateurs techniques ;
- les tests attendus par module ;
- les liens vers les tests spécialisés ;
- les responsabilités de l'Application ;
- les dépendances du Domain ;
- les intégrations de Infrastructure.

Lorsqu’un module est ajouté :

1. ajouter sa description à `AGENTS.md` ;
2. ajouter sa structure dans l’arborescence ;
3. vérifier les dépendances Gradle ;
4. vérifier les directives de test ;
5. ajouter les règles spécifiques au module ;
6. vérifier les liens depuis les autres documents ;
7. mettre à jour les commandes Gradle lorsque nécessaire.

Lorsqu’un module est supprimé :

- supprimer ses références dans `AGENTS.md` ;
- supprimer ses fichiers spécialisés inutiles ;
- rechercher toutes les anciennes références ;
- vérifier les dépendances Gradle ;
- vérifier les liens documentaires ;
- mettre à jour l’arborescence.

## 19. Sections transverses

Les sections transverses doivent rester limitées aux sujets qui s’appliquent à tout le dépôt :

- conventions Java ;
- règles de test ;
- conventions Git ;
- documentation ;
- revue de code ;
- maintenance ;
- workflow ;
- architecture ;
- sécurité ;
- validation finale.

Les détails propres à un module doivent rester dans :

- le fichier de test du module ;
- le fichier Java ;
- le fichier de documentation fonctionnelle ;
- le fichier de revue spécialisé ;
- la documentation du module.

## 20. Exemples autorisés

Les exemples dans `AGENTS.md` doivent être :

- courts ;
- représentatifs ;
- indépendants d’un produit temporaire ;
- cohérents avec Java 21 ;
- compatibles avec l’architecture hexagonale ;
- sans dépendance technique interne au Domain ;
- sans chemin absolu ;
- sans variable locale déclarée avec `var` ;
- sans fake maison inutile ;
- sans secret réel.

Exemple autorisé :

```java
OrderPort orderPort = new JpaOrderAdapter();
Optional<Order> order = orderPort.findById(orderId);
```

Exemple à éviter dans `AGENTS.md` :

```java
// Long example containing a complete JPA adapter,
// Mockito setup, Spring configuration and a full feature
```

Les longs exemples doivent être déplacés dans les directives spécialisées.

## 21. Interdiction de `var`

La règle suivante doit rester visible dans les résumés transverses :

- aucune variable locale ne doit utiliser `var` ;
- le type doit être déclaré explicitement ;
- la règle s’applique au code principal, aux tests et aux exemples ;
- les détails sont maintenus dans `java-coding-guidelines.md`.

Lorsqu’un exemple est ajouté à `AGENTS.md`, rechercher automatiquement
les occurrences de `var` avant validation.

## 22. Règle des doubles de test

La politique transversale doit rester concise :

- mocks et stubs acceptés ;
- fakes maison évités lorsqu’un mock ou stub suffit ;
- les détails sont maintenus dans les directives de test ;
- les tests suivent les conventions du module ;
- les assertions portent sur le comportement observable.

`AGENTS.md` ne doit pas contenir une liste complète des faux, fixtures
ou implémentations de test du projet.

## 23. Validation avant modification

Avant de modifier `AGENTS.md` ou ses directives :

- lire `AGENTS.md` en entier ;
- lire les fichiers spécialisés concernés ;
- vérifier que la règle n’existe pas déjà ;
- vérifier les liens internes ;
- identifier les modules concernés ;
- vérifier les conventions Java, tests, Git et documentation ;
- vérifier les chemins de fichiers ;
- vérifier les noms des modules ;
- vérifier les blocs Markdown ;
- vérifier les exemples ;
- déterminer si une référence suffit ;
- déterminer si une nouvelle section est nécessaire ;
- déterminer si plusieurs fichiers doivent être modifiés.

Ne pas modifier uniquement `AGENTS.md` lorsque la source officielle
se trouve dans un fichier spécialisé.

## 24. Recherche des références obsolètes

Après une modification :

- rechercher l’ancien nom de fichier ;
- rechercher l’ancien titre ;
- rechercher l’ancien terme technique ;
- rechercher les anciennes formulations ;
- rechercher les liens cassés ;
- rechercher les chemins absolus ;
- rechercher les occurrences de `var` ;
- rechercher les références aux fakes devenues obsolètes ;
- vérifier les exemples contradictoires ;
- vérifier les traductions concernées.

Exemple PowerShell :

```powershell
rg "ancien-nom|ancienne-règle|ancien-fichier" -n .
```

Lorsque la commande affiche un ancien terme :

- vérifier le contexte ;
- remplacer la référence lorsqu’elle est obsolète ;
- supprimer l’ancienne règle lorsqu’elle n’a plus de source ;
- mettre à jour tous les documents concernés ;
- ne pas laisser une version contradictoire.

## 25. Validation des liens

Toute modification doit vérifier :

- les liens depuis `AGENTS.md` ;
- les liens vers `AGENTS.md` ;
- les liens entre directives ;
- les liens vers `README.md` ;
- les liens vers `FEATURES.md` ;
- les liens vers `docs/features/` ;
- les liens vers les directives de test ;
- les liens vers les conventions Java, Git, revue et documentation ;
- les ancres Markdown internes ;
- les chemins insensibles à la casse.

Les liens doivent rester relatifs au fichier courant.
Ne pas utiliser de chemin Windows absolu dans le dépôt.

Exemple conforme depuis `AGENTS.md` :

```markdown
[Java Coding Guidelines](./docs/agents/instructions/coding/java-coding-guidelines.md)
```

## 26. Revue des modifications

Une modification de `AGENTS.md` ou de ses directives doit être revue selon :

- sa portée ;
- sa nécessité ;
- son niveau de détail ;
- sa cohérence architecturale ;
- sa cohérence avec les autres directives ;
- son impact sur les contributeurs ;
- les liens concernés ;
- les exemples ajoutés ;
- les informations obsolètes supprimées.

Les commentaires bloquants doivent porter sur :

- une contradiction ;
- une règle impossible à appliquer ;
- une architecture incorrecte ;
- un lien cassé ;
- une règle qui expose des secrets ;
- une règle incompatible avec Java 21 ou Gradle ;
- une règle qui duplique une autre source ;
- une directive qui contredit les tests ou le code ;
- une suppression non intentionnelle d’une règle globale.

## 27. Tests de documentation

Les modifications documentaires ne nécessitent pas toujours une compilation Java,
mais elles doivent être vérifiées.

Après une modification :

- rechercher les liens cassés ;
- vérifier les blocs de code ;
- vérifier les titres ;
- vérifier les listes ;
- vérifier les blocs Mermaid ;
- vérifier les commandes Bash ;
- vérifier les commandes PowerShell ;
- vérifier les noms de modules ;
- vérifier les chemins relatifs ;
- vérifier les règles Java ;
- vérifier les règles de test ;
- vérifier les règles Git ;
- vérifier les conventions de commit ;
- vérifier les traductions.

## 28. Atomicité des modifications

Préférer une modification atomique à une modification volumineuse.

Exemples :

- modifier uniquement les liens depuis `AGENTS.md` ;
- modifier uniquement une convention Java ;
- modifier uniquement une règle de test ;
- modifier uniquement une convention de revue ;
- modifier uniquement une règle Git ;
- modifier uniquement l'arborescence ;
- modifier uniquement les marqueurs contextuels.

Ne pas mélanger une refactorisation générale, une nouvelle fonctionnalité,
une migration technique, une modification de conventions et une mise à jour de documentation
sans justification explicite.

## 29. Checklist finale

Avant de soumettre une modification de `AGENTS.md` :

- [x] l’objectif est clairement identifié ;
- [x] `AGENTS.md` reste le point d’entrée central ;
- [x] les détails sont placés dans les fichiers spécialisés ;
- [x] aucune règle n’est dupliquée ;
- [x] les liens sont relatifs et valides ;
- [x] les noms Java, Gradle et des modules sont exacts ;
- [x] l’architecture hexagonale est respectée ;
- [x] Java 21 est utilisé ;
- [x] aucune variable locale ne déclare `var` ;
- [x] mocks et stubs sont décrits correctement ;
- [x] les fakes maison sont évités lorsqu’un mock ou stub suffit ;
- [x] les règles de test sont cohérentes ;
- [x] les règles Git sont cohérentes ;
- [x] les règles de documentation sont cohérentes ;
- [x] les règles de revue sont cohérentes ;
- [x] les anciens noms ou liens ont été supprimés ;
- [x] les blocs Markdown sont valides ;
- [x] les exemples sont concis ;
- [x] les sections ont une hiérarchie cohérente ;
- [x] les modifications sont atomiques ;
- [x] les commentaires bloquants sont résolus ;
- [x] les fichiers modifiés ont été relus.
