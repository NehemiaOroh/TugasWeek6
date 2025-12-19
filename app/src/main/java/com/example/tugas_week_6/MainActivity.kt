package com.example.tugas_week_6

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tugas_week_6.adapter.CatAdapter
import com.example.tugas_week_6.model.CatBreed
import com.example.tugas_week_6.model.CatModel
import com.example.tugas_week_6.model.Gender

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var catAdapter: CatAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recycler_view)

        catAdapter = CatAdapter(layoutInflater, GlideImageLoader(this)) { cat ->
            showSelectionDialog(cat)
        }

        recyclerView.adapter = catAdapter
        recyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        // attach swipe-to-delete
        val itemTouchHelper = ItemTouchHelper(catAdapter.swipeToDeleteCallback)
        itemTouchHelper.attachToRecyclerView(recyclerView)

        // minimal 10 items (contoh data online images)
        catAdapter.setData(
            listOf(
                CatModel(Gender.Male, CatBreed.BalineseJavanese, "Fred", "Silent and deadly", "https://cdn2.thecatapi.com/images/7dj.jpg"),
                CatModel(Gender.Female, CatBreed.ExoticShorthair, "Wilma", "Cuddly assassin", "https://cdn2.thecatapi.com/images/egv.jpg"),
                CatModel(Gender.Unknown, CatBreed.AmericanCurl, "Curious George", "Award winning investigator", "https://cdn2.thecatapi.com/images/bpc.jpg"),
                CatModel(Gender.Male, CatBreed.AmericanCurl, "Tiger", "Playful and loud", "https://cdn2.thecatapi.com/images/MTY1ODIyMQ.jpg"),
                CatModel(Gender.Female, CatBreed.BalineseJavanese, "Luna", "Sleeps a lot", "https://cdn2.thecatapi.com/images/3bk.jpg"),
                CatModel(Gender.Male, CatBreed.ExoticShorthair, "Simba", "King of the couch", "https://cdn2.thecatapi.com/images/7fm.jpg"),
                CatModel(Gender.Female, CatBreed.AmericanCurl, "Molly", "Loves to climb", "https://cdn2.thecatapi.com/images/6qi.jpg"),
                CatModel(Gender.Male, CatBreed.BalineseJavanese, "Oreo", "Black & white ninja", "https://cdn2.thecatapi.com/images/1og.jpg"),
                CatModel(Gender.Female, CatBreed.ExoticShorthair, "Bella", "Curious explorer", "https://cdn2.thecatapi.com/images/4b6.jpg"),
                CatModel(Gender.Unknown, CatBreed.BalineseJavanese, "Noodle", "Speaks in purrs", "https://cdn2.thecatapi.com/images/9cc.jpg")
            )
        )
    }

    private fun showSelectionDialog(cat: CatModel) {
        AlertDialog.Builder(this)
            .setTitle("Item dipilih")
            .setMessage("Kamu memilih: ${cat.name}\nBreed: ${cat.breed}\nRole: ${cat.biography}")
            .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
            .show()
    }
}
