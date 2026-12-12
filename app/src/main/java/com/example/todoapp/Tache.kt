package com.example.todoapp

data class Tache(
    var titre: String,
    var description: String,
    var dateLimite: String,
    var statut: String,
    var id: Int = 0
)