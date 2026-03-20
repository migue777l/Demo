package com.example.demo

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import com.example.demo.ui.theme.*
import java.util.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("config", MODE_PRIVATE)
        val idioma = prefs.getString("idioma", "es") ?: "es"
        cambiarIdioma(this, idioma, false)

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
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPrincipal() {

    var contador by rememberSaveable { mutableStateOf(1) }
    var expanded by remember { mutableStateOf(false) }
    var expandedIdioma by remember { mutableStateOf(false) }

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

        TopAppBar(
            title = {
                Text(stringResource(R.string.app_name), color = BlancoTexto)
            },

            navigationIcon = {
                Icon(
                    painterResource(R.drawable.ic_launcher_foreground),
                    contentDescription = null,
                    modifier = Modifier.padding(start = 8.dp)
                )
            },

            actions = {

                IconButton(onClick = {
                    context.startActivity(Intent(context, SegundaActivity::class.java))
                }) {
                    Icon(Icons.Default.ArrowForward, null, tint = BlancoTexto)
                }

                Box {
                    IconButton(onClick = { expanded = true }) {
                        Icon(Icons.Default.MoreVert, null, tint = BlancoTexto)
                    }

                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {

                        
                        DropdownMenuItem(
                            text = { Text("WhatsApp") },
                            onClick = {
                                expanded = false
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/521234567890"))
                                context.startActivity(intent)
                            },
                            leadingIcon = { Icon(Icons.Default.Phone, null) },
                            trailingIcon = { Icon(Icons.Default.ArrowForward, null) }
                        )


                        DropdownMenuItem(
                            text = { Text("Instagram") },
                            onClick = {
                                expanded = false
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com"))
                                context.startActivity(intent)
                            },
                            leadingIcon = { Icon(Icons.Default.Share, null) }
                        )

                        HorizontalDivider()


                        DropdownMenuItem(
                            text = { Text("Enviar correo") },
                            onClick = {
                                expanded = false
                                val intent = Intent(Intent.ACTION_SENDTO).apply {
                                    data = Uri.parse("mailto:")
                                    putExtra(Intent.EXTRA_EMAIL, arrayOf("ejemplo@gmail.com"))
                                    putExtra(Intent.EXTRA_SUBJECT, "Hola desde mi app")
                                    putExtra(Intent.EXTRA_TEXT, "Mensaje de prueba")
                                }
                                context.startActivity(intent)
                            },
                            leadingIcon = { Icon(Icons.Default.Email, null) },
                            trailingIcon = { Icon(Icons.Default.ArrowForward, null) }
                        )


                        DropdownMenuItem(
                            text = { Text("Abrir cámara") },
                            onClick = {
                                expanded = false
                                val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                                context.startActivity(intent)
                            },
                            leadingIcon = { Icon(Icons.Default.Favorite, null) }
                        )

                        HorizontalDivider()


                        DropdownMenuItem(
                            text = { Text("Cambiar idioma") },
                            onClick = {
                                expandedIdioma = true
                            },
                            leadingIcon = { Icon(Icons.Default.Settings, null) },
                            trailingIcon = { Icon(Icons.Default.ArrowForward, null) }
                        )


                        DropdownMenuItem(
                            text = { Text("Abrir Google") },
                            onClick = {
                                expanded = false
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
                                context.startActivity(intent)
                            },
                            leadingIcon = { Icon(Icons.Default.Home, null) }
                        )


                        DropdownMenuItem(
                            text = { Text("Cerrar app") },
                            onClick = {
                                expanded = false
                                (context as? Activity)?.finish()
                            },
                            leadingIcon = { Icon(Icons.Default.Close, null) }
                        )
                    }


                    DropdownMenu(
                        expanded = expandedIdioma,
                        onDismissRequest = { expandedIdioma = false }
                    ) {

                        DropdownMenuItem(
                            text = { Text("Español 🇲🇽") },
                            onClick = {
                                expandedIdioma = false
                                cambiarIdioma(context, "es", true)
                            }
                        )

                        DropdownMenuItem(
                            text = { Text("English 🇺🇸") },
                            onClick = {
                                expandedIdioma = false
                                cambiarIdioma(context, "en", true)
                            }
                        )

                        DropdownMenuItem(
                            text = { Text("Português 🇧🇷") },
                            onClick = {
                                expandedIdioma = false
                                cambiarIdioma(context, "pt", true)
                            }
                        )
                    }
                }
            },

            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = AzulFondo
            )
        )

        LazyColumn {

            item {
                Image(
                    painterResource(R.drawable.telefono),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp),
                    contentScale = ContentScale.Crop
                )
            }

            item {
                Row(
                    modifier = Modifier
                        .padding(16.dp)
                        .clickable { contador++ },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painterResource(R.drawable.ic_favorite),
                        contentDescription = null,
                        modifier = Modifier.size(30.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(contador.toString(), color = BlancoTexto, fontWeight = FontWeight.Bold)
                }
            }

            item {
                LazyRow {
                    items(imagenes) {
                        Image(
                            painterResource(it),
                            contentDescription = null,
                            modifier = Modifier
                                .width(250.dp)
                                .height(170.dp)
                                .padding(8.dp)
                        )
                    }
                }
            }

            item {
                Text(stringResource(R.string.titulo), color = BlancoTexto, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
            }

            item {
                Text(stringResource(R.string.autor), color = BlancoTexto, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
            }

            item {
                Text(stringResource(R.string.descripcion), color = BlancoTexto, textAlign = TextAlign.Center, modifier = Modifier.padding(16.dp))
            }
        }
    }
}



fun cambiarIdioma(context: Context, idioma: String, reiniciar: Boolean) {

    val locale = Locale(idioma)
    Locale.setDefault(locale)

    val config = Configuration()
    config.setLocale(locale)

    context.resources.updateConfiguration(
        config,
        context.resources.displayMetrics
    )

    val prefs = context.getSharedPreferences("config", Context.MODE_PRIVATE)
    prefs.edit().putString("idioma", idioma).apply()

    if (reiniciar) {
        val intent = Intent(context, MainActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }
}