package com.example.kotlin.base01.eg

/**
 * Created by liule on 2020/7/24.
 *----2020/7/24-------liule----xxxxxxxxx--
 *
 *
 */
fun main() {
    showTip()
    val input = readLine()
    try {
        val (x, y, z) = getInputParameter(input)
        val selectFun = selectFun(y)
        printResult(x, selectFun, z)
    } catch (e: Exception) {
        println("invalid args")
    }
}

fun printResult(a: Int, p: ((Int, Int) -> Int)?, b: Int) {
    println("output :" + (p?.invoke(a, b)))
}

fun getInputParameter(input: String?): Triple<Int, String, Int> {
    val split = input?.split(" ")
    return Triple(split!![0].toInt(), split!![1], split!![2].toInt())//!!表示编译器不再判断是否为空，由开发者自己判断
}

fun showTip() {
    println(
        """
            please input your num like this:
             3 * 4 ，now start your performance!
            """.trimIndent()
    )
}

fun selectFun(operate: String): ((Int, Int) -> Int)? {
    var op: ((Int, Int) -> Int)? = null
    if (operate == "+") {
        op = ::operaterPlus
    } else if (operate == "-") {
        op = ::operaterReduce
    } else if (operate == "*") {
        op = ::operateMutiply
    } else if (operate == "/") {
        op = ::operateDivide
    }
    return op
}

//加
fun operaterPlus(a: Int, b: Int): Int {
    return a + b
}

//减
fun operaterReduce(a: Int, b: Int): Int {
    return a - b
}

//乘
fun operateMutiply(a: Int, b: Int): Int {
    return a * b
}

//除
fun operateDivide(a: Int, b: Int): Int {
    return a / b
}