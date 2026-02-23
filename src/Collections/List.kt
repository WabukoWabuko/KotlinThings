package Collections

val readOnlyShapes = listOf("triangle", "Square", "Circle")
val shapes: MutableList<String> = mutableListOf("triangle", "Square", "Circle")
// creating readonly list
val shapes2: List<String> = shapes
fun main(){
    // shapes.add("Rhombus")
//    shapes.removeAt(0)
    println(shapes)
}

