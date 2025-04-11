package com.example.kotlin.expression03

import com.example.kotlin.classAndInterface02.Person2
import com.example.kotlin.classAndInterface02.Person7
import java.lang.Exception

/**
 * Created by liule on 2020/7/28.
 *----2020/7/28-------liule----xxxxxxxxx--
 *表达式的结果都可以直接赋值给一个变量
 *
 */

//const常量，只能定义在顶层或者object中，并且只能修饰基本类型，且需要立马赋值。等同于java中public static final
const val  a = "j"

val ss:Int
get() {
    return 3
}
// 顶层常量
const val VERSION = 1.0

class Application {
    companion object {
        // 伴生对象中的常量
        const val APP_NAME = "MyApp"
    }
}

object Config {
    // object 声明中的常量
    const val TIMEOUT = 5000
}


fun main() {
    println(a)
    //变量
    var a :Int = 5
    println("Version: $VERSION")
    println("App Name: ${Application.APP_NAME}")
    println("Timeout: ${Config.TIMEOUT}")
    //只读变量,在声明局部变量时，等价于final，全局或者成员变量则不是因为可以复写get方法
    val b:Int = 0
    //常量引用，引用是常量，内容不是，是一个运行时常量，刚开始可以不用赋值，赋值后不能修改，而const  是编译期常量，val 是运行时常量
    // 在编译时就会替换所有的引用的地方
    val p = Person7(2)
    p.age = 18;

    //分支表达式
    val c = if (p is Person2) 3 else 4//等价于 c = (p instantof person2)?3:4 三木表达式
    var c2 = p.age == 19 ?:4// elvis 适合判断是否非空
    //when表达式写法一
    when (c) {
        0 -> a = 0
        1 -> a = 1
        else -> a = 3
    }
    //when表达式写法二
    a = when (c) {
        0 -> 0
        1 -> 1
        else -> 3
    }
    //when 多类型分支
    var d: Any? = null
    d = when {
        d is Int -> 0
        d is String -> d.length
        else -> null
    }
    //when 读取用户输入并判断
    val readLine = readLine()
    d = when (readLine) {
        null -> 0
        else -> readLine.length
    }
    //try...catch 可以直接赋值给变量
    a = try {
        a / b
    } catch (e: Exception) {
        0
    }
    //中缀表达式
    val (x, y) = 2 to "3"
    println(x)

  println("hello" hello "dd" hello "d" hello 3)
}
//中缀表达式三个前提条件：1。是一个扩展函数 2。参数只有一个 3。fun前必须有infix 否则就只能用扩展函数的写法
infix fun String.hello(o: Any?) = this.let {
    this +" "+ o.toString()
}