package com.example.myimadapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val edtText = findViewById<EditText>(R.id.edtText)
        val txtDisplay = findViewById<TextView>(R.id.txtDisplay)
        val btnCompute = findViewById<Button>(R.id.btnCompute)
        val btnClear = findViewById<Button>(R.id.btnClear)


        btnCompute.setOnClickListener {
            val timeofday = edtText.text.toString()
            if (timeofday == "Morning") {
                txtDisplay.text = "Messasage a family member  wishing them a good morning to start their day"}

            else if (timeofday == "Mid Morning"){
                txtDisplay.text = "Message a coworker to show appreciation." }

            else if (timeofday == "Afternoon"){
                txtDisplay.text = "Pass along a meme or link to your friend you think they will like "
            }

            else if (timeofday == "Afternoon Break or snack time"){
                txtDisplay.text ="Send a quick thinking of you message"
            }

            else if (timeofday == "Dinner time"){
                txtDisplay.text = "Ring a friend or relative for a quick catch-up"
            }

            else if (timeofday =="Twilight or Late hours"){
                txtDisplay.text = "Leave a nice shoutout on friends's post"}

            else {
                print("Enter a time of date")

            }

            btnClear.setOnClickListener(){
                txtDisplay.text = ""
            }



        }






        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}