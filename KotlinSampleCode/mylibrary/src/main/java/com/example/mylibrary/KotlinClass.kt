package com.example.mylibrary

import com.example.mylibrary.interfaces.KotlinInterface

/**
 * Created by liule on 1/13/24.
 *----1/13/24-------liule----xxxxxxxxx--
 *protected 不可以修饰外部类和顶级声明，只能修饰成员（java也一样，不能修饰外部类），表示类及其子类都可见 原因：顶级申明本来就默认全局可见，不可改变其可见性，
 *         类默认public,外部类默认就是public 表示全局可见,可修改成private,java 中外部类不可为private
 *protected 可以修饰成员内部类或属性时，和java区别：
 *         java：修饰成员表示类及其子类可见。修饰成员内部类时表示该类只在包内可见
 *               （如果类是非静态的，则须在包内及其子类内可见(子类须也在包内)，静态的类，包内可见）
 *         kotlin : 修饰成员内部类和属性时，都表示类及其子类可见，同上
 *private java: 不可以外部类,但可以修饰成员或内部类，表示该成员(类)仅当前类内可见，  
 *        kotlin: 可以修饰外部类，表示仅文件内类可见(文件内其他类可继承)
 *                可以修饰内部类，表示类内可见
 *                
 * internal（模块内可见）java:无此相关定义
 *                     kotlin 中可以修饰顶级属性，成员(不是基本类型，需是 internal修饰的对象)，和类，表示模块内可见(它会保证你所有可能调用的途径都只能在模块内使用,{@link Test})内部属性可以暴漏返回给外部使用
 * default            java 中默认
 *                    kotlin中无此定义
 *   场景：一般sdk或者公共组件需要对外隐藏模块的内部细节
 *   default缺点：多个不同层级的抽象层聚合在一起，比较臃肿；外部可以创建相同包名来访问，访问控制弱
 *   internal优点：internal修饰的类可以放在任何包下，达到仅模块内可见；internal修饰的类或成员在java中可直接访问
 *            (IDEA会报错，但可以正常运行,可以通过@jvmName注解来达到限制java调用的目的,也可以将该方法定义为internal)
 *
 *
 */
internal var TopInternalMemner = ""

 open class KotlinClass : KotlinInterface {
    override fun publicMethod() {
        TODO("Not yet implemented")
    }
    protected  var protectedMember :Int = 0
    //kotlin 中的类中方法默认不可重写，需要加open
     open fun test(){
         println(javaClass.simpleName)
        println(protectedMember)
    }

    protected var s: InnerClass? = null
    override var meber:String? = null
        get() = "10"
        set(value){
            field = value
        }
    //kotlin 中的类默认不可继承，需要加open

     open inner class InnerClass{

    }


  

     protected val innerClassMember : InnerClass? = null

    internal var internalMember ="ssss"

//    protected static class ss{} //错误，kotlin 中的类默认是就是静态的，如果要定义非静态的，加inner,被 inner修饰的类
     // 
}

//class St : KotlinClass

internal open class PrivateClass

 internal class PrivateSonClass: PrivateClass() {
     override fun toString(): String {
         return "j"
     }
 }

internal class InternalClass internal  constructor(){
     @JvmField
      internal val s = PrivateSonClass()
      fun  getStr():String{
        return "s"
    }
}