package com.example.password_validator

import android.graphics.Color
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btn: MaterialButton = findViewById(R.id.check_btn)
        val container: TextInputLayout = findViewById(R.id.password_container_til)
        val password: EditText = findViewById(R.id.password_et)
        val result: ImageView = findViewById(R.id.result_iv)

        btn.setOnClickListener {
            val pass = password.text.toString()

            if (pass.isBlank()) {
                container.error = "Required"
                result.setImageResource(android.R.color.transparent)
            } else if (pass.length < 6) {
                Toast.makeText(this, "Short pass", Toast.LENGTH_SHORT).show()
                result.setImageResource(android.R.color.transparent)
            } else {
                val count = validatePassword(pass)
                when (count) {
                    1 -> {
                        result.setImageResource(R.drawable.weak_password)
                        container.boxStrokeColor = Color.RED
                    }

                    2 -> {
                        result.setImageResource(R.drawable.medium_password)
                        container.boxStrokeColor = Color.YELLOW
                    }

                    else -> {
                        result.setImageResource(R.drawable.strong_password)
                        container.boxStrokeColor = Color.GREEN
                    }
                }
            }
        }
    }
}


fun validatePassword(text: String): Int {
    val hasLowercase = Regex("[a-z]").containsMatchIn(text)
    val hasUppercase = Regex("[A-Z]").containsMatchIn(text)
    val hasSpecial = Regex("[^a-zA-Z0-9]").containsMatchIn(text)

    val typesCount = listOf(hasLowercase, hasUppercase, hasSpecial).count { it }

    return when (typesCount) {
        1 -> 1 // weak
        2 -> 2 // medium
        3 -> 3 // strong
        else -> 0
    }
}