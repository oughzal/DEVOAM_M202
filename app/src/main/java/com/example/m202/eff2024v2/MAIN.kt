package com.example.m202.eff2024v2

fun main() {
    // Q a
    val lstBalade = mutableListOf<Balade>()
    val scene = Scene("Scene 1")
    scene.genres.add(Genre.MAROCCAIN)
    scene.genres.add(Genre.RAP)
    val balade = Balade("123","Balade 1",20)
    balade.scenes.add(scene)
    //Q b
    if(lstBalade.isNotEmpty()){
        var m =0
        for(i in lstBalade.indices){
            if(lstBalade[i].nbPlaces < lstBalade[m].nbPlaces){
                m = i
            }
        }
        println("desription : ${lstBalade[m].description}")
        println("desription : ${lstBalade.minBy { it.nbPlaces }.description}")
    }

    //Q C
    var lstMoin500 = mutableListOf<Balade>()
    for(b in lstBalade){
        if (b.nbPlaces <=500) lstMoin500.add(b)
    }
    lstBalade.forEach {
        if (it.nbPlaces <=500) lstMoin500.add(it)
    }
    lstMoin500 = lstBalade.filter { it.nbPlaces<=500 }.toMutableList()


    lstBalade.forEachIndexed { i,e->

    }
}