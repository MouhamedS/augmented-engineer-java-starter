# Documentation Guidelines

## 1. Informations générales

Ces directives définissent les conventions de documentation du projet **Bel'Air's Buvette**.
Elles visent à produire une documentation claire, maintenable et cohérente pour les
contributeurs humains et les outils automatisés travaillant dans ce dépôt.

Toute documentation ajoutée ou modifiée doit respecter ces conventions.

## 2. Objectifs de la documentation

La documentation doit permettre à un lecteur de :

- comprendre rapidement le projet et son architecture ;
- installer, compiler et exécuter l'application ;
- identifier les responsabilités de chaque module ;
- retrouver les règles métier, les décisions techniques et leurs motivations ;
- modifier ou étendre le code sans mettre en danger les frontières architecturales ;
- contribuer avec des conventions de formatage, de test et de revue cohérentes ;
- distinguer les informations stables des procédures opérationnelles.

La documentation ne doit pas reproduire inutilement le code. Elle doit expliquer les concepts,
les décisions, les intentions et les procédures qui ne ressortent pas clairement du code source.

## 3. Sources de référence

Avant de rédiger ou de modifier une documentation technique, consulter :

- `README.md` pour la présentation générale du projet ;
- `AGENTS.md` comme point d'entrée central vers les directives du dépôt ;
- `FEATURES.md` pour les fonctionnalités, histoires utilisateur et critères d'acceptation ;
- `docs/features/` pour les spécifications fonctionnelles détaillées ;
- `docs/agents/instructions/` pour les conventions opérationnelles détaillées ;
- les fichiers présents dans `build-logic/` pour comprendre les conventions Gradle.

Les nouvelles directives doivent rester cohérentes avec ces sources.

## 4. Documentation adaptée à l'architecture

La documentation doit respecter la séparation entre les trois modules :

- **Domain** : règles métier, use cases, ports, entités, objets valeur et services métier ;
- **Application** : exposition REST, DTO, validation des entrées, mapping et contrats API ;
- **Infrastructure** : implémentations techniques, persistance, adaptations de ports et intégrations externes.

Ne pas placer une décision technique d'Infrastructure dans la documentation du Domain.
Ne pas documenter une règle métier uniquement dans une description de contrôleur.

La documentation doit expliciter les dépendances entre modules sans contredire l'architecture
hexagonale du projet.

## 5. Structure de la documentation

Les documents doivent être placés selon leur nature :

- `README.md`, `README_fr.md`, `README_es.md` : présentation générale, installation, démarrage
  et commandes principales ;
- `FEATURES.md`, `FEATURES_fr.md`, `FEATURES_es.md` : liste des fonctionnalités et planification ;
- `docs/features/` : spécifications détaillées des fonctionnalités et critères d'acceptation ;
- `AGENTS.md` : point d'entrée central décrivant l'architecture, les responsabilités
  et les liens vers les directives détaillées ;
- `docs/agents/instructions/` : instructions opérationnelles communes, organisées par sujet ;
- `docs/agents/instructions/coding/` : conventions liées au code, à Git, à la documentation
  et aux revues ;
- `docs/agents/instructions/testing/` : stratégies de test spécifiques aux modules ;
- `docs/agents/instructions/development-workflow.instructions.md` : déroulement du travail de développement.

Les fichiers sous `docs/agents/instructions/` ne décrivent pas un agent particulier. Ils constituent
les règles communes du dépôt. `AGENTS.md` les référence afin de centraliser l'accès aux instructions
sans dupliquer leur contenu.

## 6. Organisation des fichiers Markdown

### 6.1 Langue

- Utiliser l'anglais pour les documents techniques du dépôt, sauf demande contraire.
- Conserver les traductions du README et des fichiers de fonctionnalités synchronisées.
- Si une traduction existe, ne pas introduire d'information absente des autres versions.
- Employer les termes techniques Java, Gradle et architecturaux existants dans le projet.

### 6.2 Titres

- Utiliser un seul titre principal `#` par fichier.
- Incrémenter les titres avec `##`, `###` et `####` uniquement lorsque nécessaire.
- Employer des titres descriptifs.
- Éviter les sauts arbitraires de niveau.

Exemple :

```markdown
# Documentation Guidelines

## Documentation des fonctionnalités

### Structure d'une spécification
```

### 6.3 Liens internes

- Préférer les liens relatifs.
- Vérifier que chaque lien cible un fichier existant.
- Ne pas utiliser de chemins absolus locaux.
- Corriger tous les liens impactés après un déplacement ou un renommage.

Exemples :

