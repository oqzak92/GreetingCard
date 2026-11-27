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
