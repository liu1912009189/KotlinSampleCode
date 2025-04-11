package com.example.kotlin.typeAdvance05

import java.io.Closeable
import java.util.concurrent.Callable

/**
 * Created by liule on 2020/11/18.
 *----2020/11/18-------liule----xxxxxxxxx--
 *
 *单例的写法 :object
 * object说明：
 * 1.无法定义构造器
 * 2.不能被继承，但可以继承别的接口和父类
 * 3.不能在object内定义伴生对象（因为类型无法区分）
 * 4.不能被inner修饰
 */
//object + 类型 就可以创建单例（饿汉式，后面会讲其他创建单例的方式），类名既是类型名，也是对象实例
 object Singleton  {
   @JvmStatic var x:Int = 2//kotlin中没有static关键字，如果java中想直接通过类名的方式访问，需要用到@jvmStatic注解
    fun y(){} //@jvmStatic 会让生成java成员的静态的get/set方法
   @JvmField val z = 5 //@jvmFiled 会直接让生成对应的java字段进行访问(public)，不生成get/set
    val p = "j"

      object InnerSingleton{
        val x = ""
    }
   fun method(){}

}
//说明：1. @JvmStatic 只能注解在object 或companion object 的成员上，让object(单利类) 或 companion object(普通类) 中过的方法变成静态的
//2. @jvmField 可以注解在普通类或单利类中，会直接让生成对应的java字段进行访问(public)，不生成get/set
// jvmStatic 和 jvmFiled 以及其他@JVM...都是kotlin 针对java jvm的标准，有编译器进行解释，让kotlin代码跨平台跑时，语意逻辑保持一致，其kotlin代码中的调用不受影响
//3. object 的属性在java 中默认是static ,class 的属性在java中默认是非静态的
// 4. kotlin 中的属性在java 中默认是私有的

  class Config{
    var z = 5

   @JvmField var x = 2
    //普通类可以通过伴生对象（首先是一个对象实例，
    // 其次对象实例类名和外部类相同）来添加静态成员，只是使用方式上保持一致(对于java而言，kotlin没有静态成员的概念)
   companion object  D :Person9(){//可以给半生对象自定义类型，在 java中访问时需要使用该类型对应的实例
       @JvmStatic fun y(){}
        @JvmStatic
        var p = "j"
        @JvmField var ss = "j"//如果伴生对象的属性名称和外部类属性名相同则会覆盖
        var q = 1

    }
    open inner class Inner{}//kotlin中的类默认都是静态类，可以通过外部类.Inner()来访问创建，inner则将累修饰为内部类
                        //访问时必须通过对象的方式（java中无法直接访问内部类）,且不可继承

//     class innerSon : Inner()
}

fun test( p :Person9){

}


//匿名内部类(如果是接口类，还有lamba表达式的写法)
var r: Runnable = object :Runnable,Closeable{
    override fun run() {

    }

    override fun close() {
        TODO("Not yet implemented")
    }

}

fun main() {
    class A//本地类

    Singleton.x
    Singleton.y()
    Singleton.z
    Singleton.InnerSingleton.x
    Config.p
    Config.y()
    Config.q
    println( Config.ss )
//    Config.x
//    println(Config.x    )
    test(Config)
    Config().Inner()
}