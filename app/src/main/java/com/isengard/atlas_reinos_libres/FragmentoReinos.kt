package com.isengard.atlas_reinos_libres

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

// Sección 1 del menú: pestañas + páginas deslizables con los tres reinos
class FragmentoReinos : Fragment() {

    private var mediator: TabLayoutMediator? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragmento_reinos, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tabLayout = view.findViewById<TabLayout>(R.id.tabLayout)
        val viewPager = view.findViewById<ViewPager2>(R.id.viewPagerReinos)

        // 1. Primero el adaptador. Le paso "this" (el Fragment), no la Activity
        val adapter = ReinosPagerAdapter(this)
        viewPager.adapter = adapter

        // 2. Después se unen pestañas y páginas. Sin .attach() no funciona.
        //    El título de cada pestaña sale de la lista de reinos del adaptador.
        mediator = TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = adapter.reinos[position].nombre
        }
        mediator?.attach()
    }

    // Al destruir la vista soltamos el mediator y el adaptador para no dejar referencias colgadas
    override fun onDestroyView() {
        mediator?.detach()
        mediator = null
        view?.findViewById<ViewPager2>(R.id.viewPagerReinos)?.adapter = null
        super.onDestroyView()
    }
}