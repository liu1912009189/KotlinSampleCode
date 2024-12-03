package com.example.kotlin.typeAdvance05

import java.util.*


/**
 * Created by liule on 2020/11/17.
 *----2020/11/17-------liule----xxxxxxxxx--
 *
 *代理：接口代理和属性代理
 * 接口代理：对象x访问接口B 的访问转而通过对代理A的访问再访问接口B（ 实现接口B方法）,这本质就是标准的静态代理
 * 属性代理：对象x属性a的访问 ，将其getter,setting方法直接转向对代理对象A的getValue，setValue的访问
 *
 * 作用：可以很好的实现内聚，让代码更简洁和高效
 */
//接口代理
//背景：没有引入代理时 SonApi，如果只是想实现使用c方法并打印日志，却还要同时实现b,a方法，体验不好.我们可以使用代理对象，编译器会自动
//   帮我们实现这些方法，我们只需要重写需要用到的方法

class SupperArray<E>(val list: MutableList<E?> = ArrayList(), val map: MutableMap<Any,E?> = HashMap()) :
    MutableList<E?> by list, MutableMap<Any, E?> by map {

    override fun isEmpty(): Boolean {
        return list.isEmpty()&& map.isEmpty()
    }

    override val size: Int
        get() = list.size + map.size

    override fun clear() {
        list.clear()
        map.clear()
    }

    override operator  fun set(index: Int, element: E?): E? {
        if(index>= list.size){
          repeat(index - list.size+1){
              println("jj")
              list.add(null)
          }
        }
        list.set(index,element)
       return element
    }






    override fun toString(): String {
        return "$list,$map"
    }
}

interface Api{
    fun a()
    fun b()
    fun c()
}

class SonApi :Api{
    override fun a() {
        TODO("Not yet implemented")
    }

    override fun b() {
        TODO("Not yet implemented")
    }

    override fun c() {
       println("hello")
    }

}
//如果没有代理，这里需要实现所有api，实现代理后，SonDelegateApi实例方法的访问直接转向对代理对象api的访问,
// 因而这里不需要实现所有方法,这里唯一的条件是api 实现了接口Api
//应用场景，比如android里设置一些监听的时候，接口有很多不需要用到的方法，现在就可以直接new 一个wrapper实现类作为参数

class SonDelegateApi(api:Api) :Api by api{
    override fun c() {
        println("hello")
    }

}

fun main() {
    val supperArray = SupperArray<Any>()
    supperArray+="hello"
    supperArray["hello"]= "world"
    supperArray[1]= "1024"
    supperArray[4]= "you"
    println(supperArray.toString())


}