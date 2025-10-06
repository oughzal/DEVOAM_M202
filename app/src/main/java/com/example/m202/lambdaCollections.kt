package com.example.m202

fun main() {
    val l : MutableList<Int> = mutableListOf(1,2,3,4,5,6)
    l.forEach {
        println(it)
    }
    val l2 = l.map{it*it}
    val l3 = l.filter { it%2==0 }
    val l4 = l.fold(0) { s:Int,e:Int -> e+s }

}