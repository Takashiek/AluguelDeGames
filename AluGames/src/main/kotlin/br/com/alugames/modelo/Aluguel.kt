package br.com.alugames.modelo

import br.com.alugames.utilitario.formatoComDuasCasasDecimais
import org.example.br.com.alugames.jogos.Jogo

data class Aluguel(val gamer: Gamer,
                   val jogo: Jogo,
                   val periodo: Periodo){
    val valorDoAluguel = gamer.plano.obterValor(this)
    var id = 0

    override fun toString(): String {
        return "Aluguel do ${jogo.titulo} por ${gamer.nome} pelo valor R$(${valorDoAluguel.formatoComDuasCasasDecimais()})"
    }
}
