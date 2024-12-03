package com.example.kotlin.typeAdvance05

/**
 * Created by liule on 2020/11/25.
 *----2020/11/25-------liule----xxxxxxxxx--
 *
 *sealed class 密封类
 * 1.是特殊的抽象类
 * 2.构造函数默认是私有的，不可强制变为共有的,子类定义在与自身文件相同的文件中（意味着sdk 外部无法在定义）
 */
sealed class PlayState   constructor(){

    //构造函数默认是私有的，不可强制变为共有的，因而子类只能定义在与自身相同的文件中,因此子类可数,分支判断时是完备的
    constructor(s: Int):this()

}

object IdleState : PlayState() {

}

class PlayingState(val song: Song) : PlayState(){
    fun start(){}
    fun  stop(){}
}

class ErrorState : PlayState(){
    fun recover(){}
}

class Song

class Player{
    var state:PlayState = IdleState

    fun play(song: Song){
      this.state =  when (val state = this.state) {
            IdleState ->{
                PlayingState(song).also { it.start() }
            }

            is PlayingState ->{
                state.stop()
                PlayingState(song).also(){
                    it.start()
                }
            }

            is ErrorState ->{
                state.recover()
                PlayingState(song).also(PlayingState::start)
            }
        }
    }
}

abstract class sealClass{
    constructor()
}


fun main() {

}