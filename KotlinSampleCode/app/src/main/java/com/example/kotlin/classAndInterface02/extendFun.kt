package com.example.kotlin.classAndInterface02

import com.example.kotlin.bean.Data
import kotlin.text.Typography.times

/**
 * Created by liule on 2020/7/27.
 *----2020/7/27-------liule----xxxxxxxxx--
 *
 *扩展方法的定义 fun 类型.方法名(参数)：返回值{}
 */
//扩展方法一：类型 （String,Int,Char）->String
fun String.padding(count: Int, char: Char = '*'): String {
    val padding = (1..count).joinToString("") { char.toString() }
    return "$padding${this}$padding"
}

//扩展方法二：类型 Sting::times （String,Int）->String,但是如果是"字符串"::times的类型是(Int)->String,绑定了receiver
fun String.times(count: Int): String {
    val padding = (1..count).joinToString("") { this }
    return padding
}

class Student {
    var sex: String = ""
    val age: Int? = null
}

fun Student.exmple(name: String) {

}

//扩展属性，但是扩展属性中无法拿到field字段，不能独立保存状态，必须依附于被扩展的类，也就是当我们使用扩展属性时，我们是在拿Student里的属性做操作
//在实际编译成java代码时，实质上是一个静态方法 public static  String getGentle(Student student)  只是为了方便访问内部属性
var Student.gentle: String
    get() {
        return this.sex
    }
    //     get() = gentle
    set(value) {
        sex = value
    }


//接口中的属性同样没有backing field字段,因为他需要依托实现他的子类，他不能自己初始化实例
interface Pick {
    var name: String // 接口中的属性，实质上是函数，get set函数
        get() {
            return "g"
        }
        set(value) {

        }
}

//抽象方法
abstract class AbsClss {
    var name: String? = null
        get() = field
        set(value) {
            field = value
        }
}

// class PickSub :Pick{
//     override var name: String
//         get() = TODO("Not yet implemented")
//         set(value) {}
//
//}


fun main() {
    val padding = "hello".padding(10)
    println(padding)
    val times = "*".times(10)
    println(Int::class.java)
    var s = object : Pick{

    }
    println(s.name)
    s.name = "ss"
    println(s.name)


}