package com.example.kotlin.typeAdvance05.json.moshi

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory


//Moshi

data class Person(val name: String, val age: Int)

fun main(){
    val moshi = Moshi.Builder().addLast(KotlinJsonAdapterFactory()).build()
    val jsonAdapter = moshi.adapter(Person::class.java)
    println(jsonAdapter.toJson(Person("Benny Huo", 20)))
    println(jsonAdapter.fromJson("""{"name":"Benny Huo","age":20}"""))
}

// output:
//{"age":20,"name":"Benny Huo"}
//Person(name=Benny Huo, age=20)