package com.example.kotlin.expression03

import com.example.kotlin.base01.foo

/**
 * Created by liule on 2020/7/29.
 *----2020/7/29-------liule----xxxxxxxxx--
 *
 *
 */
class Complex(val real:Int,val virtual:Int){
    override fun toString(): String = "${real},${virtual}i"
}

//operator 扩展运算符+
operator fun Complex.plus(c:Complex):Complex{
    return Complex(this.real+c.real,this.virtual+c.virtual)
}

operator fun Complex.plus(c:Int):Complex{
    return Complex(this.real + c,this.virtual)
}

operator fun Complex.minus(c:Int):Complex{
    return Complex(this.real - c,this.virtual)
}



fun main(){
    val a = 2
    val b = 3
    a == b // 等价于a.equals(b) 运算符
    a + b //a. plus(b)
    a - b //a.minus(b)
    a * b //a.times(b)
    a / b //a.div(b)
    a % b //a.rem(b)

    //in 等价于 contains
    var array:IntArray = intArrayOf(1,2,3)
    2 in array//等价于array .contains(2)
    var list:ArrayList<Int> = arrayListOf(1,2,3)
    2 in list//等价于array.contains(2)

    //[] 等价于get/set
    var c = array[0]
    array[0] = 1

    //> 等价于compareTo
    2 < 3//2.compareTo(3) < 0
    var f:(Int)->Unit = ::foo
    f (2)//等价于f.invoke(2)
    var func = fun (){//匿名函数，函数本来就是一种类型，匿名函数可以直接赋值给一个变量
        println()
    }
    func()
    //自定义运算符
    var c1 = Complex(3,3)
    var c2 = Complex(2,2)
    println(c1+c2)
    println(c1 - 2)
    println(c1 + 2)


}

