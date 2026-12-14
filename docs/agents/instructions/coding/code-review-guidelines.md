# Code Review Guidelines

## 1. Objectif

Ces directives définissent la manière de réaliser les revues de code du projet **Bel'Air's Buvette**.

Une revue doit :

- vérifier que la modification respecte les exigences fonctionnelles ;
- préserver l'architecture hexagonale ;
- confirmer que les responsabilités sont correctement réparties ;
- détecter les risques avant l'intégration ;
- aider les contributeurs à améliorer la qualité du code ;
- garantir la maintenabilité à long terme ;
- éviter les changements inutiles hors du périmètre demandé.

Une revue ne doit pas imposer les préférences personnelles du relecteur.
Les règles obligatoires, recommandations et suggestions doivent être distinguées.

## 2. Périmètre

La revue couvre notamment :

- les modifications Java ;
- les fichiers Gradle et les conventions de build ;
- les tests unitaires et d'intégration ;
- les contrôleurs REST, DTO et contrats API ;
- les use cases et les ports du domaine ;
- les adaptateurs d'infrastructure ;
- les migrations, scripts et configurations ;
- la documentation associée ;
- les conventions Git et les messages de commit.

Chaque revue doit rester proportionnée à la taille et au risque de la modification.

## 3. Sources de référence

Avant de réaliser une revue, consulter :

- `AGENTS.md` pour les directives globales du dépôt ;
- [Java Coding Guidelines](./java-coding-guidelines.md) pour les conventions Java ;
- [Documentation Guidelines](./documentation-guidelines.md) pour la documentation ;
- [Git Guidelines](./git-guidelines.md) pour les conventions Git ;
- les fichiers de test du module concerné ;
- `README.md` pour les procédures de démarrage et de build ;
- `FEATURES.md` et `docs/features/` pour les exigences fonctionnelles ;
- les fichiers Gradle du module concerné.

Une préférence personnelle ne constitue pas une violation sauf si elle est explicitement documentée.

## 4. Principes généraux

### 4.1 Relecture constructive

Les commentaires doivent :

- expliquer le problème ;
- indiquer l’impact potentiel ;
- proposer une solution réalisable ;
- rester respectueux et factuels ;
- être aussi précis que possible ;
- distinguer une correction obligatoire d’une suggestion.

### 4.2 Relecture proportionnée

Une modification doit être relue selon :

- son périmètre ;
- son risque ;
- son impact métier ;
- les modules concernés ;
- sa complexité ;
- ses interactions avec des contrats ou des dépendances externes.

### 4.3 Revue indépendante du code existant

Une revue ne doit pas introduire une refactorisation générale non demandée.

Le relecteur doit :

- corriger les problèmes directement liés à la modification ;
- signaler les risques préexistants séparément ;
- éviter d’élargir silencieusement le périmètre ;
- ne pas demander une réécriture complète sans justification majeure ;
- vérifier que les conventions existantes sont conservées.

## 5. Critères d’évaluation

### 5.1 Fonctionnalité

Le relecteur doit vérifier que la modification :

- réalise l’objectif décrit ;
- respecte les règles métier pertinentes ;
- couvre les scénarios principaux et les scénarios d’erreur ;
- ne modifie pas involontairement un comportement existant ;
- reste cohérente avec les critères d’acceptation.

En cas de doute sur une règle métier, vérifier `FEATURES.md`, `docs/features/`
et les tests existants avant de proposer une correction.

### 5.2 Architecture

Le relecteur doit vérifier les frontières entre les modules :

- le module Domain ne doit pas dépendre d’Application ou d’Infrastructure ;
- les ports secondaires sont définis dans le Domain ;
- les adaptateurs techniques sont implémentés dans Infrastructure ;
- l’Application orchestre les use cases sans contenir les règles métier ;
- les dépendances Gradle ne contiennent aucune référence circulaire ;
- les concepts techniques ne sont pas introduits dans le Domain ;
- les DTO ne remplacent pas les objets métier du Domain ;
- les exceptions techniques ne sont pas propagées comme règles métier.

