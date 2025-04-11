package com.example.kotlin.expression03

import com.example.kotlin.classAndInterface02.Person

/**
 * Created by liule on 2020/7/29.
 *----2020/7/29-------liule----xxxxxxxxx--
 *为student 实现equals 和hashcode
 *
 */

open class Student(var age: Int, var name: String) {

    override fun toString(): String = "Student{age=$age,name=$name}"

    override fun equals(other: Any?): Boolean {
        if (other is Student) {
            return other.age == age && other.name == name
        } else {
            return false
        }
        return super.equals(other)
    }

    override fun hashCode(): Int {
        return 10 + age * 7 + name.hashCode()
    }

    infix fun test(o: String) {

    }
}

class StudentGoo(age: Int, name: String, val gentle: String) : Student(age, name)


//字符串+
operator fun String.plus(o: Any): String {
    return "$this${o.toString()}"
}

//字符串-
operator fun String.minus(o: Any): String {
    return this.replaceFirst(o.toString(), "")
}

//字符串*
operator fun String.times(count: Int): String {
    return (1..count).joinToString("") {
        this
    }
}

operator fun String.div(o: Any): Int {
    val s = o.toString()
    return this.windowed(s.length, 1) {
        it == o
    }.count { it }
}

operator fun Student.invoke(name: String, age: Int) {

}


fun main() {

    var set = mutableListOf(2, 3)
    var set2 = set - 2// 这里创建了一个新的集合
    println(set === set2)

    val students: HashSet<Student> = HashSet()
    (0..5).forEach {
        students += Student(18, "liule")
    }
    println(students.size)

    //坑一：因为重写了equals和hashcode方法，remove 是会拿着s去对比set中的元素找对应hashcode，再比较equals，发现找不到，
    // 所以没有移除成功
    var student2: HashSet<Student> = HashSet()
    val s1 = Student(18, "liule")
    val s2 = Student(18, "liule")
    //内容相同，hashcode相同，不代表就是同一个对象（但默认条件下是的)）
    println("s1==s2:${s1 == s2},s1===s2:${s1 === s2},s1.hashcode${s1.hashCode()},s2.hashcode:${s2.hashCode()}")
    s1 test "2"
    s1("1", 2)

    println("----改变 hashcode 前------")
    student2.add(s1)
    println(student2.joinToString())
    student2.forEach { println(it.hashCode()) }
    s1.age = 19
    println("----改变 hashcode 后------")
    println(student2.joinToString())
    student2.forEach { println(it.hashCode()) }
    println("-----remove ------")
    println(s1.hashCode())
    student2.remove(s1)
    println(student2.contains(Student(18, "liule")))
    println(if (student2.size == 1)"移除失败" else "移除成功")
    println(student2.joinToString())
    val a = "hello "
    val b = "hello world"
    println(a + b)
    println(b - a)
    println(a * 3)
//    println(b / 0)
    println(b / "ld")
}