package es.etg.adaptadores

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.GridView
import android.widget.ListView
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    companion object {
        const val MUNICIPIO_PARLA = "Parla"
        const val MUNICIPIO_PINTO = "Pinto"
        const val MUNICIPIO_VALDEMORO = "Valdemoro"

    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val sp: GridView = findViewById(R.id.gridView)
        sp.adapter = getAdapter() //Metodo con el adaptador

        sp.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
            override fun onNothingSelected(parent: AdapterView<*>?) {
            }
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                Toast.makeText(view?.context, "Seleccionado $position", Toast.LENGTH_SHORT).show()
            }
        }
    }
    /*fun getAdapter(): ArrayAdapter<CharSequence> {
        val adapter = ArrayAdapter.createFromResource(this,
            R.array.lista_ciudades,
            android.R.layout.simple_list_item_1)
        return adapter;
    }

     */
    /*fun getAdapter(): ArrayAdapter<String> {
        val ciudades = arrayOf(MUNICIPIO_PARLA, MUNICIPIO_PINTO, MUNICIPIO_VALDEMORO)
        val listaCiudades = ciudades.toMutableList()
        for (i in 1..10000) {
            listaCiudades.add("Ciudad $i")
        }
        val adapter = ArrayAdapter(this,android.R.layout.simple_list_item_1,listaCiudades)
        return adapter;
    }

     */
    fun getAdapter(): ArrayAdapter<String> {
        val ciudades = arrayOf(MUNICIPIO_PARLA, MUNICIPIO_PINTO, MUNICIPIO_VALDEMORO)
        val adapter = ArrayAdapter(this,android.R.layout.simple_list_item_activated_1,ciudades)
        return adapter;
    }

}