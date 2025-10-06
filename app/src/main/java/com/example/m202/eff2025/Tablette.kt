package com.example.m202.eff2025

data class Tablette(var id:Int,var marque : String,var model : String,var prix : Float,var quantity : Int)
class BureauVente(var nom:String,var addres : String){
    val lstTablettes = mutableListOf<Tablette>()
    fun ajouterTablette(tablette: Tablette){
        if(lstTablettes.find{it.id == tablette.id} == null) lstTablettes.add(tablette)
    }
    fun rechercherTablette(id:Int): Tablette? {
        return lstTablettes.find{it.id == id}
    }
    fun supprimerTablette(id:Int){
        lstTablettes.removeIf { it.id==id }
    }
}