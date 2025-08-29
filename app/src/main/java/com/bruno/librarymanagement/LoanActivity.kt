package com.bruno.librarymanagement

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*


class LoanActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_loan)

        val etName = findViewById<EditText>(R.id.etFullNameLoan)
        val etRegistration = findViewById<EditText>(R.id.etRegistrationLoan)
        val etBookCode = findViewById<EditText>(R.id.etBookCodeLoan)
        val cbAgreement = findViewById<CheckBox>(R.id.cbResponsibilityLoan)
        val btnSubmit = findViewById<Button>(R.id.btnSubmitLoan)

        // Só ativa o botão quando o checkbox for marcado
        cbAgreement.setOnCheckedChangeListener { _, isChecked ->
            btnSubmit.isEnabled = isChecked
        }

        btnSubmit.setOnClickListener {
            val name = etName.text.toString().trim()
            val registration = etRegistration.text.toString().trim()
            val bookCode = etBookCode.text.toString().trim()

            if (name.isEmpty() || registration.isEmpty() || bookCode.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // TODO: Enviar dados para o Firebase
            Toast.makeText(this, "Book loan registered successfully!", Toast.LENGTH_SHORT).show()
            finish() // fecha a tela e volta para o menu
        }
    }
}
