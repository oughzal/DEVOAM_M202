package com.example.m202
fun doSomeThing(a:Int,b: Float):Int{
    println("function 1")
    return  0
}
fun  f():Int {
    return 0
}
fun  f(a:Int):Int {
    return 0
}
fun  f(a: Float):Int {
    return 0
}
fun  f(a: Float,b: Int):Int {
    return 0
}
fun  f(a: Int,b: Float):Int {
    return 0
}

fun  f(a: Double):String {
    return "0"
}


fun main() {
   doSomeThing(1,5f)
    var fn : (Int)->Int = ::f
    fn(6)
    val n = HoFonction(8){
        it*4
    }
    print(n)

}

fun power2(n : Int):Int{
    return n*n
}
fun HoFonction(a:Int , f : (Int)->Int):Int{
    return f(a)
}