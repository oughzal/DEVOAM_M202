package com.example.m202.eff2024v2

class Balade(var code:String,var description:String,var nbPlaces:Int) {
    val scenes  = mutableListOf<Scene>()
    fun getNbr():Int{
        return  scenes.size
    }
    fun ajouterScene(scene: Scene){
        if(scene.genres.size<2) throw Exception("Erreur : moins de 2 genres")
        if(!(scene in scenes)) scenes.add(scene)
        if(scenes.find{it==scene} == null) scenes.add(scene)
    }
    fun afficherBalade(){
        println("Description : $description")
        println("Les balades :")
        scenes.forEach {
            println(it.nom)
            it.genres.forEach {
                println(it)
            }
        }
    }
}