package com.example.kotlin.typeAdvance05.json.gson

import com.google.gson.Gson

/**
 * Created by liule on 2020/11/26.
 *----2020/11/26-------liule----xxxxxxxxx--
 *
 *
 */
// Gson
//数据类默认没有无餐构造函数，这里使用的 unsafe类创建的实力对象
  class Person(val name: String, val age: Int) {
      val s:String = "hello"

  }

fun main(){
    val gson = Gson()
    val toJson = gson.toJson(Person("Benny Huo", 20))
    println(toJson)
    println(gson.fromJson("""{"name":"Benny Huo","age":20}""", Person::class.java))
}

// output:
// {"name":"Benny Huo","age":20}
// Person(name=Benny Huo, age=20)