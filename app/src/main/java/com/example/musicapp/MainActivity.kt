package com.example.musicapp

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

class MainActivity : AppCompatActivity() {

    lateinit var myAdapter: MyAdapter
    lateinit var retrofitBuilder: ApiInterface
    lateinit var myRecyclerview: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // recyclerview
        myRecyclerview = findViewById(R.id.recyclerview)
        myRecyclerview.layoutManager = LinearLayoutManager(this)
        myAdapter = MyAdapter(this, mutableListOf())
        myRecyclerview.adapter = myAdapter

        //divider
        myRecyclerview.addItemDecoration(DividerItemDecoration(this, LinearLayoutManager.VERTICAL))

        retrofitBuilder = Retrofit.Builder()
            .baseUrl("https://deezerdevs-deezer.p.rapidapi.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiInterface::class.java)


        val searchBar = findViewById<SearchView>(R.id.search_bar)

        searchBar.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                if (!query.isNullOrEmpty()) {
                    Log.d("Search", "Submitted: $query")
                    songlist(query)
                }
                return true
            }
            override fun onQueryTextChange(newText: String): Boolean {
                Log.d("Search", "Changed: $newText")
                return true
            }
        })

    }

    private fun songlist(query: String) {


        val retrofitData = retrofitBuilder.getdata(query)

        retrofitData.enqueue(object : Callback<MyData?> {
            override fun onResponse(call: Call<MyData?>, response: Response<MyData?>) {
                val datalist = response.body()?.data ?: emptyList()
                myAdapter.UpdateData(datalist)
                Log.d("TAG: OnResponse", "OnResponse: " + response.body())

            }

            override fun onFailure(call: Call<MyData?>, t: Throwable) {
                Log.d("TAG: onFailure", "OnFailure" + t.message)
            }
        })
    }
}


