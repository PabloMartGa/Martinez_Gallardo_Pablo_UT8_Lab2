package com.isengard.atlas_reinos_libres

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

// Fragmento reutilizable: enseña un título y una descripción que le llegan por argumentos.
// Lo uso para Gondor, Rohan, Rivendell y también para Mordor.
class FragmentoInfoPagina : Fragment() {

    // Infla el layout del fragmento
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragmeto_info_pagina, container, false)

    // Aquí ya existe la vista, así que rellenamos los textos con los argumentos
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<TextView>(R.id.tvTituloPagina).text = arguments?.getString(ARG_TITULO)
        view.findViewById<TextView>(R.id.tvDescripcionPagina).text = arguments?.getString(ARG_DESC)
    }

    companion object {
        private const val ARG_TITULO = "titulo"
        private const val ARG_DESC = "desc"

        // Crea el fragmento ya con sus datos metidos en un Bundle
        fun newInstance(titulo: String, desc: String) = FragmentoInfoPagina().apply {
            arguments = Bundle().apply {
                putString(ARG_TITULO, titulo)
                putString(ARG_DESC, desc)
            }
        }
    }
}