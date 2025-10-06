package com.example.m202.eff2024v2

data class Scene(var nom : String) {
    val genres : MutableList<Genre> = mutableListOf<Genre>()
    override fun toString(): String {
        return "nom :$nom\nGenre:$genres"
    }

    override fun equals(other: Any?): Boolean {
        if(other==null || !(other is Scene)) return  false
        return this.nom == other.nom
    }
}