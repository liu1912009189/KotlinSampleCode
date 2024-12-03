package com.example.kotlin

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.kotlin.highOrderFun04.StateManager.StateChangedListener
import com.example.kotlin.highOrderFun04.EventManger
import com.example.kotlin.highOrderFun04.StateManager
import com.example.kotlin.typeAdvance05.States
import com.example.kotlin.typeAdvance05.eg.SpHelper
import com.example.myapplication.R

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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        var l= { view: View ->
//        }
        //kotlin接口 kotlin方法
        var l = {it:Int ->}
//        StateManager().addChangeListener(l)
        val s = object : StateChangedListener {
            override fun onChanged(s: Int) {

            }
        }
        StateManager().addChangeListener(StateManager.StateChangedListener{ it:Int ->

        })
//        StateManager().addChangeListener{s:Int ->
//           //必须要在kotlin接口前 + fun
//        }

        //java接口 kotlin方法
        val stateManager = StateManager()

        stateManager.addEventListener{
            //ok
        }
        stateManager.addEventListener(EventManger.EventLister {  })
//      view.setOnClickListener(l)

        //创建sp
//        getSharedPreferences("sp", 0).edit().putString("name", "liule").apply()
//       var configsp = ConfigSp<Boolean>(false)
//        println(configsp.isLogin)
//        configsp.isLogin = false
//        println(configsp.isLogin)
//
//        var configSp2 = ConfigSp<String>("",this)
//        println(configSp2.userName)
//        configSp2.userName = "liule"
//        println(configSp2.userName)
        //版本2
        val spHelper = SpHelper(this)
//        spHelper.age = 18
//        spHelper.age = 120
//        spHelper.name = "jjj"
//        spHelper.height = 172.0f
//        spHelper.time = "jjjdf"
        println("age ${spHelper.age},name ${spHelper.name} ,height ${spHelper.height}")


        println(States.busy.ordinary())

    }

    override fun onDestroy() {
        super.onDestroy()
    }



}
