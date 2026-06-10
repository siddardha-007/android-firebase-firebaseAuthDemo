package com.example.firebaseauthdemo

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.firebaseauthdemo.databinding.ActivityMainBinding
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()

        binding.btnRegister.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()){
                Toast.makeText(this,"Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            registerUser(email,password)
        }

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()){
                Toast.makeText(this,"Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            loginUser(email,password)
        }

        if (auth.currentUser != null) {
            Toast.makeText(
                this,
                "Already Logged In",
                Toast.LENGTH_SHORT
            ).show()
            startActivity(
                Intent(this, HomeActivity::class.java)
            )
            finish()
        }
    }

    private fun registerUser(email : String, password : String){
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                Toast.makeText(this,"Registration successful", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {
                print(it.message)
                Toast.makeText(this,it.message, Toast.LENGTH_SHORT).show()
            }
    }


    private fun loginUser(email : String, password : String){
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                Toast.makeText(this,"Login successful", Toast.LENGTH_SHORT).show()
                startActivity(
                    Intent(this, HomeActivity::class.java)
                )
                finish()
            }
            .addOnFailureListener {
                print(it.message)
                Toast.makeText(this,it.message, Toast.LENGTH_SHORT).show()
            }
    }

}