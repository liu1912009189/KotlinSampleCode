
package com.example.kotlin.typeAdvance05.json.gson

import com.example.kotlin.Test
import com.google.gson.ExclusionStrategy
import com.google.gson.FieldAttributes
import com.google.gson.GsonBuilder

//Gson
//由于使用了 noArg插件，这里是调用的无参构造函数创建的对象
@Test // for noArg
private data class PersonWithInits(val name: String, val age: Int){

//    val firstName by lazy {
//        name.split(" ")[0]
//    }

//    val lastName = name.split(" ")[1] // name is set later.invokeInitializers = true 因为使用的是无参构造，所以这里是取不到 name的值 会空指针

    val lastName by lazy {
        name.split(" ")[1]
    }

}

// Exclude Lazy values.
object LazyExclusionStrategy: ExclusionStrategy {
    override fun shouldSkipClass(clazz: Class<*>) = false

    override fun shouldSkipField(f: FieldAttributes): Boolean {
//        println(f.declaredClass)
        return f.declaredType == Lazy::class.java
    }
}

fun main(){
    val gson = GsonBuilder()
        .addSerializationExclusionStrategy(LazyExclusionStrategy)
        .addDeserializationExclusionStrategy(LazyExclusionStrategy)
        .create()
    println(gson.toJson(PersonWithInits("Benny Huo", 18)))
    val personWithInits = gson.fromJson("""{"name":"Benny Huo","age":20}""", PersonWithInits::class.java)
   println(personWithInits)
//    println(personWithInits.firstName)
    println(personWithInits.lastName)
}

// Gradle config: invokeInitializers = false 表示是否执行 init代码块
//output:
//{"name":"Benny Huo","age":18}
//Exception in thread "main" java.lang.NullPointerException 原因由于使用无参构造，没有执行 init代码块， 代理对象没有被赋值，故而空指针
//	at com.bennyhuo.kotlin.advancedtypes.eg.json.gson.PersonWithInits.getFirstName(4_GsonWithInits.kt)
//	at com.bennyhuo.kotlin.advancedtypes.eg.json.gson._4_GsonWithInitsKt.main(4_GsonWithInits.kt:39)
//	at com.bennyhuo.kotlin.advancedtypes.eg.json.gson._4_GsonWithInitsKt.main(4_GsonWithInits.kt)

// Gradle config: invokeInitializers = true
//output:
//{"name":"Benny Huo","age":18}
//Benny
//Huo
