package com.example.kotlin.typeAdvance

/**
 * Created by liule on 2020/11/25.
 *----2020/11/25-------liule----xxxxxxxxx--
 *inline class
 *内联类是对另外一个类的包装，类似java的装箱和拆箱，编译器会尽可能的使用被包装类型的优化，这是kotlin1.3才公测的，慎用
 * 限制：
 * 1.主构造器必须有且只有一个只读属性
 * 2.不能定义有backing field的属性,即类中只能定义方法和函数
 * 3.被包装的类不能是泛型
 * 4.不能继承父类也不能被继承(可以实现接口)
 * 5.内联类不能定义在内部类
 *
 * 使用场景：1.无符号类型（官方）2.替代枚举
 */
inline class BoxInt(val value: Int) {

    operator fun inc(): BoxInt {
        return BoxInt(value + 1)
    }
}

val BoxInt.name
    get() = value

inline class RouteType(val value: Int)

object RouteTypes{
    val WALK = RouteType(0)
    val BUS = RouteType(1)
}

fun setRouteType(routeType: RouteType){

}

fun main() {
    var b = BoxInt(5)//var value = 5 直接使用int值进行计算
    val newValue = b.value * 200 //val newvalue = value * 200
    println(newValue)
    b++ //内联方法直接优化成静态方法
    println(b)//等价于b+=1//在必要时才使用装箱类型
    setRouteType(RouteTypes.WALK)
}