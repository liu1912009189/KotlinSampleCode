package com.example.kotlin

import com.example.kotlin.classAndInterface02.SimpleInterface
import kotlin.reflect.KTypeProjection
import kotlin.reflect.typeOf

/**
 * Created by liule on 7/25/24.
 *----7/25/24-------liule----xxxxxxxxx--
 *
 *
 */
@ExperimentalStdlibApi
fun main(vararg args:String){
    // 描述一个 List<String> 类型的投影
    val listStringType = typeOf<List<*>>()//这里需要解析两次，一次 List<T>,一次 String
       var s : List<*> = listOf(2)
//    val projections = listStringType.arguments.map { KTypeProjection.invariant(it.type!!) }
    println(listStringType) // 输出：[KTypeProjection(type=String)]
    listStringType.arguments.map { print(it) }
    test()


//    // 描述一个 List<out Number> 类型的投影
//    val listOutNumberType = typeOf<List<out Number>>()
//    val outProjections = listOutNumberType.arguments.map { KTypeProjection.covariant(it.type!!) }
//    println(outProjections) // 输出：[KTypeProjection(projectionKind=OUT, type=Number)]
//
//    // 描述一个 List<*> 类型的投影
//    val listStarType = typeOf<List<*>>()
//    val starProjections = listStarType.arguments.map { KTypeProjection.STAR }
//    println(starProjections) // 输出：[KTypeProjection.STAR]
}

fun  test() {
    throw RuntimeException()
}