```markdown
[Java Coding Guidelines](./java-coding-guidelines.md)
[Application Testing Philosophy](../testing/application-testing.instructions.md)
```

### 6.4 Responsabilité du contenu

Chaque document doit avoir :

- un sujet clairement identifiable ;
- des règles indépendantes de leur auteur ;
- un niveau de détail adapté à son usage ;
- des liens vers les documents voisins ;
- des exemples lorsqu'ils facilitent l'application des règles.

Ne pas dupliquer les instructions présentes dans `AGENTS.md`. Conserver une seule source pour
chaque convention détaillée.

## 7. Principes de rédaction

### 7.1 Écrire pour la lecture rapide

Une documentation technique doit permettre au lecteur de trouver rapidement :

- ce qui doit être fait ;
- pourquoi cette règle existe ;
- où elle s'applique ;
- quel exemple concret l'applique ;
- quel document consulter pour plus de détails.

Privilégier :

- des phrases courtes ;
- des listes pour les règles ;
- des tableaux pour les comparaisons ;
- des exemples proches du code ;
- des liens vers les autres sources du dépôt.

### 7.2 Utiliser un langage précis

- Employer « doit » ou « ne doit pas » pour les règles obligatoires.
- Employer « peut » pour les choix autorisés.
- Employer « recommande » ou « privilégie » pour les préférences.
- Utiliser les noms Java, Gradle ou techniques exacts.
- Éviter les formulations vagues lorsqu'une règle doit être appliquée uniformément.

Exemple conforme :

```markdown
Le module Domain ne doit dépendre ni de Application ni de Infrastructure.
Les ports secondaires doivent être définis dans le module Domain.
```

Exemple à éviter :

```markdown
Il vaut mieux essayer de garder le Domain indépendant.
```

### 7.3 Expliquer le contexte

Accompagner une règle de son intention lorsqu'elle n'est pas évidente.

Exemple :

```markdown
Les dépendances entre modules doivent être visibles dans les fichiers Gradle.
Cela évite les références circulaires et rend les frontières architecturales vérifiables.
```

Ajouter une justification lorsque :

- la règle évite une erreur connue ;
- elle protège une frontière architecturale ;
- elle concerne une compatibilité particulière ;
- plusieurs implémentations sont possibles.

### 7.4 Format des règles

Pour chaque règle importante, utiliser cette structure :

1. l'objectif ;
2. la règle ;
3. les exceptions éventuelles ;
4. l'exemple conforme ;
5. l'exemple à éviter.

### 7.5 Éviter la redondance

- Ne pas reproduire une règle complète dans plusieurs documents.
- Référencer la source officielle avec un lien relatif.
- Ne recopier dans `AGENTS.md` que le résumé nécessaire.
- Maintenir une seule source pour chaque convention.
- Mettre à jour les liens lors des renommages ou déplacements.

Exemple :

```markdown
Pour les conventions Java, suivre les
[Java Coding Guidelines](./java-coding-guidelines.md).
```

### 7.6 Éviter les assertions temporelles

- Ne pas écrire « sera bientôt ajouté » ou « actuellement en cours » sans date de suivi.
- Ne pas documenter une fonction provisoire comme une capacité stable.
- Indiquer clairement si une procédure concerne le socle actuel ou une évolution prévue.
- Supprimer les sections obsolètes plutôt que les maintenir comme vraies.

### 7.7 Mettre à jour avec le code

Une modification du code qui change une commande de démarrage, une dépendance, une architecture,
un contrat REST ou une stratégie de test doit être accompagnée de la mise à jour documentaire appropriée.

Vérifier les références dans :

- `README.md` et ses traductions ;
- `AGENTS.md` ;
- `docs/agents/instructions/` ;
- `docs/features/` ;
- les exemples et commandes de test.

## 8. Documentation du code Java

### 8.1 Documentation des API publiques

Utiliser JavaDoc pour documenter :

- les ports publics du module Domain ;
- les use cases accessibles depuis Application ;
- les API REST exposées ;
- les classes dont le rôle architectural est important ;
- les méthodes dont les règles métier ne sont pas évidentes ;
- les exceptions métier pouvant être levées.

JavaDoc doit décrire :

- l'intention de l'élément ;
- les paramètres ;
- le résultat ;
- les exceptions ;
- les préconditions importantes.

Éviter les commentaires qui répètent simplement le nom de la méthode.

Exemple conforme :

```java
/**
 * Creates an order after validating the customer and the selected items.
 *
 * @param command order creation details
 * @return the created order
 * @throws InvalidOrderException when the command violates a domain rule
 */
Order createOrder(CreateOrderCommand command);
```

Exemple à éviter :

