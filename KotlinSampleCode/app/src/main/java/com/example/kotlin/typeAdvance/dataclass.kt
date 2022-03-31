package com.example.kotlin.typeAdvance

import com.example.kotlin.Test
import com.example.kotlin.classAndInterface.Person1
import com.example.kotlin.expression.Student
import com.example.kotlin.expression.StudentGoo

/**
 * Created by liule on 2020/11/19.
 *----2020/11/19-------liule----xxxxxxxxx--
 *
 *data class 数据类
 * data class 和 javabean 不完全等同。
 * 1.data class 是基于component实现，每个属性都可以通过component来访问,componentX 的序号分别对应成员属性定义的顺序
 * 2.data class 可以通过解构方式得到成员属性
 * 3.data class 重写了hashcode,equal,toString 方法。hashcode使用每个成员进行计算，因此成员属性最好定义成val
 * 4.data class 不可被继承，而javabean可以，原因是每个data class 都会生存equal方法，会违背相互性和传递性（可通过allopen插件，这样就可以被继承，一般是大型
 * 框架有特殊目的才使用，一般不常用）
 * 5. data class 主构造器必须有参数（可以通过noarg插件，让编译器生存一个无参构造来解决，可通过运行时反射的方式生存对象，但参数没有赋值
 * 不推荐使用）
 */
@Test
data class Book(val id:Long,val name:String,var author:String){
    init {
        println("hello book")
    }

}

//data class B()//(必须有参数)

fun main() {
    val book = Book(1L,"liule","lu")
    val id = book.component1()
    val name = book.component2()
    val author = book.component3()
    //解构
    val (id2,name2,author2)= book

}