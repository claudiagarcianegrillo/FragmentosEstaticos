package com.example.fragmentestaticosclaudia

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

class PrimerFragment : Fragment() {

    //Asociamos el fragmento a su Activity y recibimos el contexto
    override fun onAttach(context: Context) {
        super.onAttach(context)
    }

    //Iniciamos los componentes
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    //Creamos la UI del fragmento y esto devuelve la vista que se mostrará en el container
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.activity_primer_fragment, container, false)
    }
}