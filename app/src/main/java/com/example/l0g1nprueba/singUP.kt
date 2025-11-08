package com.example.l0g1nprueba

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.l0g1nprueba.databinding.ActivitySingUpBinding
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.auth.FirebaseAuth

class singUP : AppCompatActivity() {

    private lateinit var binding: ActivitySingUpBinding
    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySingUpBinding.inflate(LayoutInflater.from(this))
        setContentView(binding.root)

        firebaseAuth = FirebaseAuth.getInstance()

        binding.tvGoSingIn.setOnClickListener {
            val intent = Intent(this, singIN::class.java)
            startActivity(intent)
        }

        binding.btnSingup.setOnClickListener {
            val email: String = binding.etEmail.text.toString()
            val pass: String = binding.etPass.text.toString()
            val confPass: String = binding.etPass2.text.toString()

            if (email.isNotEmpty() && pass.isNotEmpty() && confPass.isNotEmpty()) {
                if (pass == confPass) {
                    firebaseAuth.createUserWithEmailAndPassword(email, pass)
                        .addOnCompleteListener {
                            if (it.isSuccessful) {
                                val intent = Intent(this, singIN::class.java)
                                startActivity(intent)
                            } else {
                                Toast.makeText(this, it.exception.toString(), Toast.LENGTH_SHORT).show()
                            }
                        }
                } else {
                    Snackbar.make(it, "No coincide password..!!", Snackbar.LENGTH_SHORT).show()
                }
            } else {
                Snackbar.make(it, "Datos incorrectos..!!", Snackbar.LENGTH_SHORT).show()
            }
        }
    }
}
