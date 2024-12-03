package com.example.kotlin.typeAdvance05.eg

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.contentValuesOf
import java.lang.reflect.Type
import java.security.InvalidParameterException
import kotlin.reflect.KProperty
import kotlin.reflect.javaType

/**
 * Created by liule on 2020/11/17.
 *----2020/11/17-------liule----xxxxxxxxx--
 *
 *使用属性代理读写sharepreferenc
 */

class Sp<T>(var value: T, val  sp: SharedPreferences) {

    init {
        println("sp 初始化了 ${value!!::class.java.typeName}")
    }
    operator fun setValue(thisRef: Any?, property: KProperty<*>, value: T) {
        setData(property.name, value)
    }

    operator fun getValue(thisRef: Any?, property: KProperty<*>): T {
        return getData(property.name,value)
    }

    fun setData(name: String, default: T) = with(sp.edit()) {
        println("setData " + name)
        when (default) {
            is Int -> putInt(name, default)
            is Long -> this.putLong(name, default)
            is Float -> this.putFloat(name, default)
            is String -> this.putString(name, default)
            is Boolean -> this.putBoolean(name, default)
            else -> throw InvalidParameterException()
        }.apply()
    }

    fun  getData(name: String,default:T): T = with(sp) {
        println("getData " + name)
        var value = when (default) {
            is Int -> getInt(name, default)
            is Long -> getLong(name, default)
            is Float -> getFloat(name, default)
            is String -> getString(name, default)
            is Boolean -> getBoolean(name, default)
            else -> throw InvalidParameterException()
        }
        value as T
    }


}


//abstract class AbsPropetry<V>(var key:String,var value:V,private var context:Context, val name:String = "spfile") {
//    val sps = Sp<V>(key,value,context)
//}
//region + 版本1
abstract class AbsPropetry<K>(value: K, private var sp: SharedPreferences) {
    var sps = Sp<K>(value, sp)
}

// 这个版本有待进化,因为每次存一个类型，就要new 一个对象出来
class ConfigSp<T>(value: T, sp: SharedPreferences, fileName: String = "spfile") : AbsPropetry<T>(value, sp) {
    var isLogin: T by sps //这里如果指定了类型如 T,则sps 中必须有 T 类型变量
    var userName: T by sps
}
//endregion

//region + 版本2
object WRSharePrefece {
    lateinit var  sp:SharedPreferences ;

    fun string( defalut: String = ""): Sp<String> = Sp(defalut, sp)

    fun int(defalut: Int = 0): Sp<Int> = Sp(defalut, sp)

    fun long(defalut: Long = 0L): Sp<Long> = Sp(defalut, sp)

    fun boolean(defalut: Boolean = false): Sp<Boolean> =  Sp(defalut, sp)

    fun float(defalut: Float = 0.0f): Sp<Float> =Sp(defalut, sp)



}

class SpHelper(var context: Context) {
    init {
        WRSharePrefece.sp = context.getSharedPreferences("spFile",Context.MODE_PRIVATE)
    }

    var name: String by  WRSharePrefece.string()
    var name2: String by  WRSharePrefece.string()
    var age: Int by WRSharePrefece.int()
    var height: Float by WRSharePrefece.float()
    var time:String by WRSharePrefece.string()
}
//endregion
fun main() {
}