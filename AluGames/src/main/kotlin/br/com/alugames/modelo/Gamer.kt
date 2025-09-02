package br.com.alugames.modelo

import br.com.alugames.utilitario.formatoComDuasCasasDecimais
import org.example.br.com.alugames.jogos.Jogo
import java.util.*
import kotlin.random.Random

data class Gamer(var nome: String, var email: String): Recomendavel {
    var dataNascimento: String? = null
    var usuario: String? = null
    var id = 0
        set(value) {
            field = value
            if (idInterno.isNullOrBlank())
                criarIdInterno()
        }
    var idInterno: String? = null
        private set
    var plano: Plano = PlanoAvulso("BRONZE")
    val jogosBuscados: MutableList<Jogo?> = mutableListOf<Jogo?>()
    val jogosAlugados: MutableList<Aluguel> = mutableListOf<Aluguel>()
    private val listaNotas: MutableList<Int> = mutableListOf<Int>()
    val jogosRecomendados: MutableList<Jogo> = mutableListOf<Jogo>()

    override val media: Double
        get() = listaNotas.average().formatoComDuasCasasDecimais()

    override fun recomendar(nota: Int) {
        listaNotas.add(nota)
    }

    fun recomendarJogo(jogo: Jogo, nota: Int){
        jogo.recomendar(nota)
        jogosRecomendados.add(jogo)
    }

    constructor(nome: String, email: String, dataNascimento: String, usuario: String) :
            this(nome, email) {
        this.dataNascimento = dataNascimento
        this.usuario = usuario
        criarIdInterno()
    }

    constructor(nome: String, email: String, dataNascimento: String?, usuario: String?, id: Int = 0):
            this(nome,email){
        this.dataNascimento = dataNascimento
        this.usuario = usuario
        this.id = id
        criarIdInterno()
    }

    init {
        if (nome.isNullOrBlank()){
            throw IllegalArgumentException("Nome não pode estar vazio")
        }
        this.email = verificarEmail()
    }

    override fun toString(): String {
        return "Gamer: \n" +
                "nome: $nome \n" +
                "email: $email \n" +
                "dataNascimento: $dataNascimento \n" +
                "usuario: $usuario \n" +
                "idInterno: $idInterno \n" +
                "Reputação: $media \n" +
                "Id: $id \n" +
                "Plano: ${plano.tipo} \n"
    }

    fun criarIdInterno() {
        val numero = Random.nextInt(10000)
        val tag = String.format("%04d", numero)

        idInterno = "$usuario#$tag"
    }

    fun verificarEmail(): String {
        val regex = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")
        if (regex.matches(email)){
            return email
        } else {
            throw IllegalArgumentException("email invalido")
        }
    }

    fun alugaJogo(jogo: Jogo, periodo: Periodo): Aluguel{
        val aluguel=  Aluguel(this, jogo, periodo)
        jogosAlugados.add(aluguel)
        return aluguel
    }

    fun jogosDoMes(mes: Int): List<Jogo>{
        return jogosAlugados.filter{aluguel -> aluguel.periodo.dataInicial.monthValue == mes}.map { aluguel -> aluguel.jogo }
    }

    companion object {
        fun criarGamer(digita: Scanner): Gamer {
            println("Bem vindo ao AluGames! Vamos iniciar seu registro." +
                    "\nDigite seu nome.")
            val nome = digita.nextLine()
            println("Digite seu email.")
            val email = digita.nextLine()
            println("Deseja finalizar seu cadastro?" +
                    "\nSe sim digite S, se não digite N")
            val opcao = digita.nextLine()

            if(opcao.equals("s", true)){
                println("Digite sua data de nascimento")
                val nascimento = digita.nextLine()
                println("Digite o nome de usuário desejado")
                val usuario = digita.nextLine()

                return Gamer(nome, email, nascimento, usuario)
            } else{
                return Gamer(nome,email)
            }
        }
    }
}
