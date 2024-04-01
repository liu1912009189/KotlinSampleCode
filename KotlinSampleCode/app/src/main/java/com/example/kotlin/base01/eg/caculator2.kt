package com.example.kotlin.base01.eg

/**
 * Created by liule on 2020/7/25.
 *----2020/7/25-------liule----xxxxxxxxx--
 *
 *
 */
fun main(vararg args:String){
    if(args.size < 3){
        showTip()
        return
    }

    try {
        val operateFun = operate2(args[1])
        printResult(
            args[0].toInt(),
            operateFun,
            args[2].toInt()
        )
    } catch (e: Exception) {
        println("invalid args")
    }

}

fun operate2(arg:String): ((Int, Int) -> Int)? {
    val opMap = mapOf(
        "+" to ::operaterPlus,
        "-" to ::operaterReduce,
        "*" to ::operateMutiply,
        "/" to ::operateDivide
    )
    return opMap[arg]
}
