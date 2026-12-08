# 🏫 Système de gestion d'infrastructure universitaire

## 📌 Présentation

Ce projet consiste à concevoir et développer une application web de gestion des infrastructures universitaires. Elle permet de centraliser la gestion des campus, des bâtiments, des salles et des composantes au sein d'une université.

L'application propose une interface dynamique permettant de gérer les ressources et de calculer automatiquement les capacités d'accueil.

## 🛠️ Technologies utilisées

| Domaine | Technologies |
|---|---|
| Backend | Java, Spring Boot 3 |
| API | API REST, JSON |
| Persistance | Spring Data JPA, Hibernate |
| Base de données | MySQL |
| Frontend | HTML5, CSS3, JavaScript |
| Gestion des dépendances | Maven |

## 🖥️ Aperçu de l'application

Voici un aperçu de l'interface de gestion des infrastructures universitaires.

<img width="436" height="250" alt="image" src="https://github.com/user-attachments/assets/858bd99a-998f-4776-997e-033509c268c7" />

## ✨ Fonctionnalités principales

- **Gestion des campus :** création, consultation, modification et suppression.
- **Gestion des bâtiments :** organisation des bâtiments par campus.
- **Gestion des salles :** gestion des salles et de leurs caractéristiques.
- **Gestion des composantes :** association des composantes aux bâtiments.
- **Calcul des capacités :** calcul automatique de la capacité d'accueil des composantes à partir des salles associées.
- **Interface dynamique :** actualisation des données sans rechargement de page grâce à JavaScript Fetch API.

## 🏗️ Architecture du projet

L'application repose sur une architecture en couches, avec une séparation entre la logique métier, l'accès aux données et l'interface utilisateur.

```text
Monprojet_Clean/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── Monprojet/
│       │       ├── controllers/
│       │       ├── repositories/
│       │       ├── services/
│       │       ├── runner/
│       │       └── entités Java
│       │
│       └── resources/
│           ├── application.properties
│           └── static/
│               └── index.html
│
├── pom.xml
└── .gitignore
```

### Organisation des couches

- **Controllers :** exposent les endpoints REST et gèrent les requêtes HTTP.
- **Services :** centralisent la logique métier et les calculs de capacité.
- **Repositories :** assurent les opérations d'accès aux données via Spring Data JPA.
- **Entities :** représentent les objets métier et leurs relations.
- **Runner :** initialise automatiquement un jeu de données de test.
- **Frontend :** fournit une interface web en HTML, CSS et JavaScript.

## 🗄️ Modélisation des données

Le système repose sur une modélisation relationnelle utilisant JPA/Hibernate.

### Diagramme de classes UML

Le diagramme présente les principales entités du système, leurs attributs ainsi que leurs relations :

- `Campus`
- `Bâtiment`
- `Salle`
- `Composante`
- `Exploite` : classe d'association permettant de représenter le lien entre les composantes et les bâtiments.

<img width="317" height="341" alt="image" src="https://github.com/user-attachments/assets/1541cce2-be89-423c-9d63-7eb0e6e92c5c" />


*Figure 1 : Modélisation des entités et relations du système.*

### Structure de la base de données

JPA/Hibernate assure le mapping objet-relationnel et la génération des tables dans MySQL.

<img width="453" height="169" alt="image" src="https://github.com/user-attachments/assets/9f16871e-dff7-4ca0-81d2-671767fa6b79" />


*Figure 2 : Structure des tables générées automatiquement par Hibernate dans MySQL.*


## 🚀 Installation et exécution

### Prérequis

- Java (version compatible avec le projet Spring Boot 3).
- Maven.
- MySQL.
- Eclipse ou un autre IDE compatible Maven.

### Étapes d'installation

**1. Cloner le dépôt**

```bash
git clone https://github.com/Arame-10/gestion-infrastructure-universitaire.git
```

**2. Ouvrir le projet**

Importer le projet dans Eclipse en tant que projet Maven existant.

**3. Configurer la base de données**

Modifier le fichier `src/main/resources/application.properties` avec les paramètres de connexion à votre base de données MySQL.

**4. Installer les dépendances**

```bash
mvn clean install
```

**5. Lancer l'application**

Exécuter la classe principale `MonprojetApplication.java`.

L'application sera accessible à l'adresse :

http://localhost:8080

## 🧪 Tests et validation

Le développement a notamment comporté :
- La vérification des endpoints REST et des réponses JSON.
- La validation de la connexion à MySQL.
- La vérification des opérations CRUD.
- La vérification des calculs de capacité.
- Les tests de communication entre le frontend et le backend.

## 👩‍💻 Auteur

**Arame Diop**

Projet universitaire réalisé dans le cadre de l'UE Programmation Avancée (HAI925I).
