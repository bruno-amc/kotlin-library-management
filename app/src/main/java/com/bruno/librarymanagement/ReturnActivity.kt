package com.bruno.librarymanagement

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*


class ReturnActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_return)

        val etName = findViewById<EditText>(R.id.etFullNameReturn)
        val etRegistration = findViewById<EditText>(R.id.etRegistrationReturn)
        val etBookCode = findViewById<EditText>(R.id.etBookCodeReturn)
        val etNotes = findViewById<EditText>(R.id.etNotes)
        val cbAgreement = findViewById<CheckBox>(R.id.cbResponsibilityReturn)
        val btnSubmit = findViewById<Button>(R.id.btnSubmitReturn)

        cbAgreement.setOnCheckedChangeListener { _, isChecked ->
            btnSubmit.isEnabled = isChecked
        }

        btnSubmit.setOnClickListener {
            val name = etName.text.toString().trim()
            val registration = etRegistration.text.toString().trim()
            val bookCode = etBookCode.text.toString().trim()
            val notes = etNotes.text.toString().trim()

            if (name.isEmpty() || registration.isEmpty() || bookCode.isEmpty()) {
                Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // TODO: Enviar atualização para o Firebase (devolução)
            Toast.makeText(this, "Book return registered successfully!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