Toute modification qui ajoute une dépendance interdite doit être bloquante.

### 5.3 Qualité Java

Vérifier que le code suit les [Java Coding Guidelines](./java-coding-guidelines.md) :

- noms explicites ;
- responsabilité unique ;
- classes, méthodes et objets immutables lorsqu’adapté ;
- absence de duplication inutile ;
- gestion explicite de `null` ;
- exceptions métier cohérentes ;
- paramètres limités ;
- collections immutables ou défensivement copiées ;
- utilisation pertinente des fonctionnalités Java modernes ;
- aucun framework technique dans le Domain ;
- aucune logique métier cachée dans les contrôleurs ou adaptateurs ;
- aucune variable locale ne doit utiliser `var`.

Exemple conforme :

```java
OrderPort orderPort = new JpaOrderAdapter();
Optional<Order> order = orderPort.findById(orderId);
```

Exemple interdit :

```java
var orderPort = new JpaOrderAdapter();
var order = orderPort.findById(orderId);
```

### 5.4 Tests

Toute modification comporte un niveau de test adapté à son risque.

Pour le module Domain :

- les tests doivent passer par un use case ou une entrée comportementale définie ;
- les dépendances secondaires doivent être isolées avec mocks ou stubs ;
- les tests doivent suivre Given-When-Then lorsque cela améliore la lisibilité ;
- les tests doivent vérifier les règles métier et les effets observables ;
- les assertions ne doivent pas porter sur des détails d’implémentation sans valeur ;
- les fakes maison ne doivent pas être ajoutés par défaut.

Pour le module Application :

- les tests doivent couvrir les contrats HTTP ;
- les entrées invalides doivent être vérifiées ;
- les mappings doivent être testés ;
- les réponses HTTP doivent correspondre au contrat ;
- les mocks ou stubs doivent isoler les use cases lorsqu’approprié.

Pour le module Infrastructure :

- les adaptateurs doivent être testés à leur frontière technique ;
- les mappings vers les objets métier doivent être vérifiés ;
- les erreurs techniques doivent être converties correctement ;
- les tests ne doivent pas dupliquer les tests des règles métier.

Consulter les directives sous `docs/agents/instructions/testing/`.

### 5.5 Documentation

Une modification doit être accompagnée de la documentation nécessaire :

- API REST modifiée : contrat API et exemples à mettre à jour ;
- fonctionnalité modifiée : spécification et critères d’acceptation à mettre à jour ;
- architecture modifiée : diagrammes, dépendances et responsabilités à mettre à jour ;
- convention modifiée : directive détaillée et liens associés à mettre à jour ;
- commande modifiée : README et instructions associées à mettre à jour ;
- changement incompatible : migration ou avertissement explicite.

Consulter les [Documentation Guidelines](./documentation-guidelines.md).

## 6. Priorité des commentaires

### 6.1 Bloquant

Utiliser un commentaire bloquant lorsqu’une modification :

- viole une exigence explicite ;
- casse l’architecture ;
- introduit une régression ;
- expose des données sensibles ;
- casse un contrat public ;
- introduit une erreur métier importante ;
- rend les tests incorrects ou trompeurs ;
- supprime une couverture nécessaire ;
- introduit une dépendance circulaire ;
- empêche le build ou les tests de réussir ;
- introduit une variable locale déclarée avec `var`.

Les commentaires bloquants doivent empêcher l’intégration jusqu’à correction.

### 6.2 Important

Utiliser un commentaire important lorsqu’une modification :

- dégrade nettement la maintenabilité ;
- crée une duplication significative ;
- introduit une responsabilité mal placée ;
- rend le comportement difficile à comprendre ;
- manque de test sur un cas à risque ;
- crée une divergence avec une convention publiée ;
- augmente inutilement le couplage ;
- introduit un fake maison alors qu’un mock ou stub suffit.

### 6.3 Suggestion

Utiliser une suggestion lorsqu’une modification :

