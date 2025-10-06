package com.example.m202

fun main() {
    val L1 : List<Int> = listOf(1,2,3,4)
    val L2 : MutableList<Int> = mutableListOf(1,2,3,4)
    println(L2.count())
    print(L1[1])
    L2[2] = 4
    for(e in L1){
        println(e)
    }
    L1.forEach { println(it) }
}