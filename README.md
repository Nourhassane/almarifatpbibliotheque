# TP Bibliothèque

Petit programme Java qui gère les documents d'une bibliothèque (livres et revues) : affichage des informations, emprunt et retour.

Il met en pratique les bases de la programmation orientée objet : héritage, encapsulation, redéfinition de méthodes (`@Override`) et validation des données par exceptions.

## Les classes

```
Document
├── Livre
└── Revue
```

| Classe | Rôle |
|---|---|
| `Document` | Classe mère. Code, titre et disponibilité. Refuse un code ou un titre vide (`IllegalArgumentException`). |
| `Livre` | Ajoute l'auteur et le nombre de pages. Peut être emprunté et rendu. |
| `Revue` | Ajoute le numéro et l'année. Peut être empruntée et rendue. |
| `Main` | Programme de test : crée des documents, les affiche, teste l'emprunt et la vérification du titre. |

Les sources sont dans `src/main/java/org/l3tic/bibliotheque/`.

## Lancer le programme

Il faut Java 17 ou plus récent.

**Avec Maven :**

```bash
mvn compile exec:java
```

**Sans Maven :**

```bash
javac -d out src/main/java/org/l3tic/bibliotheque/*.java
java -cp out org.l3tic.bibliotheque.Main
```

## Exemple de sortie

```
===== LISTE DES DOCUMENTS =====
----- REVUE -----
Code       : R001
Titre      : Histoire
État       : Disponible
Numéro     : 1250
Année      : 2025
La revue "Histoire" a été empruntée avec succès.

===== TEST VÉRIFICATION =====
Erreur : Le titre ne doit pas être vide.
```

Les autres tests (livres, emprunt en double, retour) sont en commentaire dans `Main.java` : il suffit de les décommenter pour les lancer.

## Auteur

Nour Hassane Issakha — L3 TIC
