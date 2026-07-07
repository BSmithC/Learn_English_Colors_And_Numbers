package com.capellan.learnenglish.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.capellan.learnenglish.data.ColorModel
import com.capellan.learnenglish.data.ColorProvider
import kotlin.math.cos
import kotlin.math.sin

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ColorsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "English Colors",
                        fontWeight = FontWeight.Black,
                        fontSize = 22.sp,
                        letterSpacing = 0.5.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Regresar al Inicio",
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                modifier = Modifier.shadow(4.dp)
            )
        }
    ) { innerPadding ->

        val colorsList = ColorProvider.colorsList

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(top = 16.dp, bottom = 24.dp)
            ) {
                // Usamos itemsIndexed para pasar el índice y variar la figura de forma ordenada
                itemsIndexed(colorsList) { index, colorItem ->
                    ColorCard(colorItem = colorItem, index = index)
                }
            }
        }
    }
}

@Composable
fun ColorCard(colorItem: ColorModel, index: Int) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(175.dp)
            .shadow(elevation = 3.dp, shape = RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // Contenedor de la figura divertida con tamaño fijo
            Box(
                modifier = Modifier
                    .size(70.dp),
                contentAlignment = Alignment.Center
            ) {
                FunShape(index = index, colorValue = colorItem.colorValue)
            }

            // Textos informativos
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = colorItem.nameEs.uppercase(),
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = colorItem.nameEn,
                    fontSize = 22.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.2.sp
                )
            }
        }
    }
}

/**
 * Dibuja una figura geométrica interactiva diferente basada en el índice del elemento.
 */
@Composable
fun FunShape(index: Int, colorValue: Color) {
    val modifierBase = Modifier.fillMaxSize()

    // Si el color es Blanco, le agregamos un borde
    val borderModifier = if (colorValue == Color.White) {
        Modifier.border(2.dp, Color.LightGray, when (index % 5) {
            0 -> CircleShape
            1 -> RoundedCornerShape(12.dp)
            2 -> CutCornerShape(12.dp)
            else -> RoundedCornerShape(0.dp) // Las complejas usan Canvas interno
        })
    } else Modifier

    // Ciclo de 5 figuras
    when (index % 5) {
        0 -> { // 1. Círculo
            Box(modifier = modifierBase.clip(CircleShape).background(colorValue).then(borderModifier))
        }
        1 -> { // 2. Cuadrado  Redondeado
            Box(modifier = modifierBase.clip(RoundedCornerShape(18.dp)).background(colorValue).then(borderModifier))
        }
        2 -> { // 3. Rombo
            Box(modifier = modifierBase.clip(CutCornerShape(50)).background(colorValue).then(borderModifier))
        }
        3 -> { // 4. Triángulo
            Canvas(modifier = modifierBase.then(borderModifier)) {
                val path = Path().apply {
                    moveTo(size.width / 2f, 0f)
                    lineTo(size.width, size.height)
                    lineTo(0f, size.height)
                    close()
                }
                drawPath(path = path, color = colorValue)
            }
        }
        4 -> { // 5. Estrella
            Canvas(modifier = modifierBase.then(borderModifier)) {
                val path = Path()
                val centerX = size.width / 2f
                val centerY = size.height / 2f
                val outerRadius = size.width / 2f
                val innerRadius = size.width / 4f
                var angle = Math.PI / 2 * 3
                val step = Math.PI / 5

                path.moveTo(
                    (centerX + cos(angle) * outerRadius).toFloat(),
                    (centerY + sin(angle) * outerRadius).toFloat()
                )

                for (i in 0 until 10) {
                    angle += step
                    val radius = if (i % 2 == 0) innerRadius else outerRadius
                    path.lineTo(
                        (centerX + cos(angle) * radius).toFloat(),
                        (centerY + sin(angle) * radius).toFloat()
                    )
                }
                path.close()
                drawPath(path = path, color = colorValue)
            }
        }
    }
}