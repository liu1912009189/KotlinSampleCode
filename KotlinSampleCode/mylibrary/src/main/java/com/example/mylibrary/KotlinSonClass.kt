package com.example.mylibrary

import com.example.mylibrary.interfaces.Test

/**
 * Created by liule on 1/13/24.
 *----1/13/24-------liule----xxxxxxxxx--
 *
 *
 */
open class KotlinSonClass : KotlinClass() {
    override fun publicMethod() {
        TODO("Not yet implemented")
    }

   override fun test(){
       println(this::class.simpleName)
       println(protectedMember)
       innerClassMember
       Test().getSSS()
    }

    override var meber:String? = null
        get() = "20"
        set(value){
            field = value
        }

    protected var g :InnerClass? = null
    inner class see : InnerClass() {}

    fun getInner():see {
        return see()
    }

}