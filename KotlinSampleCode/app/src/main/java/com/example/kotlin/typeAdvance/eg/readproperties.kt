package com.example.kotlin.typeAdvance.eg

import android.util.Property
import java.io.File
import java.io.FileInputStream
import java.lang.Exception
import java.net.URL
import java.util.*
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

/**
 * Created by liule on 2020/11/17.
 *----2020/11/17-------liule----xxxxxxxxx--
 *使用属性代理读取config.properties配置文件
 *
 */
class DelegateProperty(val path: String, val default: String = "") {
    lateinit var url: URL

    val properties by lazy {
        val prop = Properties()
        url = try {
            javaClass.getResourceAsStream(path).use {
                prop.load(it)//将配置文件读取到内存变量prop中
                javaClass.getResource(path) //返回url地址用来写文件
            }
        } catch (e: Exception) {
            try {
                ClassLoader.getSystemClassLoader().getResourceAsStream(path).use {
                    prop.load(it)
                }
                ClassLoader.getSystemClassLoader().getResource(path)
            } catch (e: Exception) {
                FileInputStream(path).use {
                    prop.load(it)
                }
                URL("file:// ${File(path).canonicalPath}")
            }

        }
        prop
    }

   operator fun setValue(thisRef: Any?, property: KProperty<*>, value: String) {
        properties.setProperty(property.name,value)
        File(url.toURI()).outputStream().use {
            properties.store(it,"Hello!")//将properties内容写进流中
        }
    }

    operator fun getValue(thisRef: Any?, property: KProperty<*>): String {
        return properties.getProperty(property.name, default)//获取文件中的键值对
    }

}

abstract class AbsProperty(path:String){
    val prop = DelegateProperty(path)
}

class Config : AbsProperty("config.properties") {
    var author by prop
    var version by prop
    var desc by prop
}
//说明修改的内容，在build /intermediates/java_res目录下
fun main() {
    val config = Config()
    println(config.author)
    config.author = "LIULE"
    println(config.author)
}