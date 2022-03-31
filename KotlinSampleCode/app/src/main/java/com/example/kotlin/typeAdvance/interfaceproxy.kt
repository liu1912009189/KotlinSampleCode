package com.example.kotlin.typeAdvance


/**
 * Created by liule on 2020/11/17.
 *----2020/11/17-------liule----xxxxxxxxx--
 *
 *代理：接口代理和属性代理
 * 接口代理：对象x 代理A 实现接口B方法
 * 属性代理：对象x 代理a实现getter/setter方法
 */
//接口代理
//背景：在CoreApiWrapperKotlin中，如果只是想实现使用a方法，却还要同时实现b,c方法，我们可以使用代理对象，编译器会自动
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

fun main() {
    val supperArray = SupperArray<Any>()
    supperArray+="hello"
    supperArray["hello"]= "world"
    supperArray[1]= "1024"
    supperArray[4]= "you"
    println(supperArray.toString())


}