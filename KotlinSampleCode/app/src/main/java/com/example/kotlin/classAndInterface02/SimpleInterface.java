package com.example.kotlin.classAndInterface02;

/**
 * Created by liule on 12/5/23.
 * ----12/5/23-------liule----xxxxxxxxx--
 */
public interface SimpleInterface {
    public int a = 0;

    default int getA() { //默认接口不能有方法体
        return a;
    }



}

abstract class SimpleAbstractClass {
    public int a = 0;

     int getA() { //抽象类可以有方法体
        return this.a;
    }

}



