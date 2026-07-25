package com.example.linkedin_2

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.shashank.sony.fancytoastlib.FancyToast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        Thread.sleep(3000)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val ToastButton = findViewById<Button>(R.id.button)

        ToastButton.setOnClickListener {
            Toast.makeText(this,"Hi I am Button",Toast.LENGTH_LONG).show()
        }

        val ButtonDef = findViewById<Button>(R.id.button2)
        val Buttonfan = findViewById<Button>(R.id.Button3)

        ButtonDef.setOnClickListener {
            FancyToast.makeText(this,"Nope !",FancyToast.LENGTH_LONG,FancyToast.DEFAULT,true).show();

        }
        Buttonfan.setOnClickListener {
            FancyToast.makeText(this,"Hell Naa !",FancyToast.LENGTH_LONG,FancyToast.ERROR,true).show();

        }


    }



}