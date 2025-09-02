package br.com.alugames.main

import br.com.alugames.modelo.Gamer

fun main() {
    var usuario1 = Gamer("Alm","alm@gmail.com")
    println(usuario1)

    var usuario2 = Gamer("Lyn","cel@gmail.com","10/10/1998" ,"CelicaFE")
    println(usuario2)

    usuario1.let {
        it.dataNascimento = "14/04/1995"
        it.usuario = "AlmFEGaiden"
    } .also {
        println(usuario1.idInterno)
    }
    println(usuario1)

}