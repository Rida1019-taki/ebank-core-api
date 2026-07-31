# XTrade

## 1. Nom du projet

**Nom du projet :** XTrade – Application de Simulation de Trading

---

# 2. Présentation du projet

XTrade est une application Java permettant de simuler des opérations de trading dans un environnement virtuel. Elle permet aux traders de gérer un portefeuille d’investissement, d’acheter et vendre des actifs financiers comme des actions et des crypto-monnaies. Son objectif principal est de fournir une plateforme de formation permettant de comprendre le fonctionnement des marchés financiers, le suivi des investissements et l’analyse des performances.

---

# 3. Problématique

Le problème identifié est que les débutants en trading ont besoin d’un environnement sécurisé pour apprendre à gérer des investissements sans utiliser d’argent réel et sans risquer de pertes financières.

La solution proposée permet de créer un marché simulé avec des actifs virtuels, des portefeuilles personnels et un historique complet des transactions afin d’analyser les stratégies d’investissement.

---

# 4. Fonctionnalités principales

- Ajouter et afficher les actifs financiers disponibles.
- Ajouter des traders avec un capital virtuel.
- Créer un portefeuille associé à un trader.
- Consulter les actifs détenus et la valeur totale du portefeuille.
- Acheter des actifs financiers avec vérification du solde disponible.
- Vendre des actifs avec vérification des quantités détenues.
- Enregistrer l’historique des transactions.
- Valider les données d’entrée et empêcher les opérations incorrectes.
- Calculer les gains et pertes des traders.
- Exporter l’historique des transactions.
- Filtrer les transactions par type, actif et période.
- Trier les transactions selon plusieurs critères.
- Calculer les performances des traders.
- Classer les traders selon leur volume d’échange.
- Analyser le volume global du marché simulé.

---

# 5. Technologies utilisées

| Technologie | Utilisation dans le projet |
|-------------|----------------------------|
| Java | Développement de l’application de trading |
| Programmation Orientée Objet | Conception des classes métier |
| Héritage Java | Gestion des types Person, Trader, Asset, Stock et CryptoCurrency |
| Généricité Java | Création de la classe Portfolio<T> |
| Collections Java | Gestion des traders, actifs et transactions |
| Stream API | Analyse des données et statistiques |
| Lambda Expressions | Traitement fonctionnel des collections |
| CSV / Excel | Export de l’historique des transactions |
| Maven | Gestion du projet et dépendances |

Nous avons utilisé **Java** pour développer la logique métier de l’application.

Nous avons utilisé **la Programmation Orientée Objet** pour représenter les différents concepts du système de trading.

Nous avons utilisé **Stream API** pour réaliser les opérations d’analyse comme les filtres, tris, calculs et regroupements des transactions.

---

# 6. Installation et lancement

## 6.1 Prérequis

Pour utiliser ce projet, vous devez disposer de :

- Java JDK 17 ou supérieur
- Maven
- IntelliJ IDEA ou Eclipse
- Git
- Un terminal de commande

---

## 6.2 Cloner le dépôt

```bash
git clone https://github.com/VOTRE_COMPTE/xtrade.git
