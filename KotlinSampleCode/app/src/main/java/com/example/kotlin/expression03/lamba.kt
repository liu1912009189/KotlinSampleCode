package com.example.kotlin.expression03

/**
 * Created by liule on 2020/7/29.
 *----2020/7/29-------liule----xxxxxxxxx--
 *lamba表达式实际上是一个匿名函数，可以赋值给一个变量，而java中lamba表达式本质上式一个sam(single abstract method)
 *
 */
fun main(){
    var sd = {

    }

    //在java中 Runnable r = ()->{}如果一个参数都没有，仍然要写()->而kotlin 中可以不写
    val func  = Int.Companion.MAX_VALUE
    val func2 = {p:Int -> println(p)}
    //lamba 表达式类型为(Int)->Unit,lamba表达式最后一行的返回值即为整个表达式的返回值，表达式中的参数或者声明的参数就为lamba表达式参数的类型
    val f1:(Int)->Unit = {p-> println(p)}
    //等价写法一 Function1<Int,Unit>
    val f2:Function1<Int,Unit> = {p-> println(p)}
    //等价写法二
    val f3 ={p:Int -> println(p)}
    //等价写法三 如果只有一个参数，参数可以用it
    val f4:(Int)->Unit ={ println(it)}


    var s = {
        println("jj")
        "hello"//最后一行作为返回值
    }
    println(s())

    var run = {}
    Runnable({}).run()
    test(8)//抛出异常,但 kotlin中不会提示，但不代表开发者不需要处理
}

//定义一个函数当满足参数为 0 抛出异常
 fun test(i:Int){
     if(i==0){
         throw Exception("i can not be zero")
     }
 }



