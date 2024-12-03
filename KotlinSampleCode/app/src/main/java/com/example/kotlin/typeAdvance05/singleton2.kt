package com.example.kotlin.typeAdvance05

/**
 * Created by liule on 2020/11/19.
 *----2020/11/19-------liule----xxxxxxxxx--
 *单例的几种表示方式
 *
 */
//1.饿汉时
object SingletonDemo1

//2.懒汉式
class SingletonDemo2 private constructor() {
    companion object {
        private var `instance`: SingletonDemo2? = null
            get() {
                if (field == null) {
                    field = SingletonDemo2()
                }
                return field
            }
        fun get(): SingletonDemo2{
            //细心的小伙伴肯定发现了，这里不用getInstance作为为方法名，是因为在伴生对象声明时，内部已有getInstance方法，所以只能取其他名字
            return instance!!
        }
    }
}
//3.懒汉，线程安全（但读的效率不高）
class SingletonDemo3 private constructor() {
    companion object {
        private var instance: SingletonDemo3? = null
            get() {
                if (field == null) {
                    field = SingletonDemo3()
                }
                return field
            }
        @Synchronized
        fun get(): SingletonDemo3{
            //细心的小伙伴肯定发现了，这里不用getInstance作为为方法名，是因为在伴生对象声明时，内部已有getInstance方法，所以只能取其他名字
            return instance!!
        }
    }
}
//4.双重检索(读不加锁，写加锁，推荐这种写法)
class SingletonDemo4 private constructor() {
    companion object {
        val instance: SingletonDemo4 by lazy(mode = LazyThreadSafetyMode.SYNCHRONIZED) {
            SingletonDemo4() }
    }
}
//5.使用类加载机制，让系统确保线程安全（感觉是饿汉式线程安全的做法）
class SingletonDemo5 private constructor() {
    companion object {
        val instance = SingletonHolder.holder
    }

    private object SingletonHolder {
        val holder= SingletonDemo5()
    }

}


fun main() {
}