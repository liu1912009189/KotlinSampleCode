package com.example.kotlin.classAndInterface02

import com.example.kotlin.bean.Data
import java.io.File

/**
 * Created by liule on 2020/7/28.
 *----2020/7/28-------liule----xxxxxxxxx--
 *
 *kotlin 中增加了空安全设计
 */
fun main(){
    //nonString 类型为String
    var nonString:String?= "hello"
    //不可置为空,如果为String?则可以
    //?.安全访问 !!强转为不可空类型，这是编译器不会判断是否为空，需要开发者手动判断,不推荐
//    println(nonString! !.length )
    //如果nonString== null length =0,如果nonString !=null length = nonString?.length此时length为Int？
    //在后面加?:运算符可以让length为Int
    var length = nonString?.length?:0
    var num:Int? = 0
    //Int 可以赋值给 Int?，根据里氏替换法则：任何父类可以出现的地方，都可以用子类来替换
    num = length//Int 是Int?子类

    val data:Data = Data()
    //String!是title在java平台类型,表示不知道是可空还是不可空，需要开发者自己控制。
    val title = data.title//kotlin 中定义的属性，在java中创建时，可以直接使用getXX/setXX方法，同时在java的数据bean，定了getXX方法就可以访问，定义setXX方法就可以赋值
   println(title?.length)
    //智能类型转换j
    var p :Person7?= Person7(18)
    if(p is Person7){
        println(p.age)//等价于（p as Person6).gentle
        //安全转换
        println((p as? Person2)?.age)
    }
    //智能类型转换，需要注意，如果s是全局性属性，则不能智能类型转换，因为存在多线程的情况
    if(title!= null){
        println(title.length)
    }


    var file = File("abc")
    val files = file.listFiles()
    println(files.size)//ide知道可能为空，所以ide只是会提示，但编译器不知道所以可以正常编译，运行可能会报错因为file.listFiles()调用的是java平台的代码返回的是平台类型
//    testS() //kotlin 中没有受检异常，编译器不知道，但不代表开发者不需要处理
//    var s:String? = ""
    fun tst(){
        if(s!= null){
//            println(s.length)
        }
    }
}

var s:String? = ""

/**
 * throw
 */
fun testS() {
    throw Exception("Jj")
}