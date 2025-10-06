package com.example.m202.clases




open class A(var a:Int,var b:Int):Any(){
    open var d:Int = 0
    open fun M1(){println("From class A")}
    override fun toString(): String {
        return "class A"
    }
}

open class B(a:Int,b:Int,var c:Int) : A(a,b){
     override var d:Int =0
        get() = field
        set(value) {field=value}
    override fun M1(){println("From class A")}
    fun M2(){}
    override fun toString(): String {
        return super.toString() + "\n class B"
    }

}

class C(a:Int,b:Int,c:Int) :B(a,b,c)

fun main() {
    var X : A = B(1,2,3)
    var Y : A? = X as? A
    println(X is A)
    println(X is B)
    println(X is C)
    println(X is Any)

}
fun Fn(x:A){
    x.toString()
}

abstract class AB{
    abstract fun M1()
    abstract fun M2()
    open fun M3(){
        println("Hello M3")
    }
}
class D:AB() {
    override fun M1() {
        TODO("Not yet implemented")
    }

    override fun M2() {
        TODO("Not yet implemented")
    }


}