```java
/**
 * This method creates an order.
 *
 * @param command the command
 * @return an order
 */
Order createOrder(CreateOrderCommand command);
```

### 8.2 Commentaires dans le code

Privilégier un code auto-documenté :

- noms de classes métier explicites ;
- méthodes exprimant une action ou une décision ;
- variables décrivant leur rôle ;
- types représentant les concepts du domaine ;
- extraction des conditions complexes.

Les commentaires sont utiles pour expliquer :

- une contrainte métier ;
- une décision technique non évidente ;
- une compensation nécessaire ;
- une raison historique ;
- une limite imposée par une intégration externe.

Ne pas ajouter de commentaires pour répéter une affectation, expliquer une syntaxe Java simple
ou remplacer un nom de variable incorrect.

Exemple utile :

```java
// Inventory is reserved first because creating the shipment requires available stock.
inventoryPort.reserve(order.lines());
```

Exemple inutile :

```java
// Increment the quantity
quantity++;
```

### 8.3 Records et objets valeur

Les records publics doivent comporter JavaDoc uniquement lorsqu’un contexte métier ou des contraintes
de construction ne sont pas visibles dans le code.

Les contraintes applicables à un record doivent être visibles dans son constructeur compact
ou dans une méthode métier explicite.

```java
public record EmailAddress(String value) {
    public EmailAddress {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Email address must not be blank");
        }
    }
}
```

### 8.4 Exceptions

Documenter une exception lorsque son traitement est observable par une autre couche.

Dans le module Domain :

- documenter les exceptions métier liées à une règle ;
- conserver des messages suffisamment explicites ;
- ne pas exposer les détails techniques internes ;
- utiliser des types spécifiques plutôt qu'une exception générique.

Dans Application :

- documenter le mapping des exceptions vers les réponses HTTP ;
- conserver les codes et réponses définis par le contrat API ;
- ne pas exposer des erreurs ou données internes sensibles.

### 8.5 Documentation des ports et adaptateurs

Le port doit être documenté comme une capacité métier :

- interface dans le module Domain ;
- aucune référence à Spring, JPA ou à un fournisseur externe ;
- méthodes exprimées avec les concepts du domaine ;
- choix entre `Optional`, collection vide ou exception rendu explicite.

L'adaptateur doit documenter uniquement les détails techniques nécessaires :

- technologie utilisée ;
- convention de persistance ou de mapping ;
- traduction des réponses externes ;
- gestion des erreurs techniques ;
- correspondance avec le port Domain.

Exemple :

```markdown
`OrderPort` est un port secondaire du Domain.
`JpaOrderAdapter` implémente ce port avec JPA dans l'Infrastructure.
```

### 8.6 Contrats REST

Toute modification d’un contrat REST doit mettre à jour :

- les DTO correspondants ;
- la documentation OpenAPI ou AsyncAPI ;
- les exemples d’entrée et de sortie ;
- les erreurs documentées ;
- les tests d’intégration Application ;
- la documentation fonctionnelle concernée.

Les contrôleurs doivent rester minces. La documentation ne doit pas remplacer les validations,
les contraintes OpenAPI et les tests du contrat exposé.

## 9. Documentation des fonctionnalités

### 9.1 Emplacement

Les spécifications détaillées doivent être placées dans `docs/features/`, avec un nom décrivant
précisément la fonctionnalité.

Exemple :

```text
docs/features/
├── order-management.md
├── payment-processing.md
└── inventory-reservation.md
```

Les fichiers `FEATURES.md`, `FEATURES_fr.md` et `FEATURES_es.md` contiennent la vue d'ensemble.
Les fichiers détaillés sous `docs/features/` contiennent les spécifications propres à une fonctionnalité.

### 9.2 Structure d’une spécification

Une spécification détaillée doit contenir :

1. le contexte ;
2. l’objectif ;
3. les rôles ou acteurs concernés ;
4. les règles fonctionnelles ;
5. les préconditions ;
6. les scénarios principaux ;
7. les scénarios d’erreur ;
8. les critères d’acceptation ;
9. les dépendances techniques ;
10. les décisions ouvertes ou hypothèses ;
11. les liens vers les tests et les contrats associés.

Modèle :

```markdown
# <Nom de la fonctionnalité>

## Contexte

<Pourquoi cette fonctionnalité existe>

## Objectifs

- <Objectif 1>
- <Objectif 2>

## Règles métier

- <Règle 1>
- <Règle 2>

## Critères d'acceptation

- [ ] <Critère vérifiable 1>
- [ ] <Critère vérifiable 2>

## Dépendances

- <Module ou intégration concernée>

## Décisions ouvertes

- <Question nécessitant une décision>
```

