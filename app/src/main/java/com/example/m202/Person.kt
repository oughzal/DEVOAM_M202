package com.example.m202


class Stagiaire(var nom:String,val prenom:String)

fun main() {
    val s1 = Stagiaire("nom1","prenom1")
    val s2 = Stagiaire("nom1","prenom1")
    println(s1)
    println(s1==s2)
}

class Person(nom: String) {
    constructor(nom:String,prenom:String):this(nom){
        this.nom = nom
        this.prenom = prenom
    }
    var nom : String ="" // attribut d'instance
    var prenom : String =""
    fun methode1(){

    }
    companion object{
        // attributs et methode de classe
        var compt = 0
    }
}