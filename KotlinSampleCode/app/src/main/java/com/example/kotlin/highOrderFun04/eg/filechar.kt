package com.example.kotlin.highOrderFun04.eg

import java.io.File

/**
 * Created by liule on 2020/11/13.
 *----2020/11/13-------liule----xxxxxxxxx--
 *
 *目标随便统计一个文件，除空白符意外所有的字符出现的次数，要求按照以下格式输出
 * （p,10）,(l,12)..
 *
 * 快捷建：以选中文本为目标进行寻找定位并选中,同时进行修改: (选中内容后alt+j)
 */
fun main() {
    //读取所有内容
    //版本一：我的版本
    val hashMap = HashMap<Char, Int>()
    val text = File("test.html").reader().buffered().readLines()
    val c = text.filter {
        it != ""
    }.flatMap { it: String ->
        it.asSequence()
    }.filter {
        it != ' '
    }.forEach {
        if (it in hashMap) {
            val old = hashMap[it] ?: 0
            hashMap[it] = old + 1
        } else hashMap[it] = 1
    }
    println("hashmap 大小为：${hashMap.size}")
    hashMap.forEach {
        print("(${it.key},${it.value}),")
    }
    println()
    //版本二，正确的版本
    File("test.html").readText().toCharArray()//1.读取整个文本
        .filterNot { it.isWhitespace() }//2.过滤空白字符
        .groupBy {
            it
        }//3.分组好计数
        .map {
            "(${it.key},${it.value.size})"
        }
        .let {
            println(it.joinToString())
        }
}