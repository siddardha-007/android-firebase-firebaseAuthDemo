package com.example.firebaseauthdemo

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.firebaseauthdemo.databinding.ActivityHomeBinding
import com.example.firebaseauthdemo.databinding.ActivityMainBinding
import com.google.firebase.auth.FirebaseAuth

class HomeActivity : AppCompatActivity() {

    lateinit var bindingHome: ActivityHomeBinding

    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindingHome = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(bindingHome.root)

        auth = FirebaseAuth.getInstance()
        val user = auth.currentUser

        bindingHome.tvEmail.text = "Email: ${user?.email}"
        bindingHome.tvUid.text = "UID: ${user?.uid}"

        bindingHome.btnLogout.setOnClickListener {
            auth.signOut()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}