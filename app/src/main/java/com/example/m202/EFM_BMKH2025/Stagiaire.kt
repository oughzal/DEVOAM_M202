package com.example.m202.EFM_BMKH2025

class Stagiaire(
    nom : String,
    prenom : String,
    tel : String,
    var code : Int
) : Personne(nom,prenom,tel) {
    var nbAbsence : Int = 0
    val notes : MutableList<Float> = mutableListOf()
    override fun afficherInfo() {
        super.afficherInfo()
        println("nombre d'absence : $nbAbsence")
        for(note in notes){
            print(note)
        }
        notes.forEach { print(it) }
    }
    fun ajouteAbsence(nb : Int){
        nbAbsence += nb
    }
    fun calculerMoyenne(): Float{
        if (notes.size ==0) return 0f
        var s = 0f
        for(note in notes){
            s += note
        }
        s = notes.fold(0f) {s,note -> s+note  }
        notes.average()
        notes.sum()
        return s/ notes.size


    }
}