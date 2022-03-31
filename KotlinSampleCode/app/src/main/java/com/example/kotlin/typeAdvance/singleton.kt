package com.example.kotlin.typeAdvance

import android.app.Person
import com.example.kotlin.expression.Student

/**
 * Created by liule on 2020/11/18.
 *----2020/11/18-------liule----xxxxxxxxx--
 *
 *单例的写法 :object
 * object说明：
 * 1.不能定义构造器
 * 2.不能被继承，但可以继承别的接口和父类
 * 3.不能在object内定义伴生对象（因为类型无法区分）
 * 4.不能被inner修饰
 */
//object + 类型 就可以创建单例（饿汉式，后面会讲其他创建单例的方式），类名既是类型名，也是对象实例
 object Singleton {
   @JvmStatic var x:Int = 2//kotlin中没有static关键字，如果java中想直接通过类名的方式访问，需要用到@jvmStatic注解
    fun y(){} //@jvmStatic 会让jvm提供成员的访问方式变成静态访问方式
   @JvmField val z = 5 //@jvmFiled 会直接让成员变成public static，java中可直接类名访问
    val p = "j"

    object InnerSingleton{
        val x = ""
    }

}
//说明：1. @JvmStatic 不能注解在普通类class 的成员上，因为普通类必须要实例化，如果@JvmStatic注解在普通类上可行则java中可以直接
//Config.getX()这时候并没有创建对象，x没有值，显然不允许
//2. @jvmField 注解在非object成员上,则是让jvm将kotlin编译成字节码时，将成员变成pulic（无getter/setter）

 class Config{
    var z = 5
   @JvmField var x = 2
    //普通类可以通过伴生对象（首先是一个对象实例，
    // 其次对象实例类名和外部类相同）来添加静态成员，只是使用方式上保持一致(对于java而言，kotlin没有静态成员的概念)
   companion object :Person9(){
       @JvmStatic fun y(){}
       @JvmStatic var p = "j"
        var q = 1
    }
     inner class Inner{}//kotlin中的类默认都是静态类，可以通过外部类.Inner()来访问创建，inner则将累修饰为内部类
                        //访问时必须通过对象的方式（java中无法直接访问内部类）
}

fun test( p :Person9){

}

//匿名内部类(如果是接口类，还有lamba表达式的写法)
val r = object :Runnable{
    override fun run() {

    }

}

fun main() {
    class A//本地类

    Singleton.x
    Singleton.y()
    Config.y()//本质上是调用Config.companion.y()
    test(Config)
    Config().Inner()
}