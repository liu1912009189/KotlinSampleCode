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
//此处和类的构造同名工厂异曲同工，只是编译器会自动帮我们实现并返回一个匿名内部类
val runnable = Runnable {
   println("hello")
}



  fun Run( block: () -> Unit): Runnable = object : Runnable {
    override fun run() {
        block()
    }
}

fun main() {
//    val runnable2 = Runnable { println("Hello") }
    val runnable2 = Run { println("Hello") }
    runnable2.run()

    val even = { e: Int ->
        println("hello")
    }

    val eventManger = EventManger()
    //错误写法一,lamba 是匿名函数，add 的参数 和 remove的参数 不能是同一个
    eventManger.addEventListener(even)
    eventManger.removeEventListner(even)
    //错误写法二 这里是采用简化的匿名内部类方式，但生成的匿名内部类不是同一个
    eventManger.addEventListener(EventManger.EventLister {
        println()
    })
    eventManger.removeEventListner(EventManger.EventLister {
        println()
    })
    println("count:${eventManger.count}")
    //正确写法
    eventManger.clear()
    var  evenlistener= EventManger.EventLister {
        println()
    }
    //正确写法二
//    var  evenlistener3= object :EventManger.EventLister {
//        override fun onEvent(e: Int) {
//            println()
//        }
//    }
    eventManger.addEventListener(evenlistener)
    eventManger.removeEventListner(evenlistener)
    println("count:${eventManger.count}")

    val o = EventManger.EventLister {
        println(it)
    }
   val s: StateManager = StateManager()
    s.addEventListener(o)

    /******kotlin中的使用，对应的 java使用在 TestActivity中**********/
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

