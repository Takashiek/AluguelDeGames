package org.example.br.com.alugames.main

import br.com.alugames.modelo.Gamer
import br.com.alugames.servicos.API
import org.example.br.com.alugames.jogos.Jogo
import transformarEmIdade
import java.util.*
import kotlin.system.exitProcess

fun main() {
    val digita = Scanner(System.`in`)
    val gamer = Gamer.criarGamer(digita)
    println("Cadastro concluido. Dados do gamer:")
    println(gamer)
    println("Idade do gamer: " + gamer.dataNascimento?.transformarEmIdade())

    do {
        println("Digite o número do jogo: ")
        val busca = digita.nextLine()
        var meuJogo: Jogo? = null

        val resultado = runCatching {
            val buscaApi = API()
            val funApi = buscaApi.buscaJogo(busca)
            meuJogo = Jogo(funApi.info.title, funApi.info.thumb)
        }
        resultado.onFailure {
            println("Jogo inexistente. Tente outro ID.")
            exitProcess(1)
        }
        resultado.onSuccess {
            println(meuJogo?.titulo)
            println("\nDeseja adicionar desrição (S/N)?")
            val desc = digita.nextLine()
            if (desc.equals("s", ignoreCase = true)) {
                println("Digite a descrição personalizada.")
                val descPersonalizada = digita.nextLine()
                meuJogo?.descricao = descPersonalizada
            } else {
                meuJogo?.descricao = meuJogo?.titulo
            }
            gamer.jogosBuscados.add(meuJogo)
        }
        println("Deseja buscar um novo jogo? S/N")
        val resposta = digita.nextLine()

    } while (resposta.equals("s",ignoreCase = true))

    println("Jogos buscados: ")
    println(gamer.jogosBuscados)

    println("\nJogos ordenados por título: ")
    gamer.jogosBuscados.sortBy {
        it?.titulo
    }
    gamer.jogosBuscados.forEach {
        println("Título: "+ it?.titulo)
    }

    val jogosFiltrados = gamer.jogosBuscados.filter {
        it?.titulo?.contains("batman", ignoreCase = true) ?: false
    }
    println("\nJogos filtrados: ")
    println(jogosFiltrados)

    println("Deseja excluir algum jogo da lista original? (S/N)")
    val opcao = digita.nextLine()
    if(opcao.equals("s",true)){
        println(gamer.jogosBuscados)
        println("Informe a posição do jogo que deseja excluir: ")
        val posicao = digita.nextInt()
        gamer.jogosBuscados.removeAt(posicao+1)
    }
    println("\nLista atualizada: ")
    println(gamer.jogosBuscados)
    println("Busca finalizada com sucesso")
}