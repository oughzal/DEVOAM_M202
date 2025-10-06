package com.example.m202.exercices

class Livre(titre: String) {
    companion object{
        var cmpt = 0
    }
    //attribut
    var titre : String = ""
        get()= field
        set(value) {field = value}
    var auteur : String = ""
    var prix : Float = 0f
        get() = field
        set(value) {
            if(value>=0) field =value
        }
    var annee : Int = 0
    init {
        cmpt +=1
        this.titre = titre
    }
    // constructeurs

    constructor(titre :String,auteur:String):this(titre){

        this.auteur =auteur
        prix = 0f
        annee = 0
    }
    constructor(livre: Livre):this(livre.titre){
        this.auteur = livre.auteur
        this.prix = livre.prix
        this.annee = livre.annee
    }

    override fun toString(): String {
        return /*super.toString()+*/"titre :$titre\nauteur:$auteur\nprix:$prix\nannée:${annee}"
    }
    fun afficher(){
        println("titre :$titre\nauteur:$auteur\nprix:$prix\nannée:${annee}")
    }
    fun compter(){
        println("nombre d'instance :$cmpt")
    }
    fun type():Int{
        return when{
            prix<100 -> 1
            prix <=500 -> 2
            else -> 3
        }
    }
}

fun main() {
    val livre1 = Livre("programmer en Kitlin")
    val livre2 = Livre(livre1)
    livre1.prix = 5f // setter
    println(livre1.prix) //getter
     livre1.prix = 55f // setter value= -5
    println(livre1.prix) //getter
    println(livre1)

}