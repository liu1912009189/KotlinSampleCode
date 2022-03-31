package com.example.mylibrary.core

/**
 * Created by liule on 2020/11/16.
 *----2020/11/16-------liule----xxxxxxxxx--
 *
 *
 */
internal class CoreApiWrapperKotlin : CoreApiKotlin {
    override fun a() {
        println("hello")
    }

    override fun b() {
    }
    override fun c() {
    }

    //in
//    @JvmName("%abd")//可以达到限制java中调用的目的，原因是更改了方法名，形成非法方法调用
     fun d() {
        println("hello")
    }

}