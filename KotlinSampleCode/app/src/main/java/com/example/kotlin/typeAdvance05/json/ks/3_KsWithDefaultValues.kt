package com.example.kotlin.typeAdvance05.json.ks

import com.example.kotlin.base01.defaultParameter
import kotlinx.serialization.*
import kotlinx.serialization.json.Json

// KS
/**
 * @SerialName ：序列化时自定义编码的名字
 *
 */
@Serializable
data class PersonWithDefaults( val name: String = "jj" , @Required @SerialName("customAge") val age: String = "18")
//5.被Transient 标注的字段会被直接忽视掉，在序列化和反序列化中都不会参与（序列化时不参与，反序列化时不取 json值为默认值））
//data class PersonWithDefaults(@Transient val name: String = "jj", @Required @SerialName("customAge") val age: String = "18")
//data class PersonWithDefaults(val name: String, @EncodeDefault() val age: String = "3") //encodeDefault 好像没用？

fun main(){
    //2.序列化时有默认值，默认不参与序列化，如果需要默认序列化则可以使用encodeDefaults配置
//    println(Json.encodeToString(PersonWithDefaults("Benny Huo")))
    println(Json{
                encodeDefaults = true //默认值是否参与序列化(不针对反序列化)
                    explicitNulls = true //默认值为 null时是否参与序列化
    }.encodeToString(PersonWithDefaults("Benny Huo")))
    //3.反序列化时，默认值默认参与反序列化
    println(Json{
    //4. 如果反序列化时 json 中字段多于原始字段，则会报错    JsonDecodingException Unexpected JSON token(此处进行的别名的设置，输出和输入 json 都需要是别名)）
        //可以讲 age 改成customAge 或者使用ignoreUnknownKeys, 反之如果 json 字段少于属性字段，则会提示MissingFieldException，可以给想相应字段添加默认值(前提没有被 @require 标注
        // 被标注了则 json 中必须有相应字段否则会报错)或补充 json
        ignoreUnknownKeys = true
        coerceInputValues = true//反序列化时强制取默认值,当 json中对应字段为 null(不是“null”)但属性不可空
    }.decodeFromString<PersonWithDefaults>("""{"name":null,"customAge":"4","sex":"man"}"""))

}

//output:
//{"name":"Benny Huo","age":18}
//PersonWithDefaults(name=Benny Huo, age=18)