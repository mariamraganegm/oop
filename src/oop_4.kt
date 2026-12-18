abstract class Shape(var color: String) {
    abstract fun getArea(): Double
    abstract override fun toString(): String
}

class Rectangle(var length: Int, var width: Int, color: String) : Shape(color) {
    override fun getArea(): Double {
        return (length * width).toDouble()
    }

    override fun toString(): String {
        return "Rectangle: length = $length, width = $width, color = $color"
    }
}

class Triangle(var base: Int, var height: Int, color: String) : Shape(color) {
    override fun getArea(): Double {
        return 0.5 * base * height
    }

    override fun toString(): String {
        return "Triangle: base = $base, height = $height, color = $color"
    }
}


fun main() {
    val shapes: List<Shape> = listOf(
        Rectangle(4, 5, "red"),
        Triangle(4, 6, "blue")
    )

    for (shape in shapes) {
        println(shape)
        println("Area = ${shape.getArea()}")
    }
}