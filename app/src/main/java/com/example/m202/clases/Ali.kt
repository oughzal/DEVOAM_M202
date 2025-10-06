package com.example.m202.clases

object Ali {
    var nom = "nom1"
    fun methode1(){
        println("Methode")
    }
}

fun main() {
    Ali.nom ="nom2"
    Ali.methode1()
}