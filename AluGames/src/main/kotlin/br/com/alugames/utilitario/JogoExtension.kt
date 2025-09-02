package br.com.alugames.utilitario

import br.com.alugames.dados.JogoEntity
import br.com.alugames.modelo.InfoJogoJson
import org.example.br.com.alugames.jogos.Jogo

fun InfoJogoJson.criaJogo() : Jogo{
    return Jogo(this.titulo, this.capa, this.preco, this.descricao)
}

fun Jogo.toEntity(): JogoEntity{
    return JogoEntity(this.titulo, this.capa, this.preco, this.descricao, this.id)
}

fun JogoEntity.toModel(): Jogo{
    return Jogo(this.titulo, this.capa, this.preco, this.descricao, this.id)
}