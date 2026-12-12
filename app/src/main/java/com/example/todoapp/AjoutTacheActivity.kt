
package com.example.todoapp

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class AjoutTacheActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private var dateChoisie = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ajout_tache)

        dbHelper = DatabaseHelper(this)

        val edtTitre = findViewById<EditText>(R.id.edtTitreAjout)
        val edtDescription = findViewById<EditText>(R.id.edtDescription)
        val btnDate = findViewById<Button>(R.id.btnChoisirDate)
        val spinnerStatut = findViewById<Spinner>(R.id.spinnerStatut)
        val btnEnregistrer = findViewById<Button>(R.id.btnEnregistrer)
        val btnAnnuler = findViewById<Button>(R.id.btnAnnuler)

        // Choisir une date
        btnDate.setOnClickListener {
            val calendrier = Calendar.getInstance()

            val dialogue = DatePickerDialog(
                this,
                { _, annee, mois, jour ->
                    dateChoisie = "$jour/${mois + 1}/$annee"
                    btnDate.text = dateChoisie
                },
                calendrier.get(Calendar.YEAR),
                calendrier.get(Calendar.MONTH),
                calendrier.get(Calendar.DAY_OF_MONTH)
            )

            dialogue.show()
        }

        // Enregistrer une tâche
        btnEnregistrer.setOnClickListener {

            val titre = edtTitre.text.toString().trim()
            val description = edtDescription.text.toString().trim()
            val statut = spinnerStatut.selectedItem.toString()

            if (titre.isEmpty()) {
                Toast.makeText(this, "Veuillez saisir un titre", Toast.LENGTH_SHORT).show()
            } else if (dateChoisie.isEmpty()) {
                Toast.makeText(this, "Veuillez choisir une date", Toast.LENGTH_SHORT).show()
            } else {

                val tache = Tache(
                    titre,
                    description,
                    dateChoisie,
                    statut
                )

                val resultat = dbHelper.ajouterTache(tache)

                if (resultat != -1L) {
                    Toast.makeText(this, "Tâche enregistrée", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "Erreur lors de l'enregistrement", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // Annuler
        btnAnnuler.setOnClickListener {
            finish()
        }
    }
}
