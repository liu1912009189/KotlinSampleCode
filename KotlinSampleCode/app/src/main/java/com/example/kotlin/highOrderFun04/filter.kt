package com.example.kotlin.highOrderFun04

/**
 * Created by liule on 2020/8/4.
 *----2020/8/4-------liule----xxxxxxxxx--
 *背景：在foreach 这样的高阶函数中不能用continue 和 break等函数，但可以通过变换的方式解决
 *常见的变换有filter,map,flatmap,zip
 * 常见的聚合操作有：fold,reduce,sum
 */
fun main() {
    //filter变换，将满足条件的元素到一个新的集合
    var array = intArrayOf(1, 2, 3)
    val filter = array.filter { it % 2 == 1 }
    val st = listOf("x", "y", "z", "w", "hh", "f", "d", "d", "fd", "d", "d", "s")
    println(filter.joinToString())
    println("--------饿汉式写法-----------")//不管最后是否有聚合操作都会执行
    array.filter {
        println("filter:$it")
        it % 2 == 1
    }
        .map {
            println("map:$it")
            it * 2 + 1
        }
        .flatMap {
            println("flatmap:$it")
            0 until it
        }
        .zip(st) { x: Int, y: String ->
            println("x1:$x,x2:$y")
            x.toString() + y
        }
        .let { println(it) }
    println("--------懒汉式写法-----------")//懒汉式的流程和rxjava基本差不多，
    // 即必须要有最后的聚合操作否则前面的都不执行，rxjava必须要有相关的订阅操作否则也不执行

    val r = array.asSequence()
        .filter {
            println("filter:$it")
            it % 2 == 1
        }
        .map {
            println("map:$it")
            it * 2 + 1
        }
        .flatMap {
            println("flatmap:$it")
            (0 until it).asSequence()
        }
        .zip(st.asSequence()) { x: Int, y: String ->
            println("x:$x,y:$y")
            x.toString() + y
        }
//        .forEach {
//            println(it)
//        }
            .reduce { acc, s ->
            println("acc:$acc,s:$s")
            acc + s
        }
//            .fold(String()) { acc, s ->
//                println("acc:$acc,s:$s")
//                acc + s
//            }

//    println(r.toString())
     var iterator = (Iterable<Any>::iterator)(1 .. 8)//函数引用，参数是receiver
    println(iterator.asSequence().joinToString())
   var s = (1..4 ).iterator().asSequence().sum()
    println(s)


}