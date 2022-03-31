package com.example.kotlin.typeAdvance

/**
 * Created by liule on 2020/11/25.
 *----2020/11/25-------liule----xxxxxxxxx--
 *
 *枚举类 enum class,基本和java类似，多了一个class关键字而已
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

enum class StateK(val v: Int) {
    //构造器是每个元素必须调用，外部不能调用
    Idle(0), Busy(1)

}
//枚举的父类是Enum，其他类的父类是Any,因此枚举不能继承别的类也不能被继承
// class S:State

//为枚举定义定义扩展函数
fun State.next(): State {
    return State.values().let {
        val nextOrdinal = (this.ordinal + 1) % it.size
        it[nextOrdinal]
    }
}

//枚举的分支比较完备，不存在else
fun get(s: State): State = when (s) {
    State.Idle -> s
    State.Busy -> State.Idle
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
    println(State.Idle.name + " " + State.Busy.ordinal)
    println(StateK.Idle.v)
    println(State.Busy.next())

}