package com.example.kotlin.highOrderFun04.eg

import java.io.File

/**
 * Created by liule on 2020/11/13.
 *----2020/11/13-------liule----xxxxxxxxx--
 *
 *
 */

interface Node {
    fun render(): String
}

class StringNode(val content: String) : Node {
    override fun render(): String {
        return content
    }

}

class BlockNode(val name: String) : Node {
    override fun render(): String {
        return """<$name ${
            properties.map { "${it.key}='${it.value}'" }.joinToString(" ")
        }>${children.joinToString("") { it.render() }}</$name>"""
    }

    val children = ArrayList<Node>()//子节点集合
    val properties = HashMap<String, Any>()//属性集合

    //说明：operator 函数类型.invoke() => func()一样，String类型也可以重载invoke,任何类型都可以，重
    //载，
    operator fun String.invoke(block: BlockNode.() -> Unit): BlockNode {
        val node = BlockNode(this)
        this@BlockNode.children += node// 这里需要指定this@BlockNode，否则会指向 this
        node.block()
        return node
    }

    //重载
    operator fun String.invoke(value: Any) {
        this@BlockNode.properties[this] = value
    }

    operator fun String.unaryPlus() {//一元前缀操作符重载
        val node = StringNode(this)
        this@BlockNode.children += node
    }

}

//错误写法， Kotlin 不支持嵌套类型声明的扩展函数，这里很巧妙的将 String.()扩展函数移动到 BlockNode中
//使其自动继承了BlockNode Receiver,也就是在 BlockNode域中可以使用String.()扩展函数
// operator fun BlockNode.String.invoke(block:BlockNode.()->Unit):BlockNode{
//    val node = BlockNode(this.name)
//    this.children += node
//    node.block()
//    return node
//}


//html参数是一个lamba,之所以添加一个receiver，是因为head，body等子节点需要被添加到html子节点下
// 这里 block方法是一个扩展函数，所以需要添加一个receiver，否则会报错
fun html(block: BlockNode.() -> Unit): BlockNode {
    val html = BlockNode("html")
//    block(html)//写法一
    html.block()//写法二 和 写法一一样 但推荐写法二
    return html
}

//同上，head块子节点需要被添加到head中
fun BlockNode.head(block: BlockNode.() -> Unit): BlockNode {
    val head = BlockNode("head")
    head.block()
    this.children += head
    return head
}

fun BlockNode.body(block: BlockNode.() -> Unit): BlockNode {
    val body = BlockNode("body")
    body.block()
    this.children += body
    return body
}

/**
 * <html>
 *   <head>
 *     <meta charset='UTF-8'></meta>
 *   </head>
 *   <body>
 *      <div style='width: 200px;
 *              height: 200px;
 *              line-height: 200px;
 *              background-color: #C9394A;
 *              text-align: center'>
 *                 <span style='color: white;font-family: Microsoft YaHei'>Hello HTML DSL!!</span>
 *       </div>
 *    </body>
 * </html>
 */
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