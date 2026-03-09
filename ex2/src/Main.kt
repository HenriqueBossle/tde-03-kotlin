//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

fun main() {
    val classe = Pessoa(nome = "Henrique", idade = 20).falar()
}

class Pessoa(val nome: String, val idade: Int){
    fun caminhar() {
        println("$nome Caminhando")
    }
    fun falar(){
        println("$nome Falando")
    }
}