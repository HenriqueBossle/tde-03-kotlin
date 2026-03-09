//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
/*3 - Crie uma sealed class que tenha o nome result e
algumas classes que herdam da mesma, como Sucesso,
Error e Loading. Utilizar sintaxe apresentada em aula.*/

    exibir(Result.Loading())

}

sealed class Result{
    class Success : Result()
    class Error : Result()
    class Loading : Result()
}

fun exibir(state: Result){
    when(state){
        is Result.Error -> println("Error")
        is Result.Loading -> println("Loading")
        is Result.Success-> println("Success")
    }
}


