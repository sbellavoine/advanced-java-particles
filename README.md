# Particules

150 particules colorées se déplacent en plein écran, rebondissent sur les bords et entre elles.

## Lancement

Pour lancer l'application, exécuter la commande suivante :

```
mvn javafx:run
```

Pendant la simulation, les touches suivantes sont disponibles :

| Touche | Action |
| --- | --- |
| Espace | Met en pause ou relance |
| Échap | Quitte |

## Tests

Pour lancer les tests, exécuter la commande suivante :

```
mvn test
```

## Classes

### Package `model`

- `Particle` : Une particule (position, vitesse, rayon, hue). Elle sait se déplacer, rebondir sur les bords, dire si elle touche une autre particule et rebondir sur elle.
- `World` : Le rectangle qui contient les particules. Il les fait avancer d'un time step, déclenche la gestion des collisions et garde l'état de pause.
- `CollisionDetector` : Interface qui décrit la façon de trouver et traiter les collisions entre particules.
- `AllPairsCollisionDetector` : Implementation simple de `CollisionDetector` qui compare toutes les paires.
- `ParticleGenerator` : Crée les particules au démarrage, chacune à un endroit libre, avec une direction et une hue tirées au hasard et une vitesse de 150 px/s.

### Package `view`

- `Main` : Ouvre la fenêtre en plein écran, gère le clavier et lance l'animation loop.
- `WorldRenderer` : Dessine le fond et les particules d'un `World` sur un `Canvas`.

## Choix de conception

### Séparation entre le model et la view

Le model ne dépend pas de JavaFX. Une particule ne connaît que des nombres, et c'est `WorldRenderer` qui la traduit en disque à l'écran. On peut donc tester tout le model sans ouvrir de fenêtre (voir `WorldTest`).

La couleur est stockée sous forme de hue (un angle de 0 à 360). Le choix de la couleur reste dans le model, et la view n'a qu'à la convertir avec `Color.hsb`.

### Rebonds

Le rebond entre deux particules de même masse échange les composantes de leurs vitesses le long de la droite qui relie leurs centres. Les composantes perpendiculaires ne changent pas. Ce calcul conserve la somme des carrés des vitesses. Deux particules qui s'éloignent déjà l'une de l'autre ne rebondissent pas, sinon elles resteraient collées.

Sur les quatre bords, j'ai choisi le rebond plutôt que la réapparition du côté opposé, pour garder le même comportement que la vidéo. La particule est replacée contre le bord en plus de voir sa vitesse inversée. Elle ne termine donc jamais un time step hors de l'écran, même si un time step est long.

### Détection des collisions

La recherche des collisions passe par l'interface `CollisionDetector`. Pour aller plus vite avec des milliers de particules, il suffira d'écrire une autre implementation (spatial grid) et de la passer à `World`, sans rien changer dans la view.

### Pause

La pause est gérée par `World` et pas par la view. L'animation loop continue de tourner, mais `step` ne fait rien tant que le monde est en pause. Cela évite aussi un saut des particules à la reprise.

### Affichage

L'affichage utilise un `Canvas` plutôt qu'un node `Circle` par particule. Il n'y a ainsi aucune correspondance à maintenir entre les objets du model et ceux de la view.
