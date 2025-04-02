package com.example.myapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class recyclerActivity2 : AppCompatActivity() {
    private lateinit var pahlawanRecyclerView:RecyclerView
    private lateinit var pahlawanAdapter:MyAdapter
    private lateinit var listPahlawan:ArrayList<ItemData>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recycler2)

        pahlawanRecyclerView = findViewById(R.id.pahlawanRV)
        listPahlawan = ArrayList()

        listPahlawan.add(ItemData(R.drawable.mohhatta,"Mohammad Hatta","Sumatra Barat"))
        listPahlawan.add(ItemData(R.drawable.pattimura,"Pattimura","Maluku"))
        listPahlawan.add(ItemData(R.drawable.rakartini,"RA. Kartini", "Jawa Tengah"))
        listPahlawan.add(ItemData(R.drawable.teukuumar,"Teuku Umar","Aceh"))
        listPahlawan.add(ItemData(R.drawable.silaspapare,"Silas Papare","Papua"))
        listPahlawan.add(ItemData(R.drawable.franskaiseipo,"Frans Kaisiepo","Papua"))
        listPahlawan.add(ItemData(R.drawable.johanisdimara,"Johanis A Dimara","Papua"))
        listPahlawan.add(ItemData(R.drawable.sisingamangaraja,"Si Singamangaraja XII","Sumatera Utara"))

        pahlawanRecyclerView.layoutManager = LinearLayoutManager(this)
        pahlawanRecyclerView.setHasFixedSize(true)
        pahlawanAdapter = MyAdapter(listPahlawan)
        pahlawanRecyclerView.adapter =pahlawanAdapter

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}