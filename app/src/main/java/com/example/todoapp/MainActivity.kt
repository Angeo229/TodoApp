
package com.example.todoapp

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import android.widget.CheckBox
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var conteneurTaches: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DatabaseHelper(this)

        conteneurTaches = findViewById(R.id.conteneurTaches)

        val btnAjouter = findViewById<Button>(R.id.btnAjouter)

        btnAjouter.setOnClickListener {
            val intention = Intent(this, AjoutTacheActivity::class.java)
            startActivity(intention)
        }
    }

    override fun onResume() {
        super.onResume()

        if (::dbHelper.isInitialized && ::conteneurTaches.isInitialized) {
            afficherTaches()
        }
    }

    private fun afficherTaches() {

        conteneurTaches.removeAllViews()

        val listeTaches = dbHelper.obtenirTaches()

        if (listeTaches.isEmpty()) {
            val message = TextView(this)
            message.text = "Aucune tâche enregistrée"
            message.textSize = 16f
            message.gravity = Gravity.CENTER
            message.setPadding(10, 30, 10, 30)

            conteneurTaches.addView(message)
        } else {

            for (tache in listeTaches) {

                val carte = LinearLayout(this)
                carte.orientation = LinearLayout.VERTICAL
                carte.setPadding(20, 15, 20, 15)
                carte.setBackgroundColor(0xFFFFFFFF.toInt())

                val titre = TextView(this)
                titre.text = tache.titre
                titre.textSize = 20f
                titre.setTextColor(0xFF222222.toInt())

                val date = TextView(this)
                date.text = "Date limite : ${tache.dateLimite}"
                date.textSize = 14f

                val statut = CheckBox(this)
                statut.text = "Terminée"
                statut.isChecked = tache.statut == "Terminée"
                statut.textSize = 14f
                statut.isEnabled = true
                statut.setOnCheckedChangeListener { _, estCoche ->

                    val nouveauStatut = if (estCoche) {
                        "Terminée"
                    } else {
                        "À faire"
                    }

                    dbHelper.modifierStatut(tache.id, nouveauStatut)

                    Toast.makeText(
                        this,
                        "Statut modifié",
                        Toast.LENGTH_SHORT
                    ).show()

                    afficherTaches()
                }

                val btnDetails = Button(this)
                btnDetails.text = "Voir les détails"

                btnDetails.setOnClickListener {
                    val intention = Intent(this, DetailsTacheActivity::class.java)
                    intention.putExtra("id_tache", tache.id)
                    startActivity(intention)
                }

                val btnSupprimer = Button(this)
                btnSupprimer.text = "Supprimer"

                btnSupprimer.setOnClickListener {
                    dbHelper.supprimerTache(tache.id)
                    Toast.makeText(
                        this,
                        "Tâche supprimée",
                        Toast.LENGTH_SHORT
                    ).show()

                    afficherTaches()
                }

                carte.addView(titre)
                carte.addView(date)
                carte.addView(statut)
                carte.addView(btnDetails)
                carte.addView(btnSupprimer)

                val parametres = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )

                parametres.setMargins(0, 0, 0, 15)

                conteneurTaches.addView(carte, parametres)
            }
        }
    }
}
