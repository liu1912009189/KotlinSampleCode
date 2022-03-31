package com.example.kotlin.typeAdvance

import com.example.kotlin.classAndInterface.Person6
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

/**
 * Created by liule on 2020/11/17.
 *----2020/11/17-------liule----xxxxxxxxx--
 *
 *代理：接口代理和属性代理
 * 接口代理：对象x 代理A 实现接口B方法
 * 属性代理：对象x 代理a实现getter/setter方法
 */
//属性代理
//背景：属性代理(lazy,observable,vetoable)代理属性的getter/setter方法，当每次访问被代理的属性时，都会调用代理对象
//的setter或getter方法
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
        println("$property state changed from $oldValue -> $newValue")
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
    println(m.p)

}