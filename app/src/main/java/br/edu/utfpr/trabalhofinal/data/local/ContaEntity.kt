package br.edu.utfpr.trabalhofinal.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import br.edu.utfpr.trabalhofinal.data.Conta
import br.edu.utfpr.trabalhofinal.data.TipoContaEnum
import java.math.BigDecimal
import java.time.LocalDate

@Entity(tableName = "contas")
data class ContaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val descricao: String = "",
    val data: String = "",
    val valor: String = "0",
    val paga: Boolean = false,
    val tipo: String = TipoContaEnum.DESPESA.name
) {
    fun toConta(): Conta = Conta(
        id = id,
        descricao = descricao,
        data = if (data.isNotBlank()) LocalDate.parse(data) else LocalDate.now(),
        valor = valor.toBigDecimalOrNull() ?: BigDecimal.ZERO,
        paga = paga,
        tipo = runCatching { TipoContaEnum.valueOf(tipo) }.getOrElse { TipoContaEnum.DESPESA }
    )

    companion object {
        fun fromConta(conta: Conta): ContaEntity = ContaEntity(
            id = conta.id,
            descricao = conta.descricao,
            data = conta.data.toString(),
            valor = conta.valor.toPlainString(),
            paga = conta.paga,
            tipo = conta.tipo.name
        )
    }
}
