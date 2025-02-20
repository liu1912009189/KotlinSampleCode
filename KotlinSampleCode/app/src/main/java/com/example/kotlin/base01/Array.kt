package com.example.kotlin.base01

/**
 * Created by liule on 2020/7/24.
 *----2020/7/24-------liule----xxxxxxxxx--
 *
 *
 */
fun main(args:Array<String>){
    //java int[] = new int[]{1,2,3}
    var a: IntArray = intArrayOf()//这是java基本类型int的数组形式,还有FloatArray CharArray LongArray
    //创建基本类型数组的第二种方法,lamba表达式
    var a1:IntArray = IntArray(3){it}//其实省略了it->lamba表达式
    var a2 = arrayOf(1.0,2.0,"额")//这是java Integer装箱数组形式,还有Array<Char> ,Array<Double>,Array<String>
    //创建String 的数组只能用第二种
    println(a2.contentToString())
    //打印a2每个元素的类型
    for(ele in a2){
        println(ele::class.java.simpleName)
    }
    //打印
    println(a1.joinToString())
    println(a1.size)
    //遍历 对应Java 中增强for
    println(a.size)
    for(ele in a){
        println(ele)
    }
    //遍历高级写法2 增强for循环的lamba写法
    a+=1
    a+=2

    a.forEach {ele ->
        println(ele)
    }
    //查询是否包含
    if(1 in a){
        println("find out")
    }

    if(4 !in a){
        println("cant find out")
    }

    //区间（数组的遍历方法对于区间也适用 ）
    var integerInterval = 1 until  10
    println(integerInterval.joinToString("    "))//打印区间的值 【1，10】
   // integerInterval.forEach { print(it) }
    var intergerInterval2 = 1..10 step 2
    println(intergerInterval2.joinToString())
    var floatingRange = 1.0 ..2.0
    println(floatingRange)//float值无法打印区间里的值，因为有无数个
    var charRange = 'a'..'z' step 2
    println(charRange.joinToString())
    var charRangeinvert = 'z' downTo 'a' //中间要有空格隔开
    println(charRangeinvert.joinToString(" "))
    var charRangeinvert2 = 'a' until  'z' //中间要有空格隔开
    println(charRangeinvert2.joinToString(" "))
    var doubleRange = 1.0..10.0

   //区间的包含关系以及使用区间进行数组遍历，对应普通循环的写法
    if('c' in charRange){
        println("c is in charRange")
    }
    if('b' !in charRange){
        println("b is not in charRange")
    }
    for(i in 0 until a.size){
        println(a[i])
    }
    println("-------------------------")
    for(i in a.indices){
        println(a[i])
    }
    println("-------------------------")
    if(3.0 in floatingRange){

    }


}

