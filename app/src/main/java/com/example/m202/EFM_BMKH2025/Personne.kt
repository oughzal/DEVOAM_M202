package com.example.m202.EFM_BMKH2025

open class Personne(
    var nom : String,
    var prenom : String,
    var tel : String
) {
    open fun afficherInfo(){
        println("nom : $nom")
        println("prenom : $prenom")
        println("tel : $tel")
    }
}