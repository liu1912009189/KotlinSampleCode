package com.example.mylibrary.interfaces

import com.example.mylibrary.InternalClass

/**
 * Created by liule on 1/12/24.
 *----1/12/24-------liule----xxxxxxxxx--
 *
 *kotlin 接口默认可以继承，不需要open，接口中的方法成员也是
 */
interface KotlinInterface {
    fun publicMethod()


    /**
     * kotlin 中属性没有backind filed，且属性默认时public 不可修改，生成的java接口中对应的get,set方法默认也是public
     */
     var meber:String? // 不能修改成prootected 或private


}