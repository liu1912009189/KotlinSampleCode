package com.example.kotlin.typeAdvance05.json.gson
import com.example.kotlin.Test
import com.google.gson.Gson

//Gson
//
//UnSafe
//数据类默认没有无餐构造函数，这里使用的 unsafe类创建的实力对象
@Test
 data class PersonWithDefaults(val name: String, val age: Int = 18)

fun main(){
    val gson = Gson()
    println(gson.toJson(PersonWithDefaults("Benny Huo")))
    println(gson.fromJson("""{"name":"Benny Huo"}""", PersonWithDefaults::class.java))
}
//output:
//{"name":"Benny Huo","age":18}
//PersonWithDefaults(name=Benny Huo, age=0)