### 9.3 Critères d’acceptation

Les critères d’acceptation doivent être :

- observables ;
- vérifiables ;
- indépendants de l’implémentation ;
- formulés avec un résultat concret ;
- cohérents avec les tests automatisés.

Exemple acceptable :

```markdown
- Le consommateur peut créer une commande valide.
- Une commande invalide ne crée aucune commande persistée.
- Une commande créée déclenche une demande de paiement.
```

Exemple à éviter :

```markdown
- Le code utilise une bonne architecture.
- Le service est correctement implémenté.
```

### 9.4 Synchronisation des documents

Lorsqu’une fonctionnalité évolue :

- mettre à jour `FEATURES.md` si son statut ou sa portée globale change ;
- mettre à jour `docs/features/<fonctionnalité>.md` pour les détails ;
- mettre à jour les traductions françaises et espagnoles concernées ;
- mettre à jour les tests correspondants ;
- mettre à jour les contrats REST ou les événements concernés ;
- supprimer ou marquer explicitement les règles obsolètes.

Ne pas conserver plusieurs versions contradictoires d’une même spécification.

## 10. Documentation de l’architecture

### 10.1 Principes

La documentation architecturale doit expliquer :

- les responsabilités de chaque module ;
- les dépendances autorisées ;
- les ports primaires et secondaires ;
- les adaptateurs techniques ;
- les flux principaux ;
- les limites des transactions ;
- les intégrations externes ;
- les décisions architecturalement significatives.

Elle ne doit pas remplacer le code ou les fichiers Gradle lorsque ceux-ci représentent déjà
fidèlement les dépendances.

### 10.2 Modules du projet

Documenter chaque module avec au moins :

- son rôle ;
- les packages ou composants principaux ;
- les ports qu'il expose ou implémente ;
- les dépendances entrantes ;
- les dépendances sortantes ;
- ses tests principaux ;
- les règles qui lui sont propres.

Exemple :

```markdown
### Domain

- Contient les règles métier et les use cases.
- Définit les ports secondaires.
- Ne dépend ni de Spring ni de JPA.
- Expose les use cases aux modules utilisateurs.

### Application

- Expose les endpoints REST.
- Valide les entrées.
- Convertit les DTO en commandes.
- Orchestre les use cases du Domain.

### Infrastructure

- Implémente les ports du Domain.
- Gère JPA, les intégrations externes et les systèmes techniques.
- Convertit les données techniques vers les objets métier.
```

### 10.3 Diagrammes

Les diagrammes doivent être :

- simples ;
- orientés vers une décision ou un flux ;
- cohérents avec les noms utilisés dans le code ;
- vérifiables après une modification architecturale ;
- maintenus dans le dépôt avec une source modifiable.

Privilégier les diagrammes Mermaid dans les fichiers Markdown.

```mermaid
flowchart LR
    REST[REST Controller] --> UC[Use Case]
    UC --> PORT[Secondary Port]
    PORT --> ADAPTER[Infrastructure Adapter]
    ADAPTER --> DB[(Database)]
```

Éviter :

- les captures d’écran difficiles à mettre à jour ;
- les diagrammes contenant des composants inexistants ;
- les fichiers diagramme non référencés ;
- les images sans texte alternatif approprié.

## 11. Conventions Markdown

### 11.1 Formatage

- Utiliser les listes à puces pour les collections de règles.
- Utiliser les listes numérotées pour les procédures séquentielles.
- Utiliser les tableaux uniquement lorsqu’ils améliorent la comparaison.
- Utiliser des blocs de code avec un langage explicite.
- Utiliser une ligne vide autour des titres, listes et blocs.
- Limiter les lignes à environ 120 caractères lorsqu’utile.
- Échapper correctement les caractères Markdown ambigus.

### 11.2 Blocs de code

Indiquer systématiquement le langage du bloc :

- `java` pour Java ;
- `kotlin` pour Kotlin ou Gradle Kotlin DSL ;
- `bash` pour les commandes shell ;
- `powershell` pour les commandes Windows ;
- `yaml` pour les configurations ;
- `json` pour les données JSON ;
- `markdown` pour des extraits Markdown ;
- `text` pour les sorties ou structures simples.

Les commandes doivent être testées ou vérifiables. Ne pas afficher de chemin absolu propre à une machine.

Exemples :

```bash
./gradlew build
./gradlew test
```

```powershell
.\gradlew.bat build
.\gradlew.bat test
```

### 11.3 Tableaux

Les tableaux doivent être courts et lisibles.

