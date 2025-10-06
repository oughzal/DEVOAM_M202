package com.example.m202

fun main() {
    val lambda1 : (Int,Int)->Int = {a,b ->a+b}
    val lamb2 = {a:Int,b:Int -> a*b}
    val lmb3 : (Int)->Int = {a:Int -> 2*a}
    val lmb4 : (Int)->Int = { 2*it} // it : le paramètre de la function lambda
    println(lambda1(2,8))
    println(HO(2,{it*8}))
    println(HO(2){it*8}) // trailing

}
fun HO(a:Int , fn : (Int)->Int):Int{
   return fn(a)
}