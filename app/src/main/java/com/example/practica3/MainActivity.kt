package com.example.practica3

import android.content.ContentValues.TAG
import android.content.res.Configuration
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        Log.d(TAG, "onCreate ejecutado")

        Toast.makeText(
            this,
            "onCreate ejecutado",
            Toast.LENGTH_SHORT
        ).show()

        setContent {
            PantallaConCarrusel()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart ejecutado")
        Toast.makeText(this, "onStart ejecutado", Toast.LENGTH_LONG).show()
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause ejecutado")
        Toast.makeText(this, "onPause ejecutado", Toast.LENGTH_LONG).show()
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop ejecutado")
        Toast.makeText(this, "onStop ejecutado", Toast.LENGTH_LONG).show()
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume ejecutado")
        Toast.makeText(this, "onResume ejecutado", Toast.LENGTH_LONG).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy ejecutado")
        Toast.makeText(this, "onDestroy ejecutado", Toast.LENGTH_SHORT).show()
    }
}

@Composable
fun PantallaConCarrusel() {
    var counter by remember { mutableStateOf(0) }
    val configuration = LocalConfiguration.current

    // Determinar la orientación
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    // Altura de la imagen principal basada en la orientación
    val mainImageHeight = if (isLandscape) 150.dp else 250.dp

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF2C3E50),
                        Color(0xFF3498DB)
                    )
                )
            )
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            // Imagen principal con diseño mejorado
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .height(mainImageHeight),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.waifu1),
                        contentDescription = stringResource(id = R.string.imagen_desc),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }

            // Título con mejor estilo
            item {
                Text(
                    text = stringResource(id = R.string.titulo),
                    fontSize = if (isLandscape) 20.sp else 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    textAlign = TextAlign.Center
                )
            }

            // Contador mejorado ------------ likes
            item {
                Card(
                    modifier = Modifier
                        .padding(8.dp)
                        .clickable { counter++ },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF34495E))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.lesion),
                            contentDescription = "Like",
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = counter.toString(),
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = " likes",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 14.sp,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }
                }
            }

            // Carrusel título
            item {
                Text(
                    text = "Galería de imágenes",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
                )
            }

            // Carrusel horizontal
            item {
                val imagenes = listOf(
                    R.drawable.waifu2,
                    R.drawable.waifu3,
                    R.drawable.waifu4,
                    R.drawable.waifu5
                )

                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(if (isLandscape) 180.dp else 200.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp)
                ) {
                    items(imagenes) { imagen ->
                        Card(
                            modifier = Modifier
                                .padding(end = 12.dp)
                                .width(if (isLandscape) 200.dp else 150.dp)
                                .fillMaxHeight(),
                            shape = RoundedCornerShape(12.dp),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {
                            Image(
                                painter = painterResource(id = imagen),
                                contentDescription = stringResource(id = R.string.imagen_desc),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }
            }

            // Descripción
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f))
                ) {
                    Text(
                        text = stringResource(id = R.string.descripcion),
                        fontSize = 16.sp,
                        modifier = Modifier.padding(16.dp),
                        textAlign = TextAlign.Justify,
                        lineHeight = 24.sp
                    )
                }
            }

            // Espacio adicional al final para mejor scroll
            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPantallaConCarrusel() {
    PantallaConCarrusel()
}

@Preview(showBackground = true, name = "Preview Landscape", device = "spec:width=800dp,height=360dp,dpi=480")
@Composable
fun PreviewPantallaConCarruselLandscape() {
    PantallaConCarrusel()
}