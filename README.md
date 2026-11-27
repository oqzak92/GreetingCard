# GreetingCard

Premiers TP de l'atelier **Jetpack Compose** (Kotlin). Le projet sert de base aux TP 1 à 3, avant le
projet fil rouge [Product Explorer](https://github.com/oqzak92/ProductExplorer) (TP4 à TP11).

Chaque TP a son commit et sa branche (`tp1`, `tp2`, `tp3`).

## TP1 – Première application Android Compose

- projet créé avec le modèle **Empty Activity** (package `com.example.greetingcard`) ;
- `Greeting()` affiche « Hi, my name is Zakariya! » ;
- le texte est entouré d'une `Surface` colorée (`Color.Magenta`) ;
- marge intérieure avec `Modifier.padding(24.dp)` ;
- `GreetingPreview()` (`@Preview(showBackground = true)`) pour voir le rendu dans Android Studio.

Notions : `onCreate()` / `setContent()`, fonctions `@Composable` (majuscule, annotation, ne renvoient
rien), `@Preview`, `Surface`, `Modifier`.

## TP2 – Écran dynamique simple

L'écran `ProductDemoScreen` affiche une fiche produit découpée en composables :

```
ProductDemoScreen
└── ProductCard
    └── Surface
        └── Column
            ├── ProductTitle
            ├── ProductPrice
            ├── ProductAvailability
            └── FavoriteButton
```

- `ProductAvailability` change de texte selon `isAvailable` (donnée différente → interface différente) ;
- `FavoriteButton` reçoit `isFavorite` (donnée) et `onFavoriteClick` (événement) : *state down, events up* ;
- trois previews : l'écran, un produit disponible et un produit indisponible en favori.

### Questions de compréhension

1. `ProductTitle` reçoit `name` pour être réutilisable avec n'importe quel produit.
2. Découper l'interface rend chaque composable plus simple, lisible et réutilisable.
3. `ProductCard` regroupe et organise les informations d'un produit.
4. Si `isAvailable` passe à `false`, le texte devient « Produit indisponible ».
5. `FavoriteButton` reçoit `isFavorite` car ce n'est pas à lui de décider de l'état : il l'affiche.
6. `onFavoriteClick` signale le clic au parent, qui décide quoi faire.
7. Les données qui descendent : `name`, `price`, `isAvailable`, `isFavorite`.
8. L'événement qui remonte : `onFavoriteClick`.
9. Le clic ne change rien car aucun état n'est encore stocké ni modifié (vu plus tard).
10. Les previews multiples permettent de vérifier plusieurs cas sans lancer l'application.

## TP3 – Composants réutilisables

- chaque petit composant accepte un `modifier: Modifier = Modifier` ;
- `ProductCard` / `ProductCardContent` décident des espacements (`padding(bottom = …)`) ;
- **padding externe** (l'écran éloigne la carte des bords) et **padding interne** (la carte éloigne son
  contenu de ses bords) ;
- `fillMaxWidth().padding(12.dp)` : l'ordre des modifiers compte ;
- la carte est cliquable (`clickable`, `onProductClick`) avec `Role.Button` et une
  `contentDescription` pour l'accessibilité ;
- `ProductCardContent` est extrait de `ProductCard` (conteneur cliquable / contenu) ;
- `FavoriteButton` accepte aussi un `modifier` (pleine largeur dans la carte).

### Questions de compréhension

1. Un `Modifier` change la taille, l'espace, l'apparence ou le comportement d'un composable.
2. Accepter un `modifier` permet au parent de placer le composant comme il veut.
3. Le padding de `ProductDemoScreen` est externe (autour de la carte), celui de `ProductCardContent`
   est interne (autour du contenu).
4. Les modifiers s'appliquent dans l'ordre, comme une suite de transformations.
5. `ProductTitle` ne connaît pas son contexte : c'est au parent de décider de l'espace autour.
6. `onProductClick` signale un clic sur la carte.
7. Pas de navigation pour l'instant : la carte signale seulement l'événement.
8. `Role.Button` indique que la carte se comporte comme un bouton.
9. `contentDescription` décrit l'action pour les services d'accessibilité (lecteur d'écran).
10. Plusieurs previews permettent de vérifier le composant dans plusieurs situations.
