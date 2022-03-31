package com.example.mylibrary.core

import com.example.mylibrary.ApiKotlin
import com.example.mylibrary.core.CoreApiKotlin

/**
 * Created by liule on 2020/11/17.
 *----2020/11/17-------liule----xxxxxxxxx--
 *
 *接口代理:唯一要求就是要求代理对象api代替实现CoreApiKotlin接口,编译器会自动实现CoreApiproxyKotlin对应的接口
 * 我们只需要重写需要增强的接口就可以
 */
 internal class CoreApiProxyKotlin  constructor (private val api:CoreApiKotlin):CoreApiKotlin by api{

    override fun c() {
        api.c()
    }
}