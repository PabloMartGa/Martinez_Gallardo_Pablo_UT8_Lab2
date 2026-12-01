package com.isengard.atlas_reinos_libres

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var toolbar: MaterialToolbar

    // Qué opción del menú está abierta ahora (para guardarla al girar la pantalla)
    private var seccionActual = R.id.nav_reinos

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        toolbar = findViewById(R.id.toolbar)
        drawerLayout = findViewById(R.id.drawerLayout)
        val navigationView = findViewById<NavigationView>(R.id.navigationView)

        // La toolbar hace de barra de acción
        setSupportActionBar(toolbar)

        // Icono hamburguesa: abre y cierra el cajón y gira al moverlo
        val toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.abrir_menu,
            R.string.cerrar_menu
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Pantalla inicial. Si ya había estado antes (giro de pantalla) solo recupero el título
        if (savedInstanceState == null) {
            mostrarSeccion(R.id.nav_reinos)
        } else {
            seccionActual = savedInstanceState.getInt(KEY_SECCION, R.id.nav_reinos)
            toolbar.title = tituloDe(seccionActual)
        }
        navigationView.setCheckedItem(seccionActual)

        // Al pulsar una opción del menú cambiamos el fragmento y cerramos el cajón
        navigationView.setNavigationItemSelectedListener { item ->
            mostrarSeccion(item.itemId)
            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }

        // Botón Atrás: si el cajón está abierto lo cierra, si no sale como siempre
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    // Guarda la sección actual
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_SECCION, seccionActual)
    }

    // Cambia el fragmento del contenedor y el título de la toolbar
    private fun mostrarSeccion(itemId: Int) {
        val fragmento = when (itemId) {
            R.id.nav_mordor -> FragmentoInfoPagina.newInstance(
                "¡Alerta en Barad-dûr!",
                "La Torre Oscura vigila todo Mordor. El Ojo busca el Anillo, " +
                        "así que ningún reino libre está a salvo."
            )
            else -> FragmentoReinos()
        }
        seccionActual = itemId
        toolbar.title = tituloDe(itemId)

        supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.contenedorPrincipal, fragmento)
            .commit()
    }

    // Título de la toolbar según la opción
    private fun tituloDe(itemId: Int): String =
        if (itemId == R.id.nav_mordor) getString(R.string.menu_mordor)
        else getString(R.string.menu_reinos)

    companion object {
        private const val KEY_SECCION = "seccion_actual"
    }
}