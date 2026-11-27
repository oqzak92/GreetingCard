package com.example.greetingcard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.greetingcard.ui.theme.GreetingCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GreetingCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ProductDemoScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// L'écran décide quoi afficher : il fournit les données à la carte
@Composable
fun ProductDemoScreen(modifier: Modifier = Modifier) {
    ProductCard(
        name = "Sac à dos",
        price = 49.99,
        isAvailable = true,
        isFavorite = false,
        onFavoriteClick = {
            // L'état n'est pas encore modifié (vu dans le bloc State Management)
        },
        modifier = modifier.padding(24.dp)
    )
}

// Données qui descendent : name, price, isAvailable, isFavorite
// Événement qui remonte : onFavoriteClick
@Composable
fun ProductCard(
    name: String,
    price: Double,
    isAvailable: Boolean,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(modifier = modifier) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            ProductTitle(name = name)
            ProductPrice(price = price)
            ProductAvailability(isAvailable = isAvailable)
            FavoriteButton(
                isFavorite = isFavorite,
                onFavoriteClick = onFavoriteClick
            )
        }
    }
}

@Composable
fun ProductTitle(name: String) {
    Text(text = name)
}

@Composable
fun ProductPrice(price: Double) {
    Text(text = "$price €")
}

@Composable
fun ProductAvailability(isAvailable: Boolean) {
    Text(
        text = if (isAvailable) {
            "Produit disponible"
        } else {
            "Produit indisponible"
        }
    )
}

@Composable
fun FavoriteButton(
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit
) {
    Button(onClick = onFavoriteClick) {
        Text(
            text = if (isFavorite) {
                "★ Favori"
            } else {
                "☆ Ajouter aux favoris"
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProductDemoScreenPreview() {
    GreetingCardTheme {
        ProductDemoScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun ProductCardAvailablePreview() {
    GreetingCardTheme {
        ProductCard(
            name = "Sac à dos",
            price = 49.99,
            isAvailable = true,
            isFavorite = false,
            onFavoriteClick = {},
            modifier = Modifier.padding(24.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProductCardUnavailableFavoritePreview() {
    GreetingCardTheme {
        ProductCard(
            name = "Casque audio",
            price = 89.99,
            isAvailable = false,
            isFavorite = true,
            onFavoriteClick = {},
            modifier = Modifier.padding(24.dp)
        )
    }
}
