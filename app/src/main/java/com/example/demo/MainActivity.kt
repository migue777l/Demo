package com.example.demo

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demo.ui.theme.DemoTheme
import com.example.demo.ui.theme.AzulFondo
import com.example.demo.ui.theme.BlancoTexto

private const val TAG = "MainActivity"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.v(TAG, "onCreate Called")
        Toast.makeText(this, "onCreate Called", Toast.LENGTH_SHORT).show()

        setContent {
            DemoTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = AzulFondo
                ) {
                    PantallaPrincipal()
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.v(TAG, "onStart Called")
    }

    override fun onResume() {
        super.onResume()
        Log.v(TAG, "onResume Called")
    }

    override fun onPause() {
        super.onPause()
        Log.v(TAG, "onPause Called")
    }

    override fun onStop() {
        super.onStop()
        Log.v(TAG, "onStop Called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.v(TAG, "onDestroy Called")
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPrincipal() {

    var contador by rememberSaveable { mutableStateOf(1) }
    val context = LocalContext.current

    val imagenes = listOf(
        R.drawable.img1,
        R.drawable.img2,
        R.drawable.img3,
        R.drawable.img4
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AzulFondo)
    ) {

        // 🔹 TOOLBAR
        TopAppBar(
            title = {
                Text(
                    text = stringResource(id = R.string.app_name),
                    color = BlancoTexto
                )
            },
            navigationIcon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = "Icono",
                    modifier = Modifier.padding(start = 8.dp)
                )
            },
            actions = {
                IconButton(onClick = {
                    val intent = Intent(context, SegundaActivity::class.java)
                    context.startActivity(intent)
                }) {
                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = "Abrir pantalla",
                        tint = BlancoTexto
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = AzulFondo
            )
        )

        // 🔹 CONTENIDO
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(AzulFondo)
        ) {

            // Imagen principal
            item {
                Image(
                    painter = painterResource(id = R.drawable.telefono),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp),
                    contentScale = ContentScale.Crop
                )
            }

            // Contador de likes
            item {
                Row(
                    modifier = Modifier
                        .padding(start = 16.dp, top = 12.dp)
                        .clickable { contador++ },
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.ic_favorite),
                        contentDescription = "Like",
                        modifier = Modifier.size(30.dp)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = contador.toString(),
                        color = BlancoTexto,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // Carrusel
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp)
                ) {
                    items(imagenes) { imagen ->
                        Image(
                            painter = painterResource(id = imagen),
                            contentDescription = null,
                            modifier = Modifier
                                .width(250.dp)
                                .height(170.dp)
                                .padding(end = 16.dp),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(30.dp)) }

            // Título
            item {
                Text(
                    text = stringResource(id = R.string.titulo),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = BlancoTexto,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                )
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }

            // Autor
            item {
                Text(
                    text = stringResource(id = R.string.autor),
                    fontSize = 16.sp,
                    color = BlancoTexto,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }


            item {
                Text(
                    text = stringResource(id = R.string.descripcion),
                    fontSize = 16.sp,
                    color = BlancoTexto,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                )
            }

            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}