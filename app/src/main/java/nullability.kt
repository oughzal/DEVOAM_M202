fun main() {
    var n: Int? = 0
    var m: Int? = 0
    var x: Int = 1
    n?.let {
        x = n + 2
    }
    x = n ?: 0 //Elvis operator
    if(n != null){
        x = n
    }else{
        x = 0
    }
    println(x)
}