# Development Workflow Instructions

## 1. Objectif

Ces directives définissent le déroulement du développement du projet
**Bel'Air's Buvette**.

Le workflow doit permettre de :

- clarifier une demande avant l’implémentation ;
- préserver l’architecture hexagonale ;
- produire une modification petite et vérifiable ;
- appliquer la démarche TDD Red-Green-Refactor ;
- exécuter les bonnes vérifications Gradle ;
- synchroniser code, tests et documentation ;
- préparer une modification intégrable et facile à relire.

## 2. Sources de référence

Avant toute implémentation, consulter :

- `AGENTS.md` ;
- [Java Coding Guidelines](./coding/java-coding-guidelines.md) ;
- [Code Review Guidelines](./coding/code-review-guidelines.md) ;
- [Documentation Guidelines](./coding/documentation-guidelines.md) ;
- [Git Guidelines](./coding/git-guidelines.md) ;
- [AGENTS.md Maintenance Guidelines](./coding/agents-md-maintenance-guidelines.md) ;
- [Domain Testing Philosophy](./testing/domain-testing.instructions.md) ;
- [Application Testing Philosophy](./testing/application-testing.instructions.md) ;
- [Infrastructure Testing Philosophy](./testing/infrastructure-testing.instructions.md) ;
- `FEATURES.md` et `docs/features/` ;
- `README.md` ;
- les fichiers Gradle du module concerné.

## 3. Préparation

Avant d’écrire du code :

1. lire les critères d’acceptation ;
2. lire les directives du module concerné ;
3. identifier les classes ou ports existants ;
4. rechercher les tests similaires ;
5. vérifier les conventions de nommage ;
6. vérifier les dépendances Gradle ;
7. déterminer les fichiers à modifier ;
8. déterminer les tests à ajouter ;
9. déterminer la documentation à mettre à jour ;
10. définir une séquence d’étapes vérifiables.

Ne pas démarrer une implémentation complète sans définir le comportement attendu.

Une demande est ambiguë lorsqu’elle ne permet pas de déterminer :

- le résultat attendu ;
- les règles métier ;
- les modules concernés ;
- les ports ou adaptateurs impactés ;
- les contrats REST ou techniques concernés ;
- les tests nécessaires ;
- les modifications cassantes ;
- les critères d’acceptation.

Dans ces situations, demander une clarification ou proposer un découpage.

## 4. Respecter l’architecture hexagonale

Avant d’écrire du code :

- identifier le port primaire ou secondaire concerné ;
- conserver les règles métier dans le module Domain ;
- conserver les contrats, DTO et mappings dans Application ;
- implémenter les ports techniques dans Infrastructure ;
- vérifier les dépendances Gradle ;
- éviter les dépendances circulaires ;
- ne pas ajouter Spring, JPA ou des clients externes au Domain ;
- ne pas déplacer une règle métier dans un contrôleur ou adaptateur.

### 4.1 Ports secondaires

Les ports secondaires du Domain doivent utiliser le suffixe `Port`.
Les implémentations techniques doivent utiliser le suffixe `Adapter`.

```java
public interface OrderPort {
    Optional<Order> findById(OrderId id);
    void save(Order order);
}

public class JpaOrderAdapter implements OrderPort {
    // Implémentation JPA
}
```

Ne pas utiliser `Repository`, `Gateway` ou `Service` pour désigner un port secondaire
sans justification métier.

## 5. Démarche TDD

Le développement suit les phases Red-Green-Refactor.

### 5.1 Phase Red

Dans la phase Red :

- écrire un test qui échoue pour la bonne raison ;
- commencer par le comportement métier observable ;
- utiliser un nom décrivant le scénario ;
- suivre Given-When-Then lorsque cela améliore la lisibilité ;
- vérifier que le test échoue avant d’écrire l’implémentation ;
- ne pas modifier la production pour faire passer immédiatement le test ;
- ne pas combiner plusieurs comportements indépendants dans un même test.

Le test doit échouer parce que :

- la fonctionnalité n’existe pas ;
- la règle n’est pas implémentée ;
- le comportement actuel est incorrect.

