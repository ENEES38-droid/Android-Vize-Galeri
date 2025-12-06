package com.example.galeri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val imageViewPhoto = findViewById<ImageView>(R.id.imageViewPhoto)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnCancel = findViewById<Button>(R.id.btnCancel)


        btnSave.setOnClickListener {
            tvStatus.text = "Resim kaydedildi"
        }


        btnCancel.setOnClickListener {
            tvStatus.text = "İptal edildi"
        }
    }
}