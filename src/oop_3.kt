open class Person(var name: String, var address: String) {
    override fun toString(): String {
        return "$name($address)"
    }
}
class Student(name: String, address: String) : Person(name, address) {
    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()
    val grades: MutableList<Int> = mutableListOf()

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades() {
        for ((index, course) in courses.withIndex()) {
            println("$index - $course: ${grades[index]}")
        }
    }


    fun getAverageGrade(): Double {
        if (grades.isEmpty()) return 0.0
        return grades.average()
    }

    override fun toString(): String {
        return "Student: ${super.toString()}"
    }
}
class Teacher(name: String, address: String) : Person(name, address) {
    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()

    fun addCourse(course: String): Boolean {
        if (courses.contains(course)) {
            return false
        }
        courses.add(course)
        numCourses++
        return true
    }

    fun removeCourse(course: String): Boolean {
        if (!courses.contains(course)) {
            return false
        }
        courses.remove(course)
        numCourses--
        return true
    }

    override fun toString(): String {
        return "Teacher: ${super.toString()}"
    }
}
fun main() {
    val s = Student("Maryam", "cairo")
    s.addCourseGrade("Math", 90)
    s.addCourseGrade("English", 85)
    println(s)
    s.printGrades()
    println("Average: ${s.getAverageGrade()}")

    val t = Teacher("Mona", "giza")
    println(t.addCourse("Math"))
    println(t.removeCourse("English"))
    println(t)
}