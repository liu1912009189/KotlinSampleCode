  package com.example.kotlin.typeAdvance05

import com.example.kotlin.Test

/**
 * Created by liule on 2020/11/19.
 *----2020/11/19-------liule----xxxxxxxxx--
 *
 *data class 数据类
 * data class 和 javabean 不完全等同。
 * 1.data class 是基于component实现，每个属性都可以通过component来访问,componentX 的序号分别对应成员属性定义的顺序
 * 2.data class 可以通过解构方式得到成员属性
 * 3.data class 重写了hashcode,equal,toString 方法。hashcode使用每个成员进行计算，因此成员属性最好定义成val,否则有坑
 * 4.data class 不可被继承，而javabean可以，原因是每个data class 都会生存equal方法，会违背相互性和传递性（可通过allopen插件，这样就可以被继承，一般是大型
 * 框架有特殊目的才使用，开发者不建议不常用）
 * 5. data class 主构造器必须有参数（可以通过noarg插件，让编译器生存一个无参构造来解决，可通过运行时反射的方式生存对象，但参数没有赋值
 * 不推荐使用）。也可以将主构造的所有参数默认都复制，这样也会生成一个无参构造器
 */
@Test
data class Book(val id:Long,val name:String,val stu:Stu):Stu(19){
    init {
//        println("hello book")
    }

}
@Test
 class   Stu(var age:Int)

class  A(override var name:String):Book(1,"",Stu(3))

//data class B()//(必须有参数)

fun main() {
    val a = A("11")
    println(a.hashCode())
    a.name = "333"
    println(a.hashCode())


    val book = Book(1L,"liule",Stu(18))
   var set = mutableSetOf<Book>()
    set.add(book)
    book.stu.age =19
    set.remove(book)
    println(set.size)
    val id = book.component1()
    val name = book.component2()
    val author = book.component3()
    //解构
    val (id2,name2,author2)= book
    println("id2 ${id2},name2 ${name2},author2${author2}")
//    book.copy(2,"","")

}