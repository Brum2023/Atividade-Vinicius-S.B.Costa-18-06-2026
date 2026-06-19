class Produto(
    val Nome: String,
    val Preco: Double,
    val QuantidadedeEstoque: Int
)












{
    fun aplicardesconto(Produto: Double) {
        if (100 > Produto) {
            println("O $Produto está em conta")


        } else {
            Produto<100
            println("O $Produto está caro")
        }





    }
}
    fun main() {

        val p1 = Produto("arroz", 30.00, 1)
        val p2 = Produto("Televisão", 1200.0, 2)
        val p3 = Produto("Maça", 20.00, 8)
        println("Produto: ${p1.Nome} | Preco: R$ ${"%.2f".format(p1.Preco)} | Estoque: ${p1.QuantidadedeEstoque}")
        println("Produto: ${p2.Nome} | Preco: R$ ${"%.2f".format(p2.Preco)} | Estoque: ${p2.QuantidadedeEstoque}")
        println("Produto: ${p3.Nome} | Preco: R$ ${"%.2f".format(p3.Preco)} | Estoque: ${p3.QuantidadedeEstoque}")

    }














































































































































