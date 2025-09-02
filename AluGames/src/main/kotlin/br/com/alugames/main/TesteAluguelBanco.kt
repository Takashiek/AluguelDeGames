package br.com.alugames.main

import br.com.alugames.dados.AluguelDAO
import br.com.alugames.dados.Banco
import br.com.alugames.dados.GamersDAO
import br.com.alugames.dados.JogosDAO
import br.com.alugames.modelo.Periodo

fun main(){
    val manager = Banco.getEntityManager()
    val jogoDao = JogosDAO(manager)
    val gamerDao = GamersDAO(manager)
    val aluguelDao = AluguelDAO(manager)

    val gamer = gamerDao.recuperarPeloId(1)
    val jogo = jogoDao.recuperarPeloId(1)
    val aluguel = gamer.alugaJogo(jogo, Periodo())

    aluguelDao.adicionar(aluguel)

    val listaAluguel = aluguelDao.getLista()
    println(listaAluguel)

    manager.close()
}