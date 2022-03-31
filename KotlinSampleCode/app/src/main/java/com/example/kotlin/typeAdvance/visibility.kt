package com.example.kotlin.typeAdvance

import com.example.mylibrary.ApiJava
import com.example.mylibrary.ApiKotlin

/**
 * Created by liule on 2020/11/16.
 *----2020/11/16-------liule----xxxxxxxxx--
 *
 *可见性：
 * 1.kotlin 中protected只能修饰成员
 * 2.internal修饰的对象（顶级声明，类，成员）在模块内的可见性和pubic一样
 * 3.通常jar包，aar包，依赖工程，远程依赖都是模块
 * 4.internal vs default
 *   场景：一般sdk或者公共组件需要对外隐藏模块的内部细节
 *   default缺点：多个不同层级的抽象层聚合在一起，比较臃肿；外部可以创建相同包名来访问，访问控制弱
 *   internal优点：internal修饰的类可以放在任何包下，达到仅模块内可见；internal修饰的类或成员在java中可直接访问
 *            (IDEA会报错，但可以正常运行,可以通过@jvmName注解来达到限制java调用的目的)
 *
 *
 */
fun main(){
    val api = ApiKotlin()
    api.a()

    val api2 = ApiJava()
    api2.a()
}