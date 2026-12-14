# Patron Bridge (Pont)

Le projet reprend l'exemple du cours : des rectangles et des cercles peuvent être coloriés en rouge ou en bleu. La variante ajoute un triangle et une troisième couleur, le vert.

## Organisation
- `src/main/java/inf461/bridge/cours` : exemple présenté en cours.
- `src/main/java/inf461/bridge/modifie` : variante avec Triangle et Vert.
- `diagrammes` : diagrammes Dia natifs et aperçus SVG.

## Compilation et exécution
Depuis ce dossier :
```bash
mvn clean compile
java -cp target/classes inf461.bridge.cours.Main
java -cp target/classes inf461.bridge.modifie.Main
```

Java 17 ou supérieur est requis.
