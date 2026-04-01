package com.example.loginrb

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        val username = findViewById<EditText>(R.id.username)

        val password = findViewById<EditText>(R.id.password)

        val loginBtn = findViewById<Button>(R.id.loginBtn)

        val registerBtn = findViewById<Button>(R.id.registerBtn)



        loginBtn.setOnClickListener {



            if(username.text.toString() == "admin" && password.text.toString() == "1234") {



                val intent = Intent(this, WelcomeActivity::class.java)

                startActivity(intent)



            } else {



                Toast.makeText(this,"Login Failed",Toast.LENGTH_SHORT).show()



            }



        }



        registerBtn.setOnClickListener {



            val intent = Intent(this, RegisterActivity::class.java)

            startActivity(intent)



        }



    }



}