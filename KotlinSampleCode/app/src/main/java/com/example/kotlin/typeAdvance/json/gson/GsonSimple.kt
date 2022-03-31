package com.example.kotlin.typeAdvance.json.gson

import com.google.gson.Gson

/**
 * Created by liule on 2020/11/26.
 *----2020/11/26-------liule----xxxxxxxxx--
 *
 *
 */
// Gson

data class Person(val name: String, val age: Int)

fun main(){
    val gson = Gson()
    println(gson.toJson(Person("Benny Huo", 20)))
    println(gson.fromJson("""{"name":"Benny Huo","age":20}""", Person::class.java))
}

// output:
// {"name":"Benny Huo","age":20}
// Person(name=Benny Huo, age=20)