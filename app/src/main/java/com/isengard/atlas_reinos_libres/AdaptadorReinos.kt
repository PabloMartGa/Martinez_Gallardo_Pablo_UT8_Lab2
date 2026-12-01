package com.isengard.atlas_reinos_libres

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

// Datos de cada reino (nombre = título de la pestaña)
data class Reino(val nombre: String, val descripcion: String)

// Adaptador del ViewPager2. Recibe un Fragment (no una Activity) porque
// el ViewPager2 vive dentro de ReinosFragment; así usa childFragmentManager.
class AdaptadorReinos(fragment: Fragment) : FragmentStateAdapter(fragment) {

    // Para añadir otro reino solo hay que añadir otra línea aquí
    val reinos = listOf(
        Reino(
            "Gondor",
            "Reino de los hombres con capital en Minas Tirith, la ciudad blanca. " +
                    "Es la primera defensa frente a las tierras de Mordor."
        ),
        Reino(
            "Rohan",
            "Tierra de grandes llanuras y de los señores de los caballos. " +
                    "Su capital es Edoras y su fortaleza es el Abismo de Helm."
        ),
        Reino(
            "Rivendell",
            "Refugio de los elfos en un valle escondido, gobernado por Elrond. " +
                    "Allí se reunió el Consejo que decidió el destino del Anillo."
        )
    )

    // Cuántas páginas hay
    override fun getItemCount(): Int = reinos.size

    // Crea la página de la posición pedida reutilizando el mismo fragmento
    override fun createFragment(position: Int): Fragment {
        val reino = reinos[position]
        return FragmentoInfoPagina.newInstance(reino.nombre, reino.descripcion)
    }
}