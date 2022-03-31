package com.example.kotlin

import com.example.kotlin.typeAdvance.State

/**
 * Created by liule on 2020/11/16.
 *----2020/11/16-------liule----xxxxxxxxx--
 *
 *
 */
class StateManager{
    interface StateChangedListener{
        fun onChanged(s:Int)
    }

    fun addChangeListener(l:StateChangedListener){

    }

    fun addEventListener(l:EventManger.EventLister){

    }
}