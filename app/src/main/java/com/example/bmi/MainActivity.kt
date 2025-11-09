package com.example.bmi

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    lateinit var weightTv:EditText
    lateinit var heightTv:EditText
    lateinit var sharedPreferences: SharedPreferences
    lateinit var editor: SharedPreferences.Editor
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        sharedPreferences = getSharedPreferences("my_sf", MODE_PRIVATE)
        editor = sharedPreferences.edit()
        weightTv = findViewById<EditText>(R.id.weightInput)
        heightTv = findViewById<EditText>(R.id.heightInputTv)
        val submitBtnTv = findViewById<Button>(R.id.submitBtn)
        submitBtnTv.setOnClickListener{
            if(weightTv.text.isNullOrEmpty() || heightTv.text.isNullOrEmpty()){
                Toast.makeText(this, "Enter Nae and Age",Toast.LENGTH_SHORT).show()
            }else
            {
                val extras = Bundle()
                extras.putInt("weight", weightTv.text.toString().toInt())
                extras.putInt("height", heightTv.text.toString().toInt() )
                val intent = Intent(this, finalScreen::class.java).putExtras(extras)
                startActivity(intent)
            }
        }



    }

    override fun onPause() {
        super.onPause()

//        editor.putInt("weight", weightTv.text.toString().toInt())
//        editor.putInt("height", heightTv.text.toString().toInt() )
        val weight = weightTv.text.toString().toInt()
        val height = heightTv.text.toString().toInt();
        editor.apply{
            putInt("sf_weight",weight)
            putInt("sf_height",height)
            commit()
        }

    }

    override fun onResume() {
        super.onResume()
        val weight = sharedPreferences.getInt("sf_weight",0)
        val height = sharedPreferences.getInt("sf_height",0);
        if(weight!=0){
            weightTv.setText(weight.toString())
        }
        if(height!=0){

            heightTv.setText(height.toString())
        }

    }
}