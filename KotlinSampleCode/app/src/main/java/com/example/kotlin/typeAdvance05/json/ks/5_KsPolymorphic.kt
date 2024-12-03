package com.example.kotlin.typeAdvance05.json.ks

/**
 * Created by liule on 8/6/24.
 *----8/6/24-------liule----xxxxxxxxx--
 *
 *
 */


import kotlinx.serialization.*
import kotlinx.serialization.json.*
import kotlinx.serialization.modules.*

@Serializable
sealed class Shape {
    @Serializable
    @SerialName("custom_circle")
    data class Circle(val radius: Double) : Shape()

    @Serializable
    @SerialName("custom_rectangle")
    data class Rectangle(val width: Double, val height: Double) : Shape()
}

@Serializable
data class Canvas(val shapes: List<Shape>)

fun main() {
    val module = SerializersModule {
        polymorphic(Shape::class) {
            subclass(Shape.Circle::class, Shape.Circle.serializer())
            subclass(Shape.Rectangle::class, Shape.Rectangle.serializer())
        }
    }

    val format = Json {
        serializersModule = module
//        classDiscriminator = "Classtype"
    }

    val canvas = Canvas(
        shapes = listOf(
            Shape.Circle(2.0),
            Shape.Rectangle(3.0, 4.0)
        )
    )
    val jsonString = format.encodeToString(listOf(
        Shape.Circle(2.0),
        Shape.Circle(2.0),
    ))
    println("Serialized: $jsonString")

    val jsonString2 = format.encodeToString(canvas)
    println("Serialized: $jsonString2")

    val decodedCanvas = format.decodeFromString<Canvas>(jsonString2)
    println("Deserialized: $decodedCanvas")
}
