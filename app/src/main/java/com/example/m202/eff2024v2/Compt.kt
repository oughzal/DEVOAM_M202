package com.example.m202.eff2024v2

class Compte(var num : Int,var type:String,var CIN:String) {
    var sold : Float = 0f
    fun getTypeClient():Char{
        return definirCategorie(sold)
    }
    fun retirer(m: Float){
        if(sold<m) throw Exception("Solde insuffisant")
        sold -= m
    }
    fun deposer(m: Float){
        if(m>0) sold+=m
    }
}

fun main() {
    val compte = Compte(123,"courrant","V123456")
    compte.deposer(500f)
    val lstComptes = mutableListOf<Compte>()
    lstComptes.add(compte)
}