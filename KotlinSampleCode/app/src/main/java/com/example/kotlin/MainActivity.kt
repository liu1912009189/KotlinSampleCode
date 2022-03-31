package com.example.kotlin

import android.os.Bundle
import android.os.Environment
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.kotlin.classAndInterface.Person2
import java.io.File

/**
 * Created by liule on 2020/7/1.
 *----2020/7/1-------liule----xxxxxxxxx--
 *类属性延迟初始化方式
 * 1.定义成可空类型（使用时会有很多判空操作，很别扭）
 * 2.使用lateinit关键字（isInitialized，可选用），不支持基本类型且必须在完全确定声明周期的情况下调用，在复杂的逻辑下不应该
 * 使用这个关键字，应使用可空类型
 * 3.使用属性代理lazy(只初始化一次，且在需要访问时才初始化)
 *
 */
class MainActivity : AppCompatActivity(R.layout.activit_main) {
//    var view:View? = null
     val view by lazy { findViewById<TextView>(R.id.tv_test)}

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

//        if(!::view.isInitialized){//只有lateinit修饰的变量才有isInitialized这个方法
//            view = findViewById(R.id.tv_test)
//        }
      view.text = "hah"

        //创建sp
        getSharedPreferences("sp",0).edit().putString("name","liule").commit()




    }
}
