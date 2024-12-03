package com.example.kotlin.typeAdvance05.json.ks
import kotlinx.serialization.*
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.*


@Serializable
data class PersonWithDate(val name: String, val age: Int,
                          @Serializable(with = DateSerializer::class)
                          //方式1：通过 @Serializer 注解将一个对象声明为特定类型的序列化器；然后，
                          // 在数据类中使用 @Serializable(with = CustomSerializer::class) 注解指定使用该自定义序列化器
                          val birthDate: Date
)

@Serializer(forClass = Date::class) // 注解标注的序列化器可以不需用实现他的接口,因而可以简化(自动生成),但具体的序列化和反序列化逻辑不会帮你生成需要开发这自己判断
                                    //否则可能会报错，他通常和@Serializable(with = DateSerializer::class一起使用（但不是必须）
object DateSerializer: KSerializer<Date> {
    private val df: DateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss")


    override fun serialize(encoder: Encoder, obj: Date) {
        encoder.encodeString(df.format(obj))
    }

    override fun deserialize(decoder: Decoder): Date {
        return df.parse(decoder.decodeString())
    }

//    override val descriptor: SerialDescriptor = buildClassSerialDescriptor("Date") {
//    }
}


fun main(){

    println(Json.encodeToString(PersonWithDate("Benny Huo", 20, Date())))
    println(Json.decodeFromString<PersonWithDate>("""{"name":"Benny Huo","age":20,"birthDate":"2019-10-13 15:58:32"}"""))
}

//output:
//{"name":"Benny Huo","age":20,"birthDate":"2019-10-27 09:38"}
//PersonWithDate(name=Benny Huo, age=20, birthDate=Sun Oct 13 15:58:00 CST 2019)