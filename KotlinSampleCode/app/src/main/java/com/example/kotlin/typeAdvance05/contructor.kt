package com.example.kotlin.typeAdvance05

import com.example.kotlin.classAndInterface02.Person6
import java.util.*
import kotlin.collections.HashMap
import kotlin.reflect.KProperty

/**
 * Created by liule on 2020/11/16.
 *----2020/11/16-------liule----xxxxxxxxx--
 *关于构造器说明
 *1.一个类没有定义主构造，默认会存在一个无参的主构造（但无法手动调用）。可以手动定义一个次级的无参构造覆盖默认主构造
 * 也可以定义多个次级构造，多个次级构造器可以相互调用，再有其中一个次级构造器调用父类的构造器，如果不手动调用，则会默认调用
 * super()(无参数可以略写),如果父类没有定义无参构造器会报错
 * 2.类定义了主构造器，则其他所有次级构造必须直接或间接（多个次级构造器一次调用，再有一个调用主构造器）调用主构造器，否则会
 * 报错
 *   a. 如何调用了主构造器（默认主构造或显示定义主构造），则定义处它的父类必须带有构造（父类）
 *   b. 如果没有调主构造，，则定义处它的父类不需要带构造，次构造必须显示调用super()(无参数可省略写)
 * 3.类中所有的属性必须在构造器中初始化。所有的次级构造函数调用父类的次级构造时，会先执行父类构造再就是子类主构造。
 */
//推荐使用主构造，带默认参数的形式进行创建（比用此构造起而言可降低复杂度），如果想让Person8的构造重载在java中可见，需要添加
//@JvmOverloads注解即可
class Person8 @JvmOverloads constructor(
    val score: Int,
    age: Int = 18,
    name: String,
    gentle: String = "man",
) : Person6() {
    init {//score 全局可见 age,没有加val/var则构造起内可见
        this.gentle = "man"//多个init会合并成一个
    }

    protected var total: Int = age //多个init之间的属性赋值也会被整合在构造器里
        protected get() {//get的可见性需要和属性的可见性一致
            return field
        }
        private set(value) {//set的可见性不得大于属性的可见性
            field = value
        }

    init {
        this.age = 19
    }



    constructor() : this(score = 19, name = "liule")

    var value: Int = 0
        get() {
            return 1
        }


}

open class Person9 : Person6 {

    constructor() : super()//如果super()没有参数也可以省略
}

//kotlin中允许函数与构造方法相同，俗称工厂函数，可以产生多个不能类型的实例，也可以在创建时做一些逻辑操作，如此处缓存起来
private fun Person8(name: String): Person8 {
    val hashMap = HashMap<String, Person8>()
    return hashMap[name] ?: Person8(score = 18, name = "liule").also { hashMap[name] = it }
}

fun main() {
//    val p = Person9()
    val p8 = Person8("liule")
    var ss = String()//下面的String()是一个函数
    val s = String(ByteArray(5) { it.toByte() })//工厂函数

}