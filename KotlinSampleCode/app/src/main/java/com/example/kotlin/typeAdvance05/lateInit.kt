package com.example.kotlin.typeAdvance05

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R

/**
 * Created by liule on 1/15/24.
 *----1/15/24-------liule----xxxxxxxxx--
 *
 *
 */
class lateInit : AppCompatActivity(R.layout.activit_main) {
    //写法1，不推荐(到处都是？,体验不好，指数🌟)
//    private var view: TextView? = null
    //写法2：虽然强制编译器不进行初始化判断，方便了初始化但安全上却不够，因而开发这必须在完全确定变量声明周期下使用lateIni,否则不推荐， 指数🌟🌟）
//    private lateinit var view:TextView
    //lateInit缺陷是不支持如Int等基本数据类型，会报错
//    private lateinit var a:Int

//  写法3： 属性代理
    private val view:TextView
    by lazy { findViewById(R.id.tv_test) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //写法1
//        view = findViewById(R.id.tv_test)
//        view?.text = "ddd"
        //写法2 衍生的api ，判断lateInit变量是否初始化了
//        view = findViewById(R.id.tv_test)
//        if(::view.isInitialized){
//            业务逻辑
//        }
        view.text = "ddd"

    }
}

