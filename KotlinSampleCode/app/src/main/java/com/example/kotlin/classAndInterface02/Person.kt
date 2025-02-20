package com.example.kotlin.classAndInterface02

import com.example.kotlin.typeAdvance05.Person8

/**
 * Created by liule on 2020/7/25.
 *----2020/7/25-------liule----xxxxxxxxx--
 *在kotlin 中定义一个类，默认是public，且不可继承，只需要用class声明即可，如果
 *想复写，可以在类前面+open，表示该类可以被继承，但是抽象类和接口默认都可以继承.相对于java
 * 区别有以下几点：
 * 1.java中类如果不声明，默认只能当前包可以访问，kotlin中默认全局可以访问
 * 2.java中成员变量，有默认值，kotlin中没有默认值，必须初始化否则编译不过，也可以使用lateinit选择延迟初始化
 * 3.kotlin中如果类中没有任何代码，可以省略掉{}不写
 * 4.java中类的构造器必须和类名一样且没有返回值，kotlin中有主构造和次级构造函数
 */
//声明是什么都不写，默认会有一个无参的主构造函数,一个类至少有一个主构造函数，其他次级构造函数必须委托或者直接调用主构造函数
//如果没有声明主构造函数，会默认去调用无参的主构造函数，一旦声明(主或次)构造，默认的主构造将不存在，除非主动定义！！！！
class Person {

}

//如果没有注解或者可最安全见修饰符则可以省略constructor关键字
//open 作用在方法上可以延续，作用在类时不可以哦延续
open class Person1(age: Int) {
    var age: Int = age
    val ts :Boolean
    get() {
        return age > 4
    }

    init {
        this.age = age
    }

    var gentle: String = ""//多个init之间的属性也会被合并到构造中

    init {
        println("可以有多个init")
    }

    constructor() : this(19) {
        this.age = 19
    }

}

class X : Person1() {

}

//次级构造函数，必须用constructor声明
abstract class Person2(var age: Int) {

    //init 代码块是初始化代码块，它不和构造器绑定.在类的初始化过程中编译器会将的代码和构造器的方法体进行合并且置于方法体的顶行，
    //整个初始化过程中只执行一次，它可以出现线在主或次构造器执行时。
    init {
//        println("this is Person2主构造参数代码块") //error
    }

    init {
        println("this is Person2次构造参数代码块")
    }
//
//    constructor(age: Int) {//会默认优先调用init码块再执行次构造代码块
//        println("this is 次构造函数代码块")
//        this.age = age
//    }
    //open 作用在方法上可以延续，作用在类时不可以哦延续
    open fun Test2() {

    }

    abstract fun Test()

}

//主构造函数和次构造函数都是构造函数，只是主构造函数写的位置不一样而已，因此主构造函数和次构造函数里面的参数必须不一样，否则会编译不通过
//次构造函数的主要作用主要是应对不同个数穿参数的需要，其实完全都可以由主构造函数取代
class Person3(b: Int) {
    //<==> class Person3(var a:Int)

    var c: Int

    init {


        this.c = b
    }

    constructor(a:String,b:Int):this(5){
        this.c = b//这里会重新赋值
    }

    var a = b
}

open class Person4 {

    val name:String
    val age:Int
    //init 代码块是初始化代码块，它不和构造器绑定.在类的初始化过程中编译器会将的代码和构造器的方法体进行合并且置于方法体的顶行，
    //整个初始化过程中只执行一次，它可以出现线在主或次构造器执行时。
    init {
//        println("这是基类的主构造函数")//error
    }
    constructor(name: String,age: Int){
        println("这是基类次构造函数")
        this.age = age
        this.name = name
    }

}

//这是通过主构造参数赋值
class Person5(name: String, age: Int, var gentle: String) : Person4(name, age) {//这里的 Person4(,)只是表示通过 Person5主构造的方式调用person4的构造函数(可以是主构造也可以是从构造)
    //init 代码块是初始化代码块，它不和构造器绑定.在类的初始化过程中编译器会将的代码和构造器的方法体进行合并且置于方法体的顶行，
    //整个初始化过程中只执行一次，它可以出现线在主或次构造器执行时。
    init {
//        println("这是子类的主构造函数")//error
    }

    constructor() : this("d") {
        println("这是子类的次构造函数，无参数")
    }

    constructor(gentle: String) : this(18, gentle) {

        println("这是子类的次构造函数，一个参数")
    }

    constructor(age: Int, gentle: String) : this("", age, gentle) {
        println("这是子类的次构造函数，二个参数")
    }
}

var Person5.gentleE: String
    get() {
        return this.gentle
    }
    set(value) {
        this.gentle = value
    }

open class Person6() : Person2(age = 18) {//这里调用的是父类的次构造
    var name: String = ""
    var gentle: String? = ""
        get() = null
    //init 代码块是初始化代码块，它不和构造器绑定.在类的初始化过程中编译器会将的代码和构造器的方法体进行合并且置于方法体的顶行，
    //整个初始化过程中只执行一次，它可以出现线在主或次构造器执行时。
    init {
//        println("this is Person6子类主构造参数代码块")//error
    }

    constructor(age: Int, name: String, gentle: String) : this() {
        println("this is Person6子类次构造参数代码块,三个参数")
        this.name = name
        this.gentle = gentle
    }

    //java中使用@override 此处直接使用override即可,若不想被子类复写，加final关键字即可
   final override fun Test2() {

    }

    override fun Test() {

    }
}

class Person7 : Person6 {
    //init 代码块是初始化代码块，它不和构造器绑定.在类的初始化过程中编译器会将的代码和构造器的方法体进行合并且置于方法体的顶行，
    //整个初始化过程中只执行一次，它可以出现线在主或次构造器执行时。
    init {
//        println("this is Person7孙子类主构造参数代码块,无参数")//error
    }

    constructor(age: Int)  {// 这里默认主构造不存在，但 Person7继承 Person6,必须调用父类构造函数，这里默认会调用super()，因为没有参数所以可以省略
        println("this is Person7孙子类次构造参数代码块,一个参数")
    }

//    constructor():super()



    //接口方法可以不断被子类继承,除非父类修改为final
    override fun Test() {

    }

    //基类方法一旦+open后续子类都可以重写此方法，除非父类修改为final
//    override fun Test2() {
//
//    }
}


fun main() {
//    val p = Person5("hello", 18, "man")
    println("----------------")
    val p2 = Person7(13)
//    println(p.gentle)
//    val p3 = Person7()
//
//    var p4 = Person5()
//    println("p4:${p4.gentle}")
//    println(p2 == p3)
//    //属性引用
    val prop = p2::age
//    prop.set(18)
//
    val prop2 = Person7::age
    prop2.set(p2,18)
//    var a =  Person5::gentle
//
//    val person6 = Person7()
//    println((person6 as? Person5)?.gentle?.equals("man") ?: false)
    X()
    Person8(15,age = 19,"")


}
