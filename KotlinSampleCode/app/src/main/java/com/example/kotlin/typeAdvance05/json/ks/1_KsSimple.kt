package com.example.kotlin.typeAdvance05.json.ks

import kotlinx.serialization.Serializable
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

//Kotlinx.serialization

@Serializable
data class Person(val name: String, val age: Int)


fun main(){
    println(Json .encodeToString(Person("Benny Huo", 20)))
    println(Json.decodeFromString<Person>("""{"name":"Benny Huo","age":20}"""))
}

//output:
//{"name":"Benny Huo","age":20}
//Person(name=Benny Huo, age=20)