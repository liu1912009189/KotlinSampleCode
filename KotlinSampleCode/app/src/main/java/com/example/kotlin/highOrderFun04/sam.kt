package com.example.kotlin.highOrderFun04

import com.example.kotlin.highOrderFun04.EventManger.EventLister
import com.example.kotlin.highOrderFun04.StateManager.StateChangedListener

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
val runnable = Runnable {
   println("hello")
}



fun Run(block: () -> Unit): Runnable = object : Runnable {
    override fun run() {
        block()
    }
}

fun main() {
    runnable.run()
    val o = EventManger.EventLister {
        println()
    }
    s
//    val runnable2 = Runnable { println("Hello") }
    val runnable2 = Run { println("Hello") }
    runnable2.run()

    val even = { e: Int ->
        println("hello")
    }

    val eventManger = EventManger()
    //错误写法一,这种写法会在
//    eventManger.addEventListener(even)
//    eventManger.removeEventListner(even)
    //正确写法
    eventManger.addEventListener(EventManger.EventLister {
        println()
    })
    eventManger.removeEventListner(EventManger.EventLister {
        println()
    })
    println("count:${eventManger.count}")

    //kotlin中，只能使用java接口 ，java方法，kotin1.3开始gradle中添加编译器参数也支持kotlin方法，java接口

   val s: StateManager = StateManager()
    s.addEventListener(o)

    //java接口 java方法
    val eventLister = EventLister { s: Int -> }
//        eventManger.s(()->{});//lamba 表达式必须是接口，不能是抽象方法
    eventManger.addEventListener(eventLister)
    //java接口 kotlin方法
    val stateManager = StateManager()
    stateManager.addEventListener(eventLister)
    //kotlin接口 java方法
    val listener = StateChangedListener { l: Int -> }
    eventManger.addStateListener(listener)
    //kotlin接口 kotlin方法
    stateManager.addChangeListener(listener)

}

