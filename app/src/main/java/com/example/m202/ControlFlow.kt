package com.example.m202

fun main() {
    var j = 1
    when (j){
        1 -> println("Lundi")
        2 -> println("Mardi")
        3 -> println("Lundi")
        4 -> println("Lundi")
        5 -> println("Lundi")
        else -> println("Erreur")
    }
    when{
        j==0 -> print("")
        j>0 && j<5 -> print("")
        5 < 8 -> print("")
        else -> print("")
    }
}