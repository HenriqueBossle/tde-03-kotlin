//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val firstName = People("Jeff", 62)
    val lastName = firstName.copy(name = "Jeff Bezos")

    println(lastName)
}

data class People(val name: String, val age: Int)
