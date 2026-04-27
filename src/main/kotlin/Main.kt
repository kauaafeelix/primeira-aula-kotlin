package centroweg.weg

import java.util.*

fun mediaTemperatura(temperatura: List<Double>) : Double {
    var soma  = 0.0
    for (temp in temperatura){
        soma += temp
    }
    return soma / temperatura.size
}

fun emitirRelatorio (nomeMaquina: String, temperatura: Double, status: Int, velocidade: Double){
    val statusTexto = if (status == 1) "LIGADO" else "DESLIGADO"
    val situacaoMaquina = when{
        temperatura < 60          -> "NORMAL"
        temperatura in 60.0..80.0 -> "ATENÇÃO"
        else                      -> "CRÍTICO"
    }

    println("""
        
        | === RELATÓRIO DA MÁQUINA == |
        Nome: $nomeMaquina
        Status: $statusTexto
        Temperatura: $temperatura °C - $situacaoMaquina
        Velocidade: $velocidade RPM
        ===============================
    """.trimIndent())


}
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    val input = Scanner(System.`in`)

    println("==== Seja bem vindo ao sistema ====\n")

    println("Digite o nome da máquina: ")
    var nomeMaquina = input.nextLine()

    println("Digite a temperatura: ")
    var temperatura = input.nextDouble()

    println("Digite o status: (1 - LIGADO / 2 - DESLIGADO) ")
    var status = input.nextInt()

    println("Digite a velocidade: ")
    var velocidade = input.nextDouble()

    emitirRelatorio(nomeMaquina, temperatura, status, velocidade)

    var sensor: String? = null
    println("\nSensor: ${sensor ?: "Sensor não disponível"}")

}