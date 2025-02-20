package com.example.kotlin.base01

/**
 * Created by liule on 2020/7/1.
 *----2020/7/1-------liule----xxxxxxxxx--
 * ctl + Shift + p 显示参数类型
 *
 */
fun main(args:Array<String>){
    println("hello world")
    //var 表示变量 val 表示只读变量
    var a = 2.0//默认 Double 类型自动推导
    var c:Long  = 2//必须是大写L
    var b = 3.0
    var d = 2//默认Int
    var e = 2.0
    //b =d//不允许显示或者隐式类型转换,要转换需要使用toXXX函数
    b = d.toDouble()
    var f = c + b //编译器
    println(Long.SIZE_BYTES)//打印 Long的字节数
    println("f:${f::class.java}")
    println("this is test $a")//字符串模版,如果有成员则${a.j}
    System.out.printf("this is test %.2f\n",b)
    System.out.printf("this is test %f \n",b)
    var s:String? = """
        this is my first project 
          welcom here      
    """.trimIndent()//raw 字符串 trimIndent()取掉公共空格
    s = null
    var size = s?.length
    println("size:$size")
    println("a ===b"+ (a===b) )//比较引用，都是指向常量池字符串2
    println("a==b"+(a==b))//比较内容

}