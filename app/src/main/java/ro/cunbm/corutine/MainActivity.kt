package ro.cunbm.corutine

import ImageAdapter
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private val BASE_URL = "http://cti.ubm.ro/cmo/digits/"
    // Lista de URL-uri va reține adresele complete
    private val imageList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Setează layout-ul din XML (activity_main.xml)
        setContentView(R.layout.activity_main)

        // 1. Obținem referința la RecyclerView din layout-ul activity_main.xml
        recyclerView = findViewById(R.id.recyclerViewImages)

        // 2. Inițializăm RecyclerView-ul cu un GridLayoutManager pentru grila 3x3
        recyclerView.layoutManager = GridLayoutManager(this, 3)

        // 3. Setăm Adapter-ul
        recyclerView.adapter = ImageAdapter(imageList)

        // 4. Încărcăm URL-urile folosind corutine
        loadImages()
    }

    private fun loadImages() {
        // CoroutineScope(Dispatchers.IO) pornește o corutină pe un fir de I/O
        // pentru operații care nu blochează firul principal (generarea URL-urilor).
        CoroutineScope(Dispatchers.IO).launch {

            // Generăm 9 URL-uri, de la img1.jpg la img9.jpg
            for (i in 1..9) {
                // Numele fișierului este img[i].jpg
                val fileName = "img${i}.jpg"
                val imageUrl = "${BASE_URL}${fileName}"
                imageList.add(imageUrl)
            }

            // withContext(Dispatchers.Main) comută execuția înapoi pe firul principal (UI Thread)
            withContext(Dispatchers.Main) {
                // Actualizăm UI-ul (RecyclerView-ul) după ce am pregătit datele
                recyclerView.adapter?.notifyDataSetChanged()
            }
        }
    }
}