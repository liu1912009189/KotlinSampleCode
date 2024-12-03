
package com.example.kotlin.typeAdvance05.json.gson

import com.example.kotlin.Test
import com.google.gson.ExclusionStrategy
import com.google.gson.FieldAttributes
import com.google.gson.GsonBuilder

//Gson
//由于使用了 noArg插件，这里是调用的无参构造函数创建的对象,具体可以参考源码解析
//使用 gson 解析的缺点：1.不识别 kotlin语法特性，如默认值
 //                    2.不支持 kotlin中空类型的判断，如下 name的使用，当json 中没有字段或者为 null是，在反序列化时并不会报错
//                      只有在你访问时才会抛异常，这给程序代码留下了非常大的隐患。(ks 和 moshi 不存在这个问题)

//@Test // for noArg
private data class PersonWithInits(val name: String, val age: Int){
   init {
       //invokeInitializers 不管等于 false 还是 true 都不影响这里的运行
   }
    //此处的firstName lastname属性其实都是在 init代码块中运行
    val firstName by lazy {
        name.split(" ")[0]// invokeInitializers  = false 取 firstName会空指针
                                    //因为没有执行 init,代理对象没有被赋值，当访问 firstName是会取代理
                                    //对象的值导致异常
    }

    val lastName = name.split(" ")[1] // invokeInitializers = true name is null now
                                                //会执行 init代码块，而 name是在执行构造之后通过反射的方式赋值的
                                                //所以这里是取不到的会空指针

//    val lastName by lazy {   // invokeInitializers = true  是ok
//        name.split(" ")[1]
//    }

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
    val personWithInits = gson.fromJson("""{"name":"Benny Huo"}""", PersonWithInits::class.java)
//    val personWithInits = gson.fromJson("""{"name":null}""", PersonWithInits::class.java)
   println(personWithInits)
//    println(personWithInits.firstName)
//    println(personWithInits.lastName)
//      println(personWithInits.name.toString())
//    println(personWithInits.age)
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
