package com.example.kreedaankana

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.kreedaankana.databinding.ActivityLoginBinding
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private val firebaseAuth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Skip login if session is active
        if (firebaseAuth.currentUser != null) {
            goToMainDashboard()
            return
        }

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val email = binding.editEmail.text.toString().trim()
            val pass = binding.editPassword.text.toString().trim()
            
            if (performValidation(email, pass)) {
                toggleLoadingState(true)
                firebaseAuth.signInWithEmailAndPassword(email, pass).addOnCompleteListener { result ->
                    toggleLoadingState(false)
                    if (result.isSuccessful) {
                        goToMainDashboard()
                    } else {
                        val errorMessage = result.exception?.message ?: "Authentication failed"
                        Toast.makeText(this, "Sign In Error: $errorMessage", Toast.LENGTH_LONG).show()
                    }
                }
            }
        }

        binding.btnRegister.setOnClickListener {
            val email = binding.editEmail.text.toString().trim()
            val pass = binding.editPassword.text.toString().trim()
            
            if (performValidation(email, pass)) {
                if (pass.length < 6) {
                    binding.layoutPassword.error = "Minimum 6 characters required"
                    return@setOnClickListener
                }
                
                toggleLoadingState(true)
                firebaseAuth.createUserWithEmailAndPassword(email, pass).addOnCompleteListener { result ->
                    toggleLoadingState(false)
                    if (result.isSuccessful) {
                        Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show()
                        goToMainDashboard()
                    } else {
                        val error = result.exception?.message ?: "Unknown error"
                        Toast.makeText(this, "Registration Failed: $error", Toast.LENGTH_LONG).show()
                        
                        if (error.contains("CONFIGURATION_NOT_FOUND", ignoreCase = true)) {
                            Toast.makeText(this, "Note: Enable Email/Password in Firebase Console.", Toast.LENGTH_LONG).show()
                        }
                    }
                }
            }
        }
    }

    private fun performValidation(email: String, pass: String): Boolean {
        var status = true
        binding.layoutEmail.error = null
        binding.layoutPassword.error = null

        if (email.isEmpty()) {
            binding.layoutEmail.error = "Please enter your email"
            status = false
        }
        if (pass.isEmpty()) {
            binding.layoutPassword.error = "Please enter your password"
            status = false
        }
        return status
    }

    private fun toggleLoadingState(show: Boolean) {
        binding.loader.visibility = if (show) View.VISIBLE else View.GONE
        binding.btnLogin.isEnabled = !show
        binding.btnRegister.isEnabled = !show
    }

    private fun goToMainDashboard() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
