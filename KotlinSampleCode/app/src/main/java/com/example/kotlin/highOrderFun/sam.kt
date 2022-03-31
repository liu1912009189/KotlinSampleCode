package com.example.kotlin.highOrderFun

import com.example.kotlin.EventManger
import com.example.kotlin.StateManager
import java.util.concurrent.Executor

/**
 * Created by liule on 2020/11/11.
 *----2020/11/11-------liule----xxxxxxxxx--
 *
 *
 */
//匿名内部类的传统写法
//val runnable = object :Runnable{
//    override fun run() {
//      println("hello")
//    }
//}
//匿名内部类的简化写法，编译器会自动生存如下代码，本质上还是生成了一个传统写法的匿名内部类
//val runnable = Runnable {
//   println("hello")
//}

fun Run(block: () -> Unit): Runnable = object : Runnable {
    override fun run() {
        block()
    }
}

fun main() {
    val o = EventManger.EventLister {
        println()
    }

//    val runnable2 = Runnable { println("Hello") }
    val runnable2 = Run { println("Hello") }
    runnable2.run()

    val even = { e: Int ->
        println("hello")
    }

    val eventManger = EventManger()
    //错误写法一
//    eventManger.addEventListener(even)
//    eventManger.removeEventListner(even)
    //正确写法
    eventManger.addEventListener(o)
    eventManger.removeEventListner(o)
    println("count:${eventManger.count}")

    //kotlin中，只能使用java接口 ，java方法，kotin1.3开始gradle中添加编译器参数也支持kotlin方法，java接口

   val s:StateManager = StateManager()
    s.addEventListener(o)

}

