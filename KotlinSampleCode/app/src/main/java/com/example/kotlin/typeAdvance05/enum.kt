package com.example.kotlin.typeAdvance05

/**
 * Created by liule on 2020/11/25.
 *----2020/11/25-------liule----xxxxxxxxx--
 *
 *枚举类 enum class,基本和java类似，多了一个class关键字而已
 *1.固定属性 name 和 orinary
 * 2.构造器只能在内部调用
 * 3.和 java 一样都可以统一或者各自为每个枚举实现接口
 * 4.枚举不能被继承也不能继承别的类（继承别的接口可以）
 * 5.枚举的分支是完善的，when分支不需要 else，其组成的区间可以直接判断某个枚举是否包含
 *
 *
 */
 enum class State : Runnable {
    //枚举类可以实现接口
    Idle,
    Busy {
        //单个元素可以分别各自实现
        override fun run() {
            super.run()
        }
    };

    override fun run() {
    }
}

class EMMM

enum class StateK(val v: Int) {
    //构造器是每个元素必须调用，外部不能调用
    Idle(2), Busy(1)


}
//枚举的父类是Enum，其他类的父类是Any,因此枚举不能继承别的类也不能被继承
//单继承性：如果枚举可以继承其他类，则它不能再继承 Enum
//固定性：枚举是固定数量的枚举集合，被继承后会导致枚举的数量不再固定
// class S:State

//为枚举定义定义扩展函数
fun State.next(): State {
    return State.values().let {
        val nextOrdinal = (ordinal + 1) % it.size
        it[nextOrdinal]
    }
}

//枚举的分支比较完备，不存在else
fun get(s: State): State = when (s) {
    State.Idle -> s
    State.Busy -> State.Idle

//    else -> s
}
//枚举比较大小
fun compare(s: State){
    if(s<=State.Idle){

    }
}

//枚举的区间
fun range(s: State){
    if(s in State.Idle .. State.Busy){

    }
}

fun main() {
    State.Idle.next()
    println(State.Idle.name + " " + State.Idle.ordinal)
    println(StateK.Idle.v)
    println(StateK.Idle < StateK.Busy)
    //kotlin 枚举的父类是 Enum 不可以继承其他类（Any）,也不可以被其他类继承
   println(State.Idle::class.supertypes.firstOrNull())

}