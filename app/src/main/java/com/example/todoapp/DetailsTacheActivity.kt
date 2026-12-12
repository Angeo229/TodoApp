
package com.example.todoapp

import android.os.Bundle
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetailsTacheActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private var idTache = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details_tache)

        dbHelper = DatabaseHelper(this)

        val txtTitre = findViewById<TextView>(R.id.txtTitreDetails)
        val txtDate = findViewById<TextView>(R.id.txtDateDetails)
        val txtDescription = findViewById<TextView>(R.id.txtDescriptionDetails)
        val txtStatut = findViewById<TextView>(R.id.txtStatutDetails)

        val spinnerStatut = findViewById<Spinner>(R.id.spinnerModifierStatut)
        val btnModifier = findViewById<Button>(R.id.btnModifierStatut)
        val btnRetour = findViewById<Button>(R.id.btnRetour)

        idTache = intent.getIntExtra("id_tache", -1)

        val tache = dbHelper.obtenirTacheParId(idTache)

        if (tache != null) {

            txtTitre.text = tache.titre
            txtDate.text = "Date limite : ${tache.dateLimite}"
            txtDescription.text = "Description : ${tache.description}"
            txtStatut.text = "Statut : ${tache.statut}"

            val position = resources.getStringArray(
                R.array.statuts_tache
            ).indexOf(tache.statut)

            if (position >= 0) {
                spinnerStatut.setSelection(position)
            }

        } else {
            Toast.makeText(this, "Tâche introuvable", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        btnModifier.setOnClickListener {

            val nouveauStatut = spinnerStatut.selectedItem.toString()

            val resultat = dbHelper.modifierStatut(
                idTache,
                nouveauStatut
            )

            if (resultat > 0) {
                Toast.makeText(
                    this,
                    "Statut modifié avec succès",
                    Toast.LENGTH_SHORT
                ).show()

                txtStatut.text = "Statut : $nouveauStatut"
            } else {
                Toast.makeText(
                    this,
                    "Erreur lors de la modification",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        btnRetour.setOnClickListener {
            finish()
        }
    }
}
