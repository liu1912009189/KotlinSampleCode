package com.example.mylibrary


/**
 * Created by liule on 2020/11/16.
 *----2020/11/16-------liule----xxxxxxxxx--
 *kotlin 中 pro
 *
 */


 class ApiKotlin() : KotlinSonClass() {
    override fun publicMethod() {
        TODO("Not yet implemented")
    }

    override var meber: String? = null
        get() = "30"
        set(value) {
            field = value
        }


    constructor(protectedM: String) : this() {
        this.meber = protectedM
    }

    override fun test() {
        protectedMember = 20
        println(javaClass.simpleName)
        println(protectedMember)
    }
    //kotlin 中 类内部定义的类默认是static
//    protected class InnerSonClass: KotlinClass.InnerClass() {
//
//    }

    private val sss: InternalClass? = null
}

fun main() {
    print(KotlinSonClass().test())
    ApiKotlin().test()
}