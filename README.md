# Factory - INF461

Le depot suit l'organisation du depot de reference : une classe Java par fichier.
L'exemple du cours cree les produits A, B et C. La variante ajoute le produit D.

## Executer les deux versions

Depuis ce dossier, dans PowerShell :

```powershell
$sources = Get-ChildItem course-example\src -Filter *.java
javac -d course-example\out $sources.FullName
java -cp course-example\out Client

$sources = Get-ChildItem modified-example\src -Filter *.java
javac -d modified-example\out $sources.FullName
java -cp modified-example\out Client
```

Les deux clients refusent explicitement les types inconnus. Le dossier `diagrams` contiendra
les modeles UML des deux versions.
