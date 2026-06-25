package com.jazminbustillos.appderecetas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.jazminbustillos.appderecetas.ui.theme.AppDeRecetasTheme

data class Receta(
    val id: Int,
    val nombre: String,
    val ingredientes: String,
    val preparacion: String
)

class RecetasViewModel : ViewModel() {

    private val recetas = listOf(

        Receta(
            1,
            "Pizza",
            "Masa, queso, salsa de tomate",
            "Extender la masa, agregar ingredientes y hornear durante 20 minutos."
        ),

        Receta(
            2,
            "Hamburguesa",
            "Pan, carne, queso, lechuga y tomate",
            "Cocinar la carne y montar todos los ingredientes."
        ),

        Receta(
            3,
            "Tacos",
            "Tortillas, carne, cebolla y cilantro",
            "Servir la carne caliente dentro de las tortillas."
        ),

        Receta(
            4,
            "Ensalada",
            "Lechuga, tomate, pepino y aderezo",
            "Mezclar todos los ingredientes."
        )
    )

    fun obtenerRecetas(): List<Receta> = recetas

    fun obtenerReceta(id: Int): Receta {
        return recetas.first { it.id == id }
    }
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppDeRecetasTheme {
                AppRecetas()
            }
        }
    }
}

@Composable
fun AppRecetas() {

    val navController = rememberNavController()
    val viewModel: RecetasViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "lista"
    ) {

        composable("lista") {

            PantallaLista(
                recetas = viewModel.obtenerRecetas(),
                onRecetaClick = {

                    navController.navigate("detalle/${it.id}")

                }
            )
        }

        composable(
            route = "detalle/{id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) {

            val id = it.arguments?.getInt("id") ?: 1

            PantallaDetalle(
                receta = viewModel.obtenerReceta(id),
                regresar = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Composable
fun PantallaLista(
    recetas: List<Receta>,
    onRecetaClick: (Receta) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Lista de Recetas",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(recetas) { receta ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable {

                            onRecetaClick(receta)

                        }
                ) {

                    Text(
                        text = receta.nombre,
                        modifier = Modifier.padding(20.dp),
                        fontSize = 22.sp
                    )
                }
            }
        }
    }
}
@Composable
fun PantallaDetalle(
    receta: Receta,
    regresar: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.Start
    ) {

        Text(
            text = receta.nombre,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Ingredientes",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = receta.ingredientes,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Preparación",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = receta.preparacion,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = regresar,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Regresar")
        }
    }
}