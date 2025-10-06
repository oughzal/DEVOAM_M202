package com.example.m202.clases

import java.time.LocalDate

class Person(var nom:String,var prenom:String, age:Int) {
    var id : Int = 0
    companion object{
        var cmpt : Int = 0
    }
    init {
        cmpt += 1
        id = cmpt
    }


    var dateNaissance : LocalDate = LocalDate.now()
        set(value) {
            field= value
        }
    val fallName : String
        get() = "${this.nom} ${this.prenom}"
}

fun main() {
   val s1 = Stagiaire(1,"nom1","prenom1")
    s1.nom = "DEVOAM"
    s1.prenom ="201"
    println(s1.fallName)
    s1.nom ="nom2"
    println(s1.fallName)

}

data class Stagiaire(
    var id : Int =0,
    var nom : String="",
    var prenom: String ="",
){
    val fallName : String by lazy {
        "$nom $prenom"
    }
}