- pourrait être simplifiée ;
- présente une nomenclature plus claire possible ;
- peut être mieux organisée ;
- améliore la lisibilité sans changer le comportement ;
- réduit légèrement la complexité.

### 6.4 Question

Utiliser une question lorsqu’une information nécessaire est absente :

- règle métier incertaine ;
- attente utilisateur ambiguë ;
- comportement côté erreur non spécifié ;
- décision technique non documentée ;
- compatibilité non connue ;
- périmètre de modification ambigu.

### 6.5 Format recommandé

```markdown
**Priorité : Bloquant**

**Constat**
<Description précise du problème>

**Impact**
<Conséquence possible>

**Proposition**
<Action concrète recommandée>

**Référence**
<Lien vers la règle ou le fichier concerné>
```

## 7. Processus de revue

### 7.1 Avant la revue

Le relecteur doit vérifier :

- le périmètre de la modification ;
- l’objectif fonctionnel ;
- les critères d’acceptation ;
- les modules impactés ;
- les tests ajoutés ou modifiés ;
- la documentation associée ;
- les éventuelles migrations ou changements incompatibles.

Une modification trop large doit être découpée lorsque les changements peuvent être évalués indépendamment.

### 7.2 Lecture initiale

Lire dans cet ordre :

1. le titre et la description de la modification ;
2. les tests ajoutés ;
3. les changements du Domain ;
4. les changements d’Application ;
5. les changements d’Infrastructure ;
6. les fichiers Gradle ;
7. la documentation associée.

### 7.3 Vérification du comportement

Pour chaque exigence vérifiée :

- identifier un test qui couvre le comportement ;
- vérifier les scénarios valides ;
- vérifier les scénarios invalides ;
- vérifier les effets secondaires ;
- vérifier les règles métier ;
- vérifier les résultats visibles ;
- vérifier les contrats exposés.

Les assertions doivent porter sur le résultat observable ou sur une interaction essentielle.

## 8. Doubles de test

### 8.1 Règle générale

Les mocks et stubs sont acceptés.

Les mocks doivent être utilisés pour vérifier une interaction nécessaire.
Les stubs doivent être utilisés pour fournir un résultat déterministe.
Les fakes maison ne doivent pas être ajoutés par défaut lorsqu’un mock ou stub suffit.

Règles :

- initialiser uniquement les comportements nécessaires au test ;
- ne pas ajouter de comportement générique ou inutilisé ;
- ne pas reproduire toute une implémentation métier dans un double ;
- supprimer les doubles devenus inutiles ;
- tester le comportement observable plutôt que les détails d’implémentation.

### 8.2 Tests du module Domain

Les tests du Domain doivent :

- passer par un use case ou une entrée comportementale définie ;
- dépendre des interfaces ou ports du Domain ;
- utiliser des mocks ou stubs pour les ports secondaires ;
- vérifier les règles métier et les effets observables ;
- éviter les assertions sur des détails internes sans valeur ;
- éviter la création de repositories fictifs complets.

Exemple :

```java
@ExtendWith(MockitoExtension.class)
class CreateOrderUseCaseTest {
    @Mock
    private OrderPort orderPort;

    @InjectMocks
    private CreateOrderUseCase useCase;

    @Test
    void shouldCreateOrder() {
        CreateOrderCommand command = new CreateOrderCommand(customerId, orderLines);

        Order result = useCase.execute(command);

        assertThat(result).isNotNull();
    }
}
```

### 8.3 Tests du module Application

Les tests Application doivent :

- vérifier les contrats HTTP ;
- vérifier la validation des entrées ;
- vérifier les mappings ;
- vérifier les réponses et les erreurs ;
- utiliser des mocks ou stubs pour isoler les use cases ;
- éviter de retester toutes les règles couvertes dans le Domain ;
- éviter les vérifications excessivement liées aux appels internes.

### 8.4 Tests du module Infrastructure

Les tests Infrastructure doivent :

