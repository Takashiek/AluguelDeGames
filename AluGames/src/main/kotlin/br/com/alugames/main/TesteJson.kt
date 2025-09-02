package br.com.alugames.main

import br.com.alugames.modelo.Periodo
import br.com.alugames.modelo.PlanoAssinatura
import br.com.alugames.servicos.API
import com.google.gson.GsonBuilder
import java.io.File
import java.time.LocalDate

fun main(){
    val API = API()
    val listaGamers = API.buscaGamers()
    val listaJogo = API.buscaJogoJson()


//    println(listaGamers)
//    println(listaJogo)

    val gamerCaroline = listaGamers.get(3)
    val jogoResidentVillage = listaJogo.get(10)
    val jogoSpider = listaJogo.get(13)
    val jogoTheLastOfUs = listaJogo.get(2)
    val jogoDandara = listaJogo.get(5)
    val jogoAssassins = listaJogo.get(4)
    val jogoCyber = listaJogo.get(6)
    val jogoGod = listaJogo.get(7)
    val jogoSkyrim = listaJogo.get(18)

//    println(gamerCaroline)
//    println(jogoResidentVillage)

    val periodo1 = Periodo(LocalDate.now(), LocalDate.now().plusDays(7))
    val periodo2 = Periodo(LocalDate.now(), LocalDate.now().plusDays(3))
    val periodo3 = Periodo(LocalDate.now(), LocalDate.now().plusDays(10))
    val periodo4 = Periodo(LocalDate.of(2023,8,2), LocalDate.of(2023,8,15))


//    gamerCaroline.alugaJogo(jogoResidentVillage, periodo1)
//    gamerCaroline.alugaJogo(jogoSpider, periodo2)
//    gamerCaroline.alugaJogo(jogoTheLastOfUs, periodo3)
//    gamerCaroline.alugaJogo(jogoSpider, periodo4)
//    println(gamerCaroline.jogosDoMes(7))

    val gamerCamila = listaGamers.get(5)
    gamerCamila.plano = PlanoAssinatura("PRATA", 9.90, 3, .15)

    gamerCamila.alugaJogo(jogoResidentVillage, periodo1)
    gamerCamila.alugaJogo(jogoSpider, periodo2)
    gamerCamila.alugaJogo(jogoTheLastOfUs, periodo3)
    gamerCamila.alugaJogo(jogoTheLastOfUs, periodo3)
    print(gamerCamila.jogosAlugados)

    gamerCamila.recomendar(7)
    gamerCamila.recomendar(10)
    gamerCamila.recomendar(8)

    println(gamerCamila)

    gamerCamila.alugaJogo(jogoResidentVillage, periodo1)
    println(gamerCamila.jogosAlugados)

    gamerCamila.recomendarJogo(jogoResidentVillage, 7)
    gamerCamila.recomendarJogo(jogoTheLastOfUs, 10)
    gamerCamila.recomendarJogo(jogoAssassins, 8)
    gamerCamila.recomendarJogo(jogoCyber,7)
    gamerCamila.recomendarJogo(jogoGod, 10)
    gamerCamila.recomendarJogo(jogoDandara, 8)
    gamerCamila.recomendarJogo(jogoSkyrim, 8)
    gamerCamila.recomendarJogo(jogoSpider,6)

    val gson = GsonBuilder().excludeFieldsWithoutExposeAnnotation().create()
    val serializacao = gson.toJson(gamerCamila.jogosRecomendados)
    println(serializacao)

    val arquivo = File("jogosRecomendados-${gamerCamila.nome}.json")
    arquivo.writeText(serializacao)
    println(arquivo.absolutePath)

    gamerCaroline.recomendarJogo(jogoResidentVillage, 8)
    gamerCaroline.recomendarJogo(jogoTheLastOfUs, 9)

    println("Recomendações da Camila")
    println(gamerCamila.jogosRecomendados)
    println("Recomendações da Caroline")
    println(gamerCaroline.jogosRecomendados)

    println(gamerCamila)

}