package com.example.m202

fun main() {
    var n : Int = 6
    var x : Float = 7f
    var z : Double = n.toDouble() + x
    println(z)
    print("donner s : ")
    var s = readln().toInt()
    var b : Boolean = 1 < 2
    var c : Boolean = if(b){ true} else {false}
    var ecrire : (Any?)-> Unit = ::println

    ecrire("Test")

}