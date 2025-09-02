package br.com.alugames.dados

import br.com.alugames.modelo.Periodo
import javax.persistence.*

@Entity
@Table (name = "aluguel")
class AluguelEntity(
    @ManyToOne
    val gamer: GamerEntity = GamerEntity(),
    @ManyToOne
    val jogo: JogoEntity = JogoEntity(),
    @Embedded
    val periodo: Periodo = Periodo()) {
    var valordoAlguel = 0.00
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id = 0

}