- vérifier les mappings techniques et métier ;
- vérifier les adaptations des ports du Domain ;
- vérifier les intégrations techniques à leur frontière ;
- utiliser mocks ou stubs pour les clients externes lorsque approprié ;
- éviter de dupliquer les tests des règles métier.

### 8.5 Lisibilité des tests

Les tests doivent être :

- indépendants ;
- déterministes ;
- faciles à nommer ;
- faciles à localiser ;
- orientés vers un comportement ;
- courts ;
- dépourvus de données inutiles ;
- exempts d’initialisations répétées non pertinentes.

## 9. Revue Git

### 9.1 Périmètre du commit

Vérifier que chaque modification :

- correspond à un objectif identifiable ;
- reste limitée à un sujet ;
- ne mélange pas fonctionnalité, formatage et refactorisation sans raison ;
- contient les tests nécessaires ;
- contient la documentation nécessaire ;
- ne modifie pas involontairement des fichiers sans rapport ;
- respecte les conventions du dépôt.

Consulter les [Git Guidelines](./git-guidelines.md).

### 9.2 Message de commit

Les messages doivent suivre Conventional Commits, rester impératifs et expliquer la motivation lorsqu’un corps est nécessaire.

Exemples :

```text
feat(order): add order confirmation use case
fix(payment): prevent duplicate payment requests
docs(review): add code review conventions
```

Éviter :

```text
Update code
Fix stuff
misc changes
```

## 10. Revue de la documentation

Vérifier que la documentation :

- utilise les noms exacts des modules ;
- utilise Java 21 lorsqu’une version Java est indiquée ;
- utilise les commandes Gradle du projet ;
- respecte l’architecture hexagonale ;
- contient uniquement des liens relatifs valides ;
- utilise les blocs de code avec leur langage ;
- reste cohérente avec `README.md`, `FEATURES.md` et `AGENTS.md` ;
- évite les informations obsolètes ;
- évite les duplications inutiles ;
- ne contient aucun exemple Java utilisant `var`.

Consulter les [Documentation Guidelines](./documentation-guidelines.md).

## 11. Revue finale

### 11.1 Vérification du build

Avant d’approuver une modification :

1. vérifier que le build a été exécuté ;
2. vérifier que les tests concernés ont été exécutés ;
3. analyser les tests échoués ;
4. vérifier les warnings liés à la modification ;
5. confirmer que les fichiers générés ne sont pas modifiés sans nécessité ;
6. confirmer que les dépendances Gradle sont cohérentes ;
7. confirmer que la documentation correspond au comportement.

Exemple Linux/macOS :

```bash
./gradlew build
./gradlew test
```

Exemple Windows :

```powershell
.\gradlew.bat build
.\gradlew.bat test
```

### 11.2 Critères d’approbation

Une modification peut être approuvée lorsque :

- les exigences fonctionnelles sont satisfaites ;
- les frontières architecturales sont respectées ;
- les règles Java sont respectées ;
- aucun `var` n’est introduit ;
- les tests sont ciblés et lisibles ;
- les mocks et stubs sont utilisés judicieusement ;
- aucune fake maison inutile n’a été ajoutée ;
- les erreurs sont couvertes ;
- la documentation est à jour ;
- les commentaires bloquants sont résolus.

## 12. Checklist finale

- [x] le périmètre est compris ;
- [x] les exigences fonctionnelles sont vérifiées ;
- [x] les critères d’acceptation sont vérifiés ;
- [x] les dépendances entre modules sont conformes ;
- [x] les règles Java sont respectées ;
- [x] aucune variable locale ne déclare de type avec `var` ;
- [x] les tests sont ciblés et lisibles ;
- [x] les mocks et stubs sont utilisés judicieusement ;
- [x] aucune fake maison inutile n’a été ajoutée ;
- [x] les contrats API sont à jour ;
- [x] la documentation est synchronisée ;
- [x] les liens sont valides ;
- [x] les messages de commit sont conformes ;
- [x] le build et les tests ont été exécutés ;
- [x] les commentaires bloquants sont résolus.
