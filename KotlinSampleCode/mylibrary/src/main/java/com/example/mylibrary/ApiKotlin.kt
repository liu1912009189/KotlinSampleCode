package com.example.mylibrary

import com.example.mylibrary.core.CoreApiProxyKotlin
import com.example.mylibrary.core.CoreApiWrapperKotlin

/**
 * Created by liule on 2020/11/16.
 *----2020/11/16-------liule----xxxxxxxxx--
 *
 *
 */
class ApiKotlin{
   private val coreApiWrapperKotlin = CoreApiWrapperKotlin()

   fun a(){
      coreApiWrapperKotlin.a()
   }
}