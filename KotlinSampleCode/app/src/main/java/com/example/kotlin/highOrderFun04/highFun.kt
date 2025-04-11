package com.example.kotlin.highOrderFun04

import kotlin.jvm.internal.Ref

/**
 * Created by liule on 2020/7/30.
 *----2020/7/30-------liule----xxxxxxxxx--
 *高阶函数，就是参数为函数类型或者返回值为函数类型的函数
 *
 */
fun main() {
    //region+折叠
    //常见高阶函数一：
    var arr = intArrayOf(1, 2, 3)
    var list = mutableListOf(1, 2, 3)
    println(list.javaClass)
    var l2 = ArrayList<Int>()

    //1.当函数的最后一个参数是lamba，可以将{}提到括号外
    //2.如果lamba表达式只有一个参数，可以不用声明，用it
    //3.转移{}位置后，如果函数参数()没有其他参数，（）可以不用写
    arr.forEach { println(it) };
    list.forEach { println(it) }
    //endregion
    //


    cost {
        arr.forEach {

            println(it)
        }
    }

    cost {
        val fibonacciNext = fibonacci()
        for (i in (0..10)) {
            println(fibonacciNext())
        }
    }
}

//打印耗时函数
 inline fun cost(f: () -> Unit) {
    val start = System.currentTimeMillis()
    f()
    println("${System.currentTimeMillis() - start}ms")
}

//说明：这里的first,和second变量是局部变量，lamba表达式返回的一个函数，且引用外部变量。通过反编译字节码可知道，返回函数是一个
//函数对象Fuction0(无参数)，对外引用的局部变量通过ref类进行包裹，同时有final修饰，在创建Fuction0时会将外部的局部变量的值进行拷贝到自己的函数对象中一遍进行修改
fun fibonacci(): () -> Long {
    var first = 0L
//    println(first.hashCode())
    var second = 1L
    return {
//        println(first.hashCode())
        val next = first + second
        val current = first
        first = second
        second = next
        current

    }
}

