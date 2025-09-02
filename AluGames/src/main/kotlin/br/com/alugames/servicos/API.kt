package br.com.alugames.servicos

import br.com.alugames.modelo.Gamer
import br.com.alugames.modelo.InfoGamerJson
import br.com.alugames.modelo.InfoJogoJson
import br.com.alugames.utilitario.criaGamer
import br.com.alugames.utilitario.criaJogo
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import org.example.br.com.alugames.jogos.InfoJogo
import org.example.br.com.alugames.jogos.Jogo
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse.BodyHandlers

class API {

    private fun consomeDados(endereco: String): String{
        val client: HttpClient = HttpClient.newHttpClient()
        val request = HttpRequest.newBuilder()
            .uri(URI.create(endereco))
            .build()
        val response = client
            .send(request, BodyHandlers.ofString())

        return response.body()
    }

    fun buscaJogo(id: String) : InfoJogo {
        val endereco = "https://www.cheapshark.com/api/1.0/games?id=$id" //612 -> lego batman 174 -> nada
        val json = consomeDados(endereco)

        val gson = Gson()
        val meuInfoJogo = gson.fromJson(json, InfoJogo::class.java)  //desserialização
        return meuInfoJogo
    }

    fun buscaGamers() : List<Gamer> {
        val endereco = "https://raw.githubusercontent.com/jeniblodev/arquivosJson/main/gamers.json" //612 -> lego batman 174 -> nada
        val json = consomeDados(endereco)

        val gson = Gson()
        val meuGamerTipo = object : TypeToken<List<InfoGamerJson>>(){}.type
        val listaGamer: List<InfoGamerJson> = gson.fromJson(json, meuGamerTipo)
        val listaGamerConvertida = listaGamer.map{ infoGamerJson -> infoGamerJson.criaGamer() }
        return listaGamerConvertida
    }

    fun buscaJogoJson() : List<Jogo>{
        val endereco = "https://raw.githubusercontent.com/jeniblodev/arquivosJson/main/jogos.json"
        val json = consomeDados(endereco)

        val gson = Gson()
        val meuJogoTipo = object : TypeToken<List<InfoJogoJson>>(){}.type
        val listaJogo: List<InfoJogoJson> = gson.fromJson(json, meuJogoTipo)
        val listaJogoConvertida = listaJogo.map{ infoJogoJson -> infoJogoJson.criaJogo() }
        return listaJogoConvertida
    }
}