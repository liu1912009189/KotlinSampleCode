package com.example.kotlin.typeAdvance05.json.ks

import kotlinx.serialization.*
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlin.reflect.KTypeProjection
import kotlin.reflect.jvm.jvmName
import kotlin.reflect.typeOf



@Serializable
data class Person(val name: String, val age: Int){
    val sex:String
        get() = "man"
    val p by ::sex
    init {//此处 init块可以做一些数据校验提醒啥的
        require(name.isNotEmpty()) { "name cannot be empty" }
    }


}



fun main(){
    String.serializer()
    //1.可以被序列化的字段：类的属性且具有 backingField可以被序列化，委托属性以及主构造的参数没有被 val/var修饰不会被序列化
    var list = arrayListOf<Person>(Person("Benny Huo", 20))
    println(Json .encodeToString(list))
    println(Json.decodeFromString<Person>("""{"name":"Benny Huo","age":20}"""))



}


//output:
//{"name":"Benny Huo","age":20}
//Person(name=Benny Huo, age=20)
