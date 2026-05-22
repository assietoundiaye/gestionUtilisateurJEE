# Gestion des Utilisateurs — Java EE

Application web de gestion des utilisateurs développée en Java EE, déployée sur Apache Tomcat 11 et connectée à une base de données MySQL.

---

## Technologies utilisées

| Technologie | Version |
|-------------|---------|
| Java | 21 (LTS) |
| Jakarta EE (Servlets/JSP) | 6.0 |
| Apache Tomcat | 11.0.13 |
| MySQL | 8.0 |
| BCrypt (jbcrypt) | 0.4 |
| MySQL Connector/J | 8.1.0 |

---

## Fonctionnalités

- ✅ Lister tous les utilisateurs
- ✅ Ajouter un utilisateur
- ✅ Modifier un utilisateur
- ✅ Supprimer un utilisateur (avec confirmation)
- ✅ Rechercher par nom, prénom ou login
- ✅ Mots de passe hachés en BCrypt
- ✅ Messages de confirmation après chaque action
- ✅ Validation des champs côté serveur
- ✅ Protection contre les injections SQL (PreparedStatement)
- ✅ Protection XSS (échappement des données affichées)

---

## Architecture MVC

```
src/main/java/
├── beans/
│   └── Utilisateur.java          # Modèle
├── dao/
│   ├── DBConnection.java         # Connexion JDBC
│   └── UtilisateurDao.java       # Accès base de données
├── servlets/
│   ├── ListUser.java             # GET /List
│   ├── AddUser.java              # GET+POST /Add
│   ├── UpdateUser.java           # GET+POST /Update
│   └── DeleteUser.java           # POST /Delete
└── util/
    └── PasswordUtil.java         # Hachage BCrypt

src/main/webapp/
├── WEB-INF/
│   ├── listerUtilisateur.jsp
│   ├── ajouterUtilisateur.jsp
│   ├── modifierUtilisateur.jsp
│   ├── include/
│   │   ├── header.jsp
│   │   └── footer.jsp
│   ├── lib/
│   │   ├── jbcrypt-0.4.jar
│   │   └── mysql-connector-j-8.1.0.jar
│   └── web.xml
├── css/
│   └── style.css
└── index.jsp                     # Redirige vers /List
```

---

## Installation et configuration

### Prérequis

- JDK 21
- Apache Tomcat 11
- MySQL 8.0
- Eclipse IDE for Enterprise Java Developers

### 1. Cloner le projet

```bash
git clone https://github.com/assietoundiaye/gestionUtilisateurJEE.git
```

### 2. Créer la base de données MySQL

```sql
CREATE DATABASE gestionusers CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE gestionusers;

CREATE TABLE utilisateur (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nom      VARCHAR(100) NOT NULL,
    prenom   VARCHAR(100) NOT NULL,
    login    VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);
```

### 3. Créer un utilisateur MySQL dédié

```sql
CREATE USER 'gestionusers_user'@'localhost' IDENTIFIED BY 'VotreMotDePasse';
GRANT SELECT, INSERT, UPDATE, DELETE ON gestionusers.* TO 'gestionusers_user'@'localhost';
FLUSH PRIVILEGES;
```

### 4. Configurer la connexion

Ouvrir `src/main/java/dao/DBConnection.java` et renseigner vos credentials :

```java
private static final String USER = "gestionusers_user";
private static final String PASS = "VotreMotDePasse";
```

### 5. Importer dans Eclipse

1. **File → Import → Existing Projects into Workspace**
2. Sélectionner le dossier cloné
3. Clic droit sur le projet → **Build Path → Configure Build Path** → vérifier que les JARs de `WEB-INF/lib` sont bien référencés
4. Clic droit sur le projet → **Run As → Run on Server** → choisir Tomcat 11

### 6. Accéder à l'application

```
http://localhost:8080/gestionusers/
```

---

## Sécurité

- Les mots de passe sont **hachés en BCrypt** (coût 12) avant stockage — jamais en clair
- Toutes les requêtes SQL utilisent des **PreparedStatement** — protection contre les injections SQL
- Les données affichées dans les JSP sont **échappées** — protection contre le XSS
- La suppression se fait via une requête **HTTP POST** — protection contre les suppressions accidentelles par lien

---

## Auteur

**Assietou Ndiaye** — M2 GLSI  
© 2025
