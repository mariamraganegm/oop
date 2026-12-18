package geometric_oop

open class GeometricObject(var color: String = "white", var filled: Boolean = false) {
    constructor() : this("white", false)

    override fun toString(): String = "color: $color, filled: $filled"
}

class Triangle(
    var side1: Double = 1.0,
    var side2: Double = 1.0,
    var side3: Double = 1.0,
    color: String = "white",
    filled: Boolean = false
) : GeometricObject(color, filled) {

    fun getPerimeter(): Double = side1 + side2 + side3

    fun getArea(): Double {
        val s = getPerimeter() / 2.0
        return kotlin.math.sqrt(s * (s - side1) * (s - side2) * (s - side3))
    }

    override fun toString(): String =
        "Triangle: side1 = $side1, side2 = $side2, side3 = $side3, ${super.toString()}"
}

class Rectangle(
    var width: Double = 1.0,
    var height: Double = 1.0,
    color: String = "white",
    filled: Boolean = false
) : GeometricObject(color, filled) {

    fun getArea(): Double = width * height

    fun getPerimeter(): Double = 2.0 * (width + height)

    override fun toString(): String =
        "Rectangle: height = $height, width = $width, ${super.toString()}"
}

fun main() {
    val t = Triangle(3.0, 4.0, 5.0, "red", true)
    println(t)
    println("Perimeter: ${t.getPerimeter()}")
    println("Area: ${t.getArea()}")

    val r = Rectangle(4.0, 5.0, "blue", false)
    println(r)
    println("Perimeter: ${r.getPerimeter()}")
    println("Area: ${r.getArea()}")
}
