package com.example.l0g1nprueba

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import android.widget.Button

class MainActivity : AppCompatActivity() {

    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        firebaseAuth = FirebaseAuth.getInstance()

        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            firebaseAuth.signOut()
            val intent = Intent(this, singIN::class.java)
            startActivity(intent)
            finish()
        }
    }
}