Il ne doit pas échouer parce que :

- une classe est mal importée ;
- une signature n’a pas été prévue ;
- une dépendance est mal configurée ;
- le test contient une erreur.

```java
@Test
void givenValidOrder_whenConfirm_thenOrderIsConfirmed() {
    // Given
    ConfirmOrderCommand command = new ConfirmOrderCommand(orderId);

    // When
    Order result = useCase.execute(command);

    // Then
    assertThat(result.status()).isEqualTo(OrderStatus.CONFIRMED);
}
```

### 5.2 Phase Green

Dans la phase Green :

- écrire uniquement le code nécessaire pour faire passer le test ;
- respecter les conventions Java ;
- ne pas utiliser `var` ;
- utiliser les ports secondaires du Domain ;
- utiliser mocks ou stubs pour isoler les dépendances ;
- ne pas créer de fake maison par défaut ;
- ne pas ajouter une fonctionnalité non demandée ;
- exécuter le test ciblé ;
- vérifier les tests existants concernés.

Exemple avec Mockito pour un test unitaire :

```java
@ExtendWith(MockitoExtension.class)
class ConfirmOrderUseCaseTest {
    @Mock
    private OrderPort orderPort;

    @InjectMocks
    private ConfirmOrderUseCase useCase;

    @Test
    void givenExistingOrder_whenConfirm_thenOrderIsConfirmed() {
        ConfirmOrderCommand command =
            new ConfirmOrderCommand(orderId);

        Order result = useCase.execute(command);

        assertThat(result.status())
            .isEqualTo(OrderStatus.CONFIRMED);
    }
}
```

### 5.3 Phase Refactor

Dans la phase Refactor :

- améliorer les noms ;
- extraire les méthodes trop complexes ;
- supprimer les duplications pertinentes ;
- simplifier les conditions ;
- conserver les responsabilités ;
- rendre les tests plus lisibles ;
- vérifier que les tests restent verts ;
- ne pas ajouter une nouvelle fonctionnalité ;
- ne pas modifier les contrats publics sans justification.

Après refactorisation :

```bash
./gradlew test
```

Sur Windows :

```powershell
.\gradlew.bat test
```

## 6. Implémentation par module

### 6.1 Module Domain

Ordre recommandé :

1. écrire le test du use case ;
2. définir ou adapter le port primaire ;
3. définir les ports secondaires nécessaires ;
4. ajouter les types métier nécessaires ;
5. implémenter la règle dans le use case ou le modèle métier ;
6. isoler les dépendances avec mocks ou stubs ;
7. exécuter les tests Domain ;
8. mettre à jour la documentation fonctionnelle si nécessaire.

Le Domain ne doit pas dépendre de Spring, JPA, Application ou Infrastructure.
Les ports secondaires doivent être nommés avec le suffixe `Port`.

Les tests Domain doivent :

- passer par un use case ;
- utiliser mocks ou stubs pour les ports secondaires ;
- suivre Given-When-Then ;
- vérifier les règles métier et les effets observables ;
- éviter les fakes maison complets ;
- ne pas utiliser `var`.

### 6.2 Module Application

Ordre recommandé :

1. définir ou adapter le contrat HTTP ;
2. ajouter ou modifier les DTO ;
3. ajouter ou modifier le contrôleur ;
4. convertir l’entrée en commande ou requête Domain ;
5. appeler le use case ;
6. mapper le résultat vers le DTO ;
7. définir les réponses d’erreur ;
8. ajouter les tests du contrat ;
9. mettre à jour OpenAPI ou la documentation associée ;
10. exécuter les tests Application.

Les contrôleurs doivent rester minces.
Les règles métier doivent rester dans le Domain.
Les DTO ne doivent pas remplacer les objets métier du Domain.

Les tests Application doivent :

- vérifier le contrat HTTP ;
- vérifier le status code ;
- vérifier les validations ;
- vérifier les mappings ;
- vérifier les réponses et erreurs ;
- ne pas retester toutes les règles Domain ;
- ne pas utiliser `MockitoExtension` dans les tests d’intégration Spring.

### 6.3 Module Infrastructure

Ordre recommandé :

1. identifier le port du Domain à implémenter ;
2. définir les composants techniques nécessaires ;
3. implémenter l’adaptateur ;
4. ajouter les mappings entre données techniques et objets métier ;
5. ajouter les tests d’intégration nécessaires ;
6. vérifier les migrations ;
7. exécuter les tests Infrastructure ;
8. mettre à jour la documentation technique.

Les adaptateurs doivent implémenter des interfaces `*Port`.
Les annotations techniques doivent rester hors du Domain.
Les tests Infrastructure doivent vérifier les mappings, adaptateurs et migrations
sans dupliquer les règles métier Domain.

## 7. Tests unitaires

Les tests unitaires utilisent :

- `@ExtendWith(MockitoExtension.class)` ;
- `@Mock` pour isoler les dépendances ;
- `@InjectMocks` pour instancier le composant testé ;
- AssertJ pour les assertions ;
- un style fluent autant que possible.

```java
assertThat(result.status())
    .isEqualTo(OrderStatus.CONFIRMED);

assertThat(results)
    .isNotEmpty()
    .allSatisfy(order -> assertThat(order.status()).isNotNull());
```

Les fakes maison ne doivent pas être ajoutés par défaut lorsqu’un mock ou stub suffit.

## 8. Tests d’intégration

### 8.1 Objectif

Les tests d’intégration vérifient les interactions entre plusieurs composants
ou entre le projet et une technologie externe.

Ils ne doivent pas remplacer :

- les tests unitaires du Domain ;
- les tests du contrat Application ;
- les tests ciblés des règles métier.

### 8.2 Meta-annotation Application

Les tests d’intégration Application doivent partager une meta-annotation commune.
La meta-annotation initialisera Spring, MockMvc, les données communes et les mocks nécessaires.

```java
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@SqlMergeMode(SqlMergeMode.MergeMode.MERGE)
@Sql(
    scripts = "/sql/cleanup.sql",
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
@Sql(
    scripts = "/sql/cleanup.sql",
    executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD
)
public @interface ApplicationIntegrationTest {
}
```

Nettoie la base avant chaque test pour garantir un état initial propre.
Nettoie également après chaque test pour éviter les effets sur les tests suivants.

Le script `cleanup.sql` doit respecter les contraintes de clés étrangères
et supprimer les lignes enfants avant les lignes parentes.

Utilisation :

```java
@ApplicationIntegrationTest
class OrderControllerIT {
}
```

Les données spécifiques à un scénario doivent être ajoutées sur la classe ou la méthode :

```java
@Sql(
    scripts = "/sql/order-pending.sql",
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
@Test
void givenPendingOrder_whenConfirm_thenOrderIsConfirmed() {
    // Test
}
```

Avec `@SqlMergeMode(MERGE)`, les déclarations SQL de la meta-annotation
et celles du test sont combinées au lieu d’écraser les scripts globaux.

### 8.3 Contexte Spring unique

Ne pas créer plusieurs contextes Spring pour des variations qui peuvent être partagées.

Ne pas répéter `@SpringBootTest`, `@AutoConfigureMockMvc` ou des profils différents
sur chaque classe d’intégration sans justification technique réelle.

Plusieurs contextes provoquent plusieurs boots du contexte Spring,
augmentent fortement le temps de build et rendent les tests moins isolés.

Toutes les classes d’intégration Application doivent autant que possible utiliser
la même meta-annotation et le même profil de test.

Une meta-annotation séparée n’est acceptable que lorsqu’une technologie,
un profil ou une configuration Spring incompatible impose réellement un contexte différent.

### 8.4 MockMvcTester

Les tests d’intégration HTTP doivent utiliser `MockMvcTester`.
Ne pas mélanger `MockMvc`, `MockMvcTester` et RestAssured dans un même test
sans justification explicite.

```java
@ApplicationIntegrationTest
class OrderControllerIT {
    @Autowired
    private MockMvcTester mockMvcTester;

    @Test
    void shouldCreateOrder() {
        MvcTestResult response = mockMvcTester.post()
            .uri("/api/orders")
            .contentType(MediaType.APPLICATION_JSON)
            .content("""
                {
                    "customerId": "customer-1",
                    "items": []
                }
                """)
            .exchange();

        assertThat(response)
            .hasStatusOk()
            .bodyJson()
            .extractingPath("$.status")
            .isEqualTo("CREATED");
    }
}
```

Ne pas utiliser `MockitoExtension` dans les tests d’intégration Spring.
Utiliser une meta-annotation Spring ou le mécanisme de mock compatible avec Spring
pris en charge par la version du projet.

### 8.5 Testcontainers

Utiliser Testcontainers pour les tests Infrastructure lorsqu’une base ou
un service externe réel doit être vérifié.

```java
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@Testcontainers
@SqlMergeMode(SqlMergeMode.MergeMode.MERGE)
@Sql(
    scripts = "/sql/cleanup.sql",
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
@Sql(
    scripts = "/sql/cleanup.sql",
    executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD
)
public @interface InfrastructureIntegrationTest {
}
```

```java
@InfrastructureIntegrationTest
class JpaOrderAdapterIT {
    @Container
    static PostgreSQLContainer<?> postgres =
        new PostgreSQLContainer<>("postgres:15")
            .withDatabaseName("buvette_test")
            .withUsername("test")
            .withPassword("test");

    @Test
    void shouldSaveAndLoadOrder() {
        // Test réel de l’adaptateur JPA.
    }
}
```

Testcontainers ne doit pas remplacer :

- les tests unitaires ;
- les tests des règles Domain ;
- les tests simples de mapping sans technologie réelle.

Ne pas utiliser `MockitoExtension` dans les tests Testcontainers.

### 8.6 Assertions AssertJ-DB

Pour une création ou une mise à jour persistée, vérifier l’état de la base
avec AssertJ-DB.

```java
Table orders = new Table(dataSource, "orders");

assertThat(orders)
    .hasNumberOfRows(1)
    .row()
    .value("customer_id")
    .isEqualTo("customer-1")
    .value("status")
    .isEqualTo("CREATED");
```

Pour une mise à jour :

```java
assertThat(new Table(dataSource, "orders"))
    .row()
    .value("customer_id")
    .isEqualTo("customer-1")
    .value("status")
    .isEqualTo("CONFIRMED")
    .value("updated_at")
    .isNotNull();
```

AssertJ vérifie les objets, exceptions, collections et réponses.
AssertJ-DB vérifie les lignes, colonnes, nombres de lignes et valeurs persistées.

Pour une opération transactionnelle échouée :

```java
assertThatThrownBy(() -> useCase.execute(command))
    .isInstanceOf(InvalidOrderException.class);

assertThat(new Table(dataSource, "orders"))
    .hasNumberOfRows(0);
```

### 8.7 Scripts SQL

Les scripts SQL doivent :

- être déterministes ;
- être placés dans les ressources de test ;
- respecter les clés étrangères ;
- utiliser des données fictives ;
- nettoyer les données dans le bon ordre ;
- être faciles à identifier par scénario ;
- ne pas contenir de secret ni de chemin absolu.

Exemples de scripts :

```text
application/src/test/resources/sql/cleanup.sql
application/src/test/resources/sql/order-pending.sql
infrastructure/src/test/resources/sql/cleanup.sql
```

### 8.8 Nommage

Les tests unitaires utilisent le suffixe `Test`.
Les tests d’intégration utilisent le suffixe `IT`.

Exemples :

```text
ConfirmOrderUseCaseTest
OrderControllerIT
JpaOrderAdapterIT
FlywayMigrationIT
```

Les variables locales doivent toujours avoir un type explicite.
N’utiliser aucun `var` dans les tests ou dans la documentation.

## 9. Dépendances Gradle

Les dépendances communes suivantes sont disponibles dans les trois modules :

- JUnit Jupiter ;
- Mockito Jupiter ;
- AssertJ Core ;
- AssertJ-DB ;
- Testcontainers Core ;
- Testcontainers JUnit Jupiter ;
- Testcontainers PostgreSQL.

Avant d’ajouter une dépendance :

1. vérifier qu’elle n’existe pas déjà ;
2. déterminer le module qui l’utilise réellement ;
3. vérifier `build-logic/` ;
4. ajouter la dépendance au module concerné ;
5. éviter Spring, JPA ou les clients externes dans Domain ;
6. vérifier les tests ciblés ;
7. exécuter le build complet si plusieurs modules sont concernés.

`MockMvcTester`, `@SpringBootTest` et `@AutoConfigureMockMvc` sont disponibles dans
le module Application, qui utilise Spring Boot 4.2.0 avec Java 21. Conserver la version
centralisée dans `gradle/libs.versions.toml` et éviter d’ajouter des dépendances Spring
dans Domain.

## 10. Validation avant finalisation

Après une modification :

- relire chaque fichier modifié ;
- vérifier les imports ;
- vérifier les types locaux ;
- vérifier qu’aucun `var` n’est utilisé ;
- vérifier les ports secondaires nommés avec `Port` ;
- vérifier les adaptateurs nommés avec `Adapter` ;
- vérifier les mocks, stubs et doubles de test ;
- vérifier les assertions AssertJ et AssertJ-DB ;
- vérifier les scripts `@Sql` ;
- vérifier que les tests d’intégration réutilisent un seul contexte Spring ;
- vérifier les liens et exemples documentaires ;
- vérifier qu’aucun fichier généré n’est ajouté ;
- vérifier qu’aucun secret n’est ajouté.

## 11. Commandes Gradle

Pour le module Domain :

```bash
./gradlew :domain:test
```

Pour le module Application :

```bash
./gradlew :application:test
```

Pour le module Infrastructure :

```bash
./gradlew :infrastructure:test
```

Pour une validation transversale :

```bash
./gradlew build
./gradlew test
```

Sur Windows :

```powershell
.\gradlew.bat :domain:test
.\gradlew.bat :application:test
.\gradlew.bat :infrastructure:test
.\gradlew.bat build
.\gradlew.bat test
```

## 12. Finalisation Git

Avant le commit :

- vérifier `git status` ;
- vérifier `git diff --stat` ;
- vérifier `git diff` ;
- ne pas ajouter les fichiers sous `build/` ;
- ne pas ajouter les fichiers IDE locaux ;
- ne pas ajouter de secret ;
- utiliser un commit atomique ;
- suivre Conventional Commits ;
- mettre à jour la documentation associée ;
- utiliser `git rebase main` pour mettre à jour une branche locale ;
- utiliser `git push --force-with-lease` uniquement sur une branche personnelle réécrite ;
- ne jamais utiliser `git push --force`.

## 13. Checklist finale

- [x] l’objectif est clairement compris ;
- [x] les critères d’acceptation sont vérifiés ;
- [x] l’architecture hexagonale est respectée ;
- [x] les règles métier sont dans le Domain ;
- [x] les ports secondaires utilisent `Port` ;
- [x] les adaptateurs utilisent `Adapter` ;
- [x] aucune variable locale ne déclare `var` ;
- [x] les mocks ou stubs sont utilisés conformément aux directives ;
- [x] aucun fake maison inutile n’a été ajouté ;
- [x] la démarche TDD est suivie ;
- [x] les tests unitaires utilisent Mockito, AssertJ et des types explicites ;
- [x] les tests d’intégration utilisent une meta-annotation Spring commune ;
- [x] aucun contexte Spring multiple n’est créé sans justification ;
- [x] les tests HTTP utilisent MockMvcTester ;
- [x] les tests persistants utilisent AssertJ-DB ;
- [x] les données SQL sont injectées avec `@Sql` ;
- [x] le cleanup SQL est exécuté avant et après chaque test ;
- [x] les scripts SQL sont fusionnés avec `@SqlMergeMode(MERGE)` ;
- [x] Testcontainers est utilisé uniquement lorsqu’il apporte une valeur réelle ;
- [x] les tests du module concerné passent ;
- [x] le build complet passe lorsqu’il est nécessaire ;
- [x] la documentation est synchronisée ;
- [x] aucun fichier généré ou secret n’est ajouté ;
- [x] les changements sont prêts pour revue.
