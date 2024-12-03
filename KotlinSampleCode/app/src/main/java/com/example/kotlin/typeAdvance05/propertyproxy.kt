package com.example.kotlin.typeAdvance05

import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

/**
 * Created by liule on 2020/11/17.
 *----2020/11/17-------liule----xxxxxxxxx--
 *
 *代理：接口代理和属性代理
 * 接口代理：对象x访问接口B 的访问转而通过对代理A的访问再访问接口B（ 实现接口B方法）,这本质就是标准的静态代理
 * 属性代理：对象x属性a的访问 ，将其getter,setting方法直接转向对代理对象A的getValue，setValue的访问
 *
 * 作用：可以很好的实现内聚，让代码更简洁和高效
 *
 * 属性代理
 *定义   var/val 变量 : 类型 by 表达式
 * 当对变量的访问（get,set）会直接转成对表达式（委托对象）的getValue方法和setValue方法的访问,因而委托对象内需要定义成员方法或扩展方法来提供getValue/settValue。对于val 委托对象需要实现
 * getValue方法，对于var变量 还需要实现setValue方法。Kotlin 对此也为我们提供了一个类ReadWriteProperty.我们可以使用它来创建我们的
 * 代理对象（var/val 都可以通用），当然kotlin 标准库也内置了一些代理对象如lazy ,Delegate.observable,Delegate.vetoable.
 *
 *  1.lazy 是一个函数，返回一个Lazy的接口的实现类，只能代理val, Lazy的扩展方法实现了getValue ,后面的lamba的返回值就是计算的结果值
 *        初始化后，后续不在初始化，默认使用线程安全的方式，如果不需要可以参考lazy实现，更改参数
 *  2. Delegate.Observable(初始值)返回ObservableProperty对象（继承了ReadWriteProperty），可以代理var变量。
 *        当每次设置值后，对应的参数lamba会执行一次，通知值已经发生变化
 *  3.Delegate.Vetoable (初始值)返回ObservableProperty对象（继承了ReadWriteProperty）  ,可以代理var 变量
 *        和Observable相反，当给变量赋值前，我们可以通过参数lamba来进行判断并过滤一些不必要的赋值，lamba 返回true,表示允许赋值，为false
 *        表示不允许赋值。
 *  4。Delegates.notNull 返回了ReadWriteProperty对象。它在读取变量时，如若发现没有赋值，则会跑出异常
 *
 */
private fun String(name: String): String {
    //lazy返回一个代理对象，每次对属性的调用，会转化成对代理对象的调用
    val fristname by lazy {
        name.split(" ")[0] }
    return fristname
}

class Manager{
    //Delegates.observable 返回代理对象，值的变化后都可以被监听到
    //Delegates.vetoable 可以设置减少不必要的赋值，如果没有变化可以不执行赋值
    var state by Delegates.observable(0){property, oldValue, newValue ->
        println("${property.name}  changed from $oldValue -> $newValue")
    }

    var sdd by Delegates.vetoable(0){property, oldValue, newValue ->
       oldValue != newValue
    }


    var p by Delegates.notNull<Any>()
//    var p by X()
}
//自定义代理对象，只需要继承ReadWriteProperty实现get/set方法就好,也可以不继承
class X: ReadWriteProperty<Any?, Any>{
    override operator fun setValue(thisRef: Any?, property: KProperty<*>, value: Any) {
        TODO("Not yet implemented")
    }

    override operator fun getValue(thisRef: Any?, property: KProperty<*>): Any {
     return   2
    }

}

fun main() {
    val string = String("hello")
    println(string)
    val m = Manager()
    println(m.state)
    m.state = 5
    m.state = 6
    println(m.p)

}