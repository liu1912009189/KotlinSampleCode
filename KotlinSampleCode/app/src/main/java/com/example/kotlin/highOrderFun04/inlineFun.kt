package com.example.kotlin.highOrderFun04

import com.example.kotlin.classAndInterface02.Person1
import java.io.File
import java.lang.reflect.TypeVariable
import kotlin.contracts.InvocationKind
import kotlin.contracts.contract

/**
 * Created by liule on 2020/8/4.
 *----2020/8/4-------liule----xxxxxxxxx--
 *
 *内联函数，在编译时直接替代调用处的代码
 * 使用场景：当函数执行的代码较少时，调用函数的性能开销可能函数本身要大，通常推荐高阶函数和内联函数相搭配
 * 使用限制：1.public /protectd的内联方法只能访问对应类的public 成员 {@link Stu.InlineFun}
 *         2.内联函数的参数不能被存储，如将lamba表达式赋值给一个变量保存在传入，(保存后调用时机未知，容易造成逻辑混乱，编译器无法内联，会报错提示)，除非用noinline修饰，如run方法
 *         3.内联函数的参数只能传递给其他内联函数作为参数，不能传递给普通方法除非用noline标记{@link Stu.noInline}
 *
 */
fun main() {
    var array = arrayListOf<Int>(1, 2, 3)
//    //此处有两个内联:1.cost代码替换成函数体，2.lamba表达式替换成内联参数
//
    val fu = {
        for (e in array) {
            println(e)
        }
    }

    cost{
        // local return
        println("----this is cost start-----")
        array.forEach {
//            if(it == 2)return@forEach //local return 退出forEach的 lamda 此处相当于continue
//            if(it == 2) return@cost //local return 退出 cost 的 lamda方法体 此处相当于break（但不等价）
            if(it == 2) return@cost //  local return 退出 此处相当于break（但不等价）
//            if(it == 2)return //non local return 不允许使用在非内联函数 lamba参数中
            println(it)
        }
        println("----this is cost end-----")
    }

//    cost{
//        for (e in array) {
//            if(e == 2) break
//            println(e)
//        }
//    }

//    cost {
//        println("----this is cost start-----")
//        fu()//内联是将方法将此处代码直接替换成 cost方法体，且将 lamda参数内容替换成此处内容 fu()不会继续替换会保留
//        println("----this is cost end-----")
//    }
    //local return :返回lamba表达式
    println("----this local return start-----")
    cost { return@cost} //此处就是局部return ，
    println("local return end")

//    println("-----this is non-local return start----")
    //如果不是内联函数，此处式不允许直接使用return,non-local return 需配合内联函数使用
//    cost { return } //此处是non-local return
//    println("non-local return end ,but not reach")
//    //内联属性
    val stu = Stu(5)
    stu.inlins = 6
    stu.normal(){
        stu.pocket = 7
    }

//
//    //几个有用的高阶函数
//    //类型一：返回block的返回值
    stu.let{
        it.inlins = 6
        println(it)//let：将receiver作为参数传递进来，访问使用it
    }
    val run = stu.run {
        this.pocket// run :将receiver 通过接受者的方式进行传递,相当于在 Stu 内部可以通过 this访问通过它得成员
    }
    stu.Ts{
      it.pocket = 7
    }
    //类型二：返回receiver(block中可以修改)
    val also = stu.also {
        it.pocket = 8
    }
    stu.apply({
        this.pocket = 9
    })

    //类型三，文件资源流的关闭
    File("build.gradle.kts").inputStream().reader().buffered()
        .use{
           println( it.readLines())
        }

   var runnable = run{ println("hhhhhhh")
       println("hhhhhhh")
   }
    runnable.run()

    inlineFunction{
        println("内联执行中")
    }
    println("结束了")
}
//内联函数 也只是一个语法糖，编译器会自动优化，编译后和普通函数一样，只是编译器会优化，编译后，会直接替换掉调用处代码，
//而 lamba中的 return 才需要区分是局部返回和非局部返回，局部返回只会退出 lamba表达式，非局部返回会退出调用内联函数的外层函数（不允许使用在非内联函数的 lamda中)）
inline fun inlineFunction(block: () -> Unit) {
    println("执行内联函数")
    block()  // 调用传入的 Lambda
    return // 返回函数体 并不会导致外部main 函数结束，会继续执行
    println("内联结束")//不会执行
}


public inline fun <T,R> T.Ts(block: Function1<T,R>): T {
    block(this)
    return this

}


//crossinline禁止lamba参数block内联non-local return run方法还是会内联 ，noinline是禁止所有内联使用这样inline关键字失去联用途
inline fun run( crossinline block: () -> Unit): Runnable {
    ///var s = block//
    return object : Runnable {
        override fun run() {
            block()//此处lamba表达式和r不在同一个上下文环境执行，不能使用non-local return ，原因:假如可以使用 non-local return
            //那么 run 方法执行外就返回了一个匿名对象，然后继续main函数下面执行，假如此时 Runnable.run()执行如上代码，此方法并不是阻塞的，会继续
            //执行，而 lamda表达式中的 return 会直接结束 Runnable.run(),最后回到 main方法继续执行，但此时 main方法执行结束，导致逻辑混乱
            //如果有此类场景，只需要禁止non-local return即可

        }
    }
}

open class Stu(pocket: Int) {
     var pocket: Int = pocket
        get() {// getter 可见性需要和属性一致
            return field
        }
         set(value) {// setter 可见性不大于属性可见性
            field = value
        }

    inline fun normal(b: () -> Unit) {
        b()
    }

    fun noInline(block: () -> Unit){
        block()
    }

    fun test() {

    }
  protected  inline fun inlineFun(block: () -> Unit) {
        pocket = 3
        normal(block)
//        noInline(block) //除非 block 用noinline 修饰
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

var s = 4
get() {return 333}
