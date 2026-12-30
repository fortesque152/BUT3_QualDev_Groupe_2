# Robots — Design Pattern Strategy

## Principe

- `StrategieDeplacement` est l'interface du pattern.
- `RobotManager` est le **contexte** : il délègue la commande à la stratégie de son robot, fournie par `IRobot.getStrategieDeplacement()`.
- `IRobotVolant` étend `IRobot` avec ce qui est propre au vol (position 3D, état en vol, point de départ).

## Architecture

```text
RobotManager ----> IRobot <------------- IRobotVolant
                     |   ^                    ^
                     |   |                    |
                     | Tondeuse             Drone  <---- PiloteDrone
                     v
          StrategieDeplacement (interface)
             ^                  ^
             |                  |
   DeplacementStandard    DeplacementVol
             ^
             |
    DeplacementRapide
```

## Tondeuse

- `DeplacementStandard` : `A` = avancer d'une case, `G` et `D` = tourner de 90°.
- `DeplacementRapide` : `A` = avancer de deux cases, rotations inchangées.
- Le mode (`EModeDeplacement`) crée la stratégie ; `setModeDeplacement(...)` la change pendant l'exécution. STANDARD par défaut.

## Drone

Périmètre autorisé (`Grille3D`) : X, Y et Z vont de 0 aux bornes données au constructeur. Z = 0 est le sol.

| Commande | Effet |
|---|---|
| `T` | Décoller (altitude 1) |
| `A` | Avancer d'une case |
| `AM`, `AB` | Avancer en montant / en descendant (diagonale) |
| `M`, `B` | Monter / descendre d'un niveau |
| `G`, `D` | Tourner de 90° |
| `S` | Vol stationnaire |
| `P` | Atterrir à la verticale |
| `R` | Revenir au point de départ puis atterrir |

Une commande impossible (hors périmètre, au sol, sous l'altitude de vol) lève une `DeplacementException` et laisse le drone inchangé.

### Pilotage par coordonnées

`PiloteDrone.allerA(x, y, z)` vérifie la cible, calcule les commandes (`calculerTrajet`) puis les exécute. Une cible hors périmètre est refusée sans qu'aucune commande soit exécutée. Une cible avec Z = 0 fait atterrir le drone à l'arrivée.

## Fichier de déplacements du drone

Fichier texte, une information par ligne, valeurs séparées par des espaces.

| Ligne | Contenu | Exemple |
|---|---|---|
| 1 | Périmètre autorisé : X max, Y max, Z max | `10 10 5` |
| 2 | Position de départ au sol : X, Y, orientation (`N`, `E`, `S`, `W`) | `2 2 N` |
| 3 et suivantes | Des commandes (voir le tableau du drone), ou une cible `ALLER X Y Z` | `T M D AM S` ou `ALLER 7 5 2` |

Les lignes sont exécutées dans l'ordre.

## Exécuter

- Projet Maven, Java 8+.
- `mvn verify` : compile, lance tous les tests et produit le rapport de couverture dans `target/site/jacoco`.
- Démonstrations : `start.DemarreTondeuse` et `start.DemarreDrone` (depuis IntelliJ, ou `java -cp target/classes start.DemarreDrone`).
