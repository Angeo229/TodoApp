
package com.example.todoapp

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "TodoDatabase", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        val creationTable = """
            CREATE TABLE taches (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                titre TEXT NOT NULL,
                description TEXT,
                date_limite TEXT,
                statut TEXT NOT NULL
            )
        """.trimIndent()

        db.execSQL(creationTable)
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        ancienneVersion: Int,
        nouvelleVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS taches")
        onCreate(db)
    }

    // Ajouter une tâche dans la base de données
    fun ajouterTache(tache: Tache): Long {
        val db = writableDatabase

        val valeurs = ContentValues().apply {
            put("titre", tache.titre)
            put("description", tache.description)
            put("date_limite", tache.dateLimite)
            put("statut", tache.statut)
        }

        val resultat = db.insert("taches", null, valeurs)

        db.close()

        return resultat
    }

    // Récupérer toutes les tâches enregistrées
    fun obtenirTaches(): MutableList<Tache> {
        val liste = mutableListOf<Tache>()
        val db = readableDatabase

        val curseur = db.rawQuery(
            "SELECT id, titre, description, date_limite, statut FROM taches",
            null
        )

        if (curseur.moveToFirst()) {
            do {
                val id = curseur.getInt(0)
                val titre = curseur.getString(1)
                val description = curseur.getString(2) ?: ""
                val dateLimite = curseur.getString(3) ?: ""
                val statut = curseur.getString(4)

                val tache = Tache(
                    titre,
                    description,
                    dateLimite,
                    statut,
                    id
                )

                liste.add(tache)

            } while (curseur.moveToNext())
        }

        curseur.close()
        db.close()

        return liste
    }

    // Modifier le statut d'une tâche
    fun modifierStatut(id: Int, nouveauStatut: String): Int {
        val db = writableDatabase

        val valeurs = ContentValues().apply {
            put("statut", nouveauStatut)
        }

        val resultat = db.update(
            "taches",
            valeurs,
            "id = ?",
            arrayOf(id.toString())
        )

        db.close()

        return resultat
    }

    // Supprimer une tâche
    fun supprimerTache(id: Int): Int {
        val db = writableDatabase

        val resultat = db.delete(
            "taches",
            "id = ?",
            arrayOf(id.toString())
        )

        db.close()

        return resultat
    }

    // Récupérer une tâche grâce à son identifiant
    fun obtenirTacheParId(id: Int): Tache? {

        val db = readableDatabase

        val curseur = db.rawQuery(
            "SELECT id, titre, description, date_limite, statut FROM taches WHERE id = ?",
            arrayOf(id.toString())
        )

        var tache: Tache? = null

        if (curseur.moveToFirst()) {

            tache = Tache(
                curseur.getString(1),
                curseur.getString(2) ?: "",
                curseur.getString(3) ?: "",
                curseur.getString(4),
                curseur.getInt(0)
            )
        }

        curseur.close()
        db.close()

        return tache
    }



}
