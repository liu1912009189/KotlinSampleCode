package com.example.kotlin.highOrderFun04

/**
 * Created by liule on 2020/11/16.
 *----2020/11/16-------liule----xxxxxxxxx--
 *
 *
 */
class StateManager{
 fun   interface StateChangedListener{
        fun onChanged(s:Int)
    }

    fun addChangeListener(l: StateChangedListener){

    }

    fun addEventListener(l: EventManger.EventLister){

    }
}