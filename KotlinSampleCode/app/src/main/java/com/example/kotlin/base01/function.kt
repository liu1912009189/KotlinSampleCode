package com.example.kotlin.base01

/**
 * Created by liule on 2020/7/24.
 *----2020/7/24-------liule----xxxxxxxxx--
 *
 *
 */
fun main(args:Array<String>){
    println(args.contentToString())
    //函数类型,也是一种类型，可以修饰变量,"::"为函数引用，后接方法名，类似于c++中指向函数的指针
    val f:()->Unit = ::foo //<==> val f = ::foo() 可以类型自动推导
    val f2:(Foo, Int, Long)->Any = Foo::bar//对应的方法的类名
    var f3: Foo.(Int, Long)->Any = Foo::bar
    var f4:Function3<Foo,Int,Long,Any> = Foo::bar

    var f5:Function1<Int,Unit> = ::fodo
    //绑定receiver形式
    val foo = Foo()

    val m :(Int,Long)->Any = foo::bar//对应的方法的实例, 这是其实就是函数，类型里不需要体现recever
    funParameter(m)
    //可变参数
    mutiParameter(intArrayOf(1, 2, 3), intArrayOf(4, 5))
    //多返回值
    val (x,y,z) = mutiReturnValue(4, 5)
    println("$x,$y,$z")
    //默认参数
    defaultParameter(6, 7)
    //具名参数
    SpecialNameParameters(b = 4L)

    val kFunction1:Foo.()->Any = Foo::test0
    //匿名函数
    val func = fun () {

    }
    func()
    foo(3)

}
//函数类型为 ()->Unit
fun foo(){

}
//函数类型为 (Int)->Unit
fun foo(a:Int) {
}
//kotlin 中和java中也一样，不通过返回值来区分类型，只要函数名和参数类型相同就认为是同一个方法
//函数类型为(Int)-> Unit
fun fodo(a:Int){
}
//函数类型有三种写法
//Foo.(Int,Long)->Any  <=> (Foo,Int,Long)->Any  <=> Function3<Foo,Int,Long,Any>
class Foo{
    fun bar(a:Int,b:Long):Any{
        return a+b
    }

    fun test0(){

    }
}
//函数作为参数传递
fun funParameter(p:(Int,Long)->Any){
    val p1 = p(2, 4)//或者p.invoke(2,4)
    println(p1)
}
//可变参数
fun mutiParameter(vararg p:IntArray){
    for( ele in p){
        println(ele.contentToString())
    }
}
//多返回值
fun mutiReturnValue(a:Int,b:Long):Triple<String,Int,Long>{
    return Triple("hello",a,b)
}
//默认参数
fun defaultParameter(a:Int,b:Long,c:Long = 0,d:Int = 1){
    println("a=$a,b=$b,c=$c")
}

//具名参数
fun SpecialNameParameter(a:Int =0,b:Long,c:Long = 0){
    println("a=$a,b=$b,c=$c")

}
//默认参数可以放左边 since 2.0，但需要配合具名参数使用
fun SpecialNameParameters(c:Long = 0,b:Long){
    println(",b=$b,c=$c")
}