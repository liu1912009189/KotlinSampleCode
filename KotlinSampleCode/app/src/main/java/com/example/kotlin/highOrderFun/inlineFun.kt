package com.example.kotlin.highOrderFun

import com.example.kotlin.expression.Student
import java.io.File

/**
 * Created by liule on 2020/8/4.
 *----2020/8/4-------liule----xxxxxxxxx--
 *
 *内联函数，在编译时直接替代调用处的代码
 * 使用场景：当函数执行的代码较少时，调用函数的性能开销可能，通常推荐高阶函数和内联函数相搭配
 * 使用限制：1.public /protectd的内联方法只能访问对应类的public 成员
 *         2.内联函数的参数不能被存储，如将lamba表达式赋值给一个变量保存在传入，这种方式不会被内联，还是会使用创建函数对象的方式调用
 *         3.内联函数的参数只能传递给其他内联函数作为参数，不能传递给普通方法除非用noline标记
 *
 */
fun main() {
    var array = arrayListOf<Int>(1, 2, 3)
    //此处有两个内联:1.cost代码替换成函数体，2.lamba表达式替换成内联参数

    val fu = {
        for (e in array) {
            println(e)
        }
    }
//
//    cost{
//        for (e in array) {
//            println(e)
//        }
//    }

    cost {
        fu()//此处lamda表达式无法替代内联参数
    }
    //local return :返回lamba表达式
    println("----this local return start-----")
    cost { return@cost }
    println("local return end")

    println("-----this is non-local return start----")
    //如果不是内联函数，此处式不允许直接使用return,non-local return 需配合内联函数使用
//    cost { return }
    println("non-local return end ,but not reach")
    //内联属性
    val stu = Stu(5)
    stu.inlins = 6


    val a:Stu.()->Unit =::test

    //几个有用的高阶函数
    //类型一：返回block的返回值
    stu.let(::println)
    val run = stu.run(a)
    //类型二：返回receiver(block中可以修改)
    val also = stu.also {
        it.pocket = 8
    }
    stu.apply(::test)
    //类型三，文件资源流的关闭
    File("build.gradle").inputStream().reader().buffered()
        .use{
           println( it.readLines())
        }

}
//(Stu)->Unit
fun test(stu:Stu):Unit{
}

//crossinline禁止参数内联non-local return ，noinline是禁止所有内联使用这样inline关键字失去联用途
inline fun run(crossinline block: () -> Unit): Runnable {
    return object : Runnable {
        override fun run() {
            block()//此处lamba表达式和r不在同一个上下文环境执行，不能使用non-local return ，原因式此处返回的式run方法，易造成误解，
            //如果有此类场景，只需要禁止non-local return即可

        }
    }
}

class Stu(pocket: Int) {
    var pocket: Int = pocket
        get() {
            return field
        }

    inline fun normal(b: () -> Unit) {
        b()
    }

    inline fun inlineFun(block: () -> Unit) {
        pocket = 3
        normal(block)
    }

    override fun toString(): String {
        return "Stu() -> pocket $pocket"
    }


}

//内联属性,操作inlins，就相当于直接操作pocket,必须没有backing filed的属性才能这样操作
var Stu.inlins: Int
    inline get() {
        return pocket
    }
    inline set(value) {
        pocket = value
    }

