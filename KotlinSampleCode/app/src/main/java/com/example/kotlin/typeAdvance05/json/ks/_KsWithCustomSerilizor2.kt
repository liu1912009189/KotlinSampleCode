package com.example.kotlin.typeAdvance05.json.ks

import kotlinx.serialization.*
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.descriptors.element
import kotlinx.serialization.encoding.CompositeDecoder
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.serializersModuleOf
import java.util.*

/**
 * Created by liule on 7/20/24.
 *----7/20/24-------liule----xxxxxxxxx--
 *
 *这种方式适合自定义一些自己的类的序列化方式
 */
@Serializable
data class MyClass(
    //使用@Contextual告知该字段需要具体语境动态获取序列化器，然后通过contextual函数动态注册，特点是灵活
    @Contextual  val name: String, val age: Int)



@Serializer(forClass = String::class)
object MyClassSerializer : KSerializer<String> {

    override fun serialize(encoder: Encoder, value: String) {
        encoder.encodeString("$$value$ ")
    }
//
    override fun deserialize(decoder: Decoder): String {
        var name =  decoder.decodeString()
        return name
    }
}



val myModule = SerializersModule {
    contextual(String::class, MyClassSerializer)//注册MyClass 对应的序列化器
}

val json = Json {
    serializersModule = myModule
}

fun main() {

    val myObject = MyClass("John", 30)
    val jsonString = json.encodeToString(myObject)
    println(jsonString) // {"name":"John","age":30}
    val deserializedObject = json.decodeFromString<MyClass>(jsonString)
    println(deserializedObject) // MyClass(name=John, age=30)
}
//{"name":"$John$ ","age":30}
//MyClass(name=$John$ , age=30)