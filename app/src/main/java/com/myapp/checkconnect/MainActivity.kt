package com.myapp.checkconnect

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import com.myapp.checkconnect.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    private lateinit var  layoutDisconnected : LinearLayout
    private lateinit var layoutConnected: LinearLayout
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        layoutDisconnected = findViewById(R.id.layoutDisconnected)
        layoutConnected = findViewById(R.id.layoutConnected)

        val networkConnection = NetworkConnection(applicationContext)
        networkConnection.observe(this, Observer {
            isConnected->
            if(isConnected){

                layoutDisconnected.visibility = View.GONE

                layoutConnected.visibility = View.VISIBLE

            }else{
                layoutDisconnected.visibility = View.VISIBLE
                layoutConnected.visibility = View.GONE

            }
        })
    }
}