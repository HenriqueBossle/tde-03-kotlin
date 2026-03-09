//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
        val myClass = CharGenerator(min = 'A', max = 'z').generate()
        println(myClass)
    }

    class CharGenerator(var min: Char, var max: Char)  {
        fun generate() = (min..max).random()
    }
