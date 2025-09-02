package org.example.br.com.alugames.jogos

data class InfoJogo (val info: InfoApiShark) {
    override fun toString(): String {
        return info.toString()
    }
}