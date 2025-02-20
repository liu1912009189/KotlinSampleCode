package com.example.kotlin.classAndInterface02

/**
 * Created by liule on 1/8/24.
 *----1/8/24-------liule----xxxxxxxxx--
 *
 *
 */
interface KInterface {
    var a: Int
//        get() {
//            return 3
//        }
//       set(value) {
//
//       }
    fun test(){}
}

class KS : KInterface{
     override var a: Int = 0
          get() = 4
          set(value) {
               field = value
          }
     lateinit var s :String

}