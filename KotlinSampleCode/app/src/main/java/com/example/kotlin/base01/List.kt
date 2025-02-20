                                                                           package com.example.kotlin.base01

/**
 * Created by liule on 2020/7/24.
 *----2020/7/24-------liule----xxxxxxxxx--
 *
 *
 */
//类型别名
typealias A = Int
var s : A  = 4


fun main(args: Array<String>) {
    //list set map 是不可变集合 mutable+list(set,map)可变集合有add  remove方法
    val list = listOf<Int>()
    val toMutableList = list.toMutableList()

    println(toMutableList.joinToString())
    toMutableList += 1

    //map key to value  所有的键值对中key都是String 类型
    var map = mutableMapOf("hello" to 1, "kotlin" to 2)
    map = mapOf<String,Int>().toMutableMap()

    val set = setOf<Int>().toMutableSet()
    set += 1
    map["hello"]     = 1
    map -= "hello"
    //list
    val stringList = ArrayList<String>()
    stringList += "hello"
    //遍历方式一：增强for => 升级版lamba表达式
    println("------增强for----------")
    for (ele in stringList) {
        println(ele)
    }
    println("-------升级版lamba表达式---------")
    stringList.forEach { ele ->
        println(ele)
    }
    stringList.filter { it == "d" }.map { }.forEach { }
    println("-------使用索引的方式1---------")
    //使用索引的方式
    for (i in 0 until stringList.size) {
        println(stringList[i])
    }
    println("-------使用索引的方式2---------")
    for (i in stringList.indices) {
        println(stringList[i])
    }
    //包含关系 !in：表示不包含
    if ("d" in stringList) {
        println("d is in stringList")
    }
    //pair 创建的两种方式
    val pair = "hello" to "kotlin"
    val pair2 = Pair("hello", "kotlin")
    var first = pair.first
    var second = pair.second
    var (x, y) = pair //这种方式叫解构
    println("$x,$y")
    //triple 创建的方式
    val triple = Triple("x", 4, 3.0)
    val first2 = triple.first
    val second2 = triple.second
    val three = triple.third
    val (x2, y3, z) = triple
    println("$x2,$y3,$z")


}