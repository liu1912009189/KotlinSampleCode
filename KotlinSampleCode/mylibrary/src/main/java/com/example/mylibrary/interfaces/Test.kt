package com.example.mylibrary.interfaces

import com.example.mylibrary.InternalClass
import com.example.mylibrary.KotlinClass
import com.example.mylibrary.KotlinSonClass
import com.example.mylibrary.TopInternalMemner

/**
 * Created by liule on 1/15/24.
 *----1/15/24-------liule----xxxxxxxxx--
 *
 *
 */

 class Test  {
    private val sss: InternalClass? = null
//    protected  class InnerSonClass: InnerClass() {
//
//    }
    var ss = KotlinClass().internalMember
    var d = TopInternalMemner

   internal var interMember = "ddd"
//    @JvmName("%abd")
   internal fun  getSSS():InternalClass?{
        return sss
    }
//  protected class ds : KotlinClass.InnerClass()

}

fun main (){
    KotlinSonClass().getInner()
}