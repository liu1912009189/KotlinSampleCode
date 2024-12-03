package com.example.kotlin.typeAdvance05.json.ks

import kotlinx.serialization.Serializable
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

// KS

@Serializable
data class PersonWithInits(val name: String, val age: Int){

    val firstName by lazy {
        name.split(" ")[0]
    }

//    @Transient
    val lastName :String = name.split(" ")[1]

}


fun main(){
    println(Json{
        encodeDefaults = true// 此处 lastName 有 backingField但是有一个默认值默认不会输出，等价于在主构造中添加一个默认值的属性
    }.encodeToString(PersonWithInits("Benny Huo", 18)))
    val personWithInits = Json.decodeFromString<PersonWithInits>("""{"name":"Benny Huo","age":20}""")
//    val personWithInits = Json.parse<PersonWithInits>("""{"name":"Benny Huo","age":20, "lastName":"Secret"}""")
    println(personWithInits.firstName)
    println(personWithInits.lastName)
}

//output:
//{"name":"Benny Huo","age":18,"lastName":"Huo"}
//Benny
//Huo