```markdown
| Module | Responsabilité |
|--------|----------------|
| Domain | Règles métier |
| Application | Contrats REST |
| Infrastructure | Implémentations techniques |
```

Éviter les tableaux contenant des paragraphes longs ou plusieurs niveaux de titre.

### 11.4 Alertes

Utiliser les alertes GitHub Markdown avec parcimonie :

```markdown
> [!NOTE]
> Information utile ou contexte supplémentaire.

> [!TIP]
> Recommandation pratique.

> [!WARNING]
> Risque important ou changement incompatible.

> [!IMPORTANT]
> Règle nécessitant une attention particulière.
```

Ne pas utiliser les emojis comme substitut à une hiérarchie documentaire sans convention explicite.

## 12. Maintenance de la documentation

### 12.1 Documentation vivante

La documentation doit évoluer avec le code.

Après une modification, vérifier :

- les commandes documentées ;
- les dépendances Gradle ;
- les noms des modules ;
- les chemins de fichiers ;
- les liens internes ;
- les exemples Java ;
- les contrats REST ;
- les règles métier ;
- les traductions ;
- les instructions référencées depuis `AGENTS.md`.

Une documentation valide peut devenir obsolète après une migration Java ou Gradle,
un changement d’architecture, une modification des conventions de test, le renommage d’un module,
la suppression d’une fonctionnalité ou l’ajout d’une intégration.

### 12.2 Sources officielles

Éviter de maintenir plusieurs copies d’une même information.

Les sources suivantes sont prioritaires :

- `AGENTS.md` pour les directives globales ;
- `README.md` pour le démarrage du projet ;
- `FEATURES.md` pour la vision fonctionnelle globale ;
- `docs/features/` pour les spécifications détaillées ;
- `docs/agents/instructions/` pour les conventions opérationnelles ;
- les fichiers Gradle pour les conventions de build ;
- les tests pour les comportements vérifiables ;
- le code Java pour le comportement final.

Lorsqu’un conflit existe, traiter la source la plus proche du comportement implémenté,
puis mettre à jour toutes les sources concernées.

## 13. Revue documentaire

Toute modification documentaire doit être revue selon les critères suivants :

- le document a-t-il un objectif clair ;
- les règles sont-elles formulées sans ambiguïté ;
- les exemples sont-ils cohérents avec Java 21 et Gradle ;
- les exemples respectent-ils l’architecture hexagonale ;
- les liens internes sont-ils valides ;
- les versions anglaise, française et espagnole restent-elles cohérentes ;
- aucune règle obsolète n’a-t-elle été conservée ;
- la documentation est-elle adaptée aux lecteurs humains ;
- le document évite-t-il de dupliquer une autre instruction ;
- les commandes ont-elles été vérifiées ;
- les changements sont-ils suffisamment petits pour être relus facilement.

Les erreurs doivent être corrigées dans la source officielle, puis propagées aux documents récapitulatifs.

## 14. Validation des liens

Avant de valider une modification :

1. vérifier que tous les liens relatifs existent ;
2. vérifier les chemins insensibles à la casse ;
3. vérifier les ancres Markdown ;
4. rechercher les anciennes références après un déplacement ;
5. éviter les chemins absolus propres à une machine ;
6. conserver les noms de fichiers identiques dans les liens et dans le dépôt.

Exemple PowerShell pour rechercher les anciennes références :

```powershell
rg "ancien-nom|ancien-chemin" -n .
```

## 15. Validation des commandes

Toute commande ajoutée au README ou à une documentation technique doit être vérifiée.

```bash
./gradlew build
./gradlew test
```

Sur Windows :

```powershell
.\gradlew.bat build
.\gradlew.bat test
```

Ne pas présenter une commande comme compatible avec tous les systèmes
sans indiquer les différences entre Bash, PowerShell ou Windows.

## 16. Checklist finale

Avant de soumettre une documentation :

- [x] le sujet est clairement défini ;
- [x] le document est placé dans le dossier approprié ;
- [x] un seul titre principal `#` est utilisé ;
- [x] les titres suivent une hiérarchie cohérente ;
- [x] les règles sont formulées clairement ;
- [x] les exemples sont réalistes et conformes ;
- [x] les liens sont relatifs et valides ;
- [x] les blocs de code indiquent leur langage ;
- [x] les commandes ont été vérifiées ;
- [x] les modules concernés sont correctement nommés ;
- [x] les traductions existantes ont été vérifiées ;
- [x] aucune duplication inutile n’a été ajoutée ;
- [x] `AGENTS.md` référence les directives détaillées ;
- [x] les informations obsolètes ont été supprimées.
