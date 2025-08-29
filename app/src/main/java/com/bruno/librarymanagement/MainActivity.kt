package com.bruno.librarymanagement

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnRetirar = findViewById<Button>(R.id.btnIrParaRetirada)
        val btnDevolver = findViewById<Button>(R.id.btnIrParaDevolucao)
        val btnIssues = findViewById<Button>(R.id.btnGoToIssues)

        btnRetirar.setOnClickListener {
            startActivity(Intent(this, LoanActivity::class.java))
        }

        btnDevolver.setOnClickListener {
            startActivity(Intent(this, ReturnActivity::class.java))
        }

        btnIssues.setOnClickListener {
            startActivity(Intent(this, IssuesActivity::class.java))
        }
    }
}
