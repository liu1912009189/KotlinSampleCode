package com.example.kotlin.highOrderFun04.eg

import java.io.File

/**
 * Created by liule on 2020/11/13.
 *----2020/11/13-------liule----xxxxxxxxx--
 *
 *
 */

interface Node{
    fun render():String
}

class StringNode(val content:String):Node{
    override fun render(): String {
        return content
    }

}

class BlockNode(val name:String):Node{
    override fun render(): String {
       return """<$name ${properties.map { "${it.key}='${it.value}'" }.joinToString(" ")}>${children.joinToString(""){it.render()}}</$name>"""
    }

    val children = ArrayList<Node>()//子节点集合
    val properties = HashMap<String,Any>()//属性集合

    //说明：operator 函数类型.invoke() => func()一样，String类型也可以重载invoke,任何类型都可以，重
    //载，
    operator fun String.invoke(block:BlockNode.()->Unit):BlockNode{
        val node = BlockNode(this)
        this@BlockNode.children += node
        node.block()
       return node
    }

    //重载
    operator fun String.invoke(value:Any){
        this@BlockNode.properties[this]= value
    }

    operator fun String.unaryPlus(){//一元前缀操作符重载
        val node = StringNode(this)
        this@BlockNode.children += node
    }

}

//html参数是一个lamba,之所以添加一个receiver，是因为head，body等子节点需要被添加到html子节点下
fun html(block:BlockNode.()->Unit): BlockNode {
    val html = BlockNode("html")
    html.block()
    return html
}
//同上，head块子节点需要被添加到head中
fun BlockNode.head(block:BlockNode.()->Unit): BlockNode {
    val head = BlockNode("head")
    head.block()
    this.children += head
    return head
}

fun BlockNode.body(block:BlockNode.()->Unit): BlockNode {
    val head = BlockNode("body")
    head.block()
    this.children += head
    return head
}


fun main() {

    val htmlContent = html {
        head {
            "meta" {
                "charset"("UTF-8")
            }
        }
        body {
            "div" {
                "style"(
                    """
                    width: 200px; 
                    height: 200px; 
                    line-height: 200px; 
                    background-color: #C9394A;
                    text-align: center
                    """.trimIndent()
                )
                "span" {
                    "style"(
                        """
                        color: white;
                        font-family: Microsoft YaHei
                        """.trimIndent()
                    )
                    +"Hello HTML DSL!!"
                }
            }
        }
    }.render()

    File("Kotlin.html").writeText(htmlContent)
}