package br.edu.utfpr.trabalhofinal.utils

import br.edu.utfpr.trabalhofinal.data.Conta
import br.edu.utfpr.trabalhofinal.data.TipoContaEnum
import java.math.BigDecimal
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

fun List<Conta>.calcularSaldo(): BigDecimal = map {
    if (it.paga) {
        if (it.tipo == TipoContaEnum.DESPESA) {
            it.valor.negate()
        } else {
            it.valor
        }
    } else {
        BigDecimal.ZERO
    }
}.sumOf { it }

fun List<Conta>.calcularProjecao(): BigDecimal = map {
    if (it.tipo == TipoContaEnum.DESPESA) it.valor.negate() else it.valor
}.sumOf { it }

fun BigDecimal.formatar(): String {
    val symbols = DecimalFormatSymbols(Locale("pt", "BR"))
    val formatter = DecimalFormat("R$ #,##0.00", symbols)
    return formatter.format(this)
}

fun LocalDate.formatar(): String {
    val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    return format(formatter)
}

/**
 * Converte string em formato brasileiro (30.000 ou 1.500,50) ou US (1500.50) para BigDecimal.
 * Aceita: "30.000", "1.500,50", "1500,50", "1500.50", "1500", "R$ 1.500,50"
 */
fun String.paraBigDecimalOuNull(): BigDecimal? {
    val s = trim().replace(" ", "").replace("R$", "").trim()
    if (s.isBlank()) return null
    return try {
        val temVirgula = s.contains(',')
        val temPonto = s.contains('.')
        val normalizado = when {
            temVirgula && temPonto -> s.replace(".", "").replace(",", ".")
            temVirgula -> s.replace(",", ".")
            temPonto -> {
                val partes = s.split(".")
                if (partes.size == 2 && partes[1].length in 1..2) s else s.replace(".", "")
            }
            else -> s
        }
        BigDecimal(normalizado)
    } catch (_: Exception) {
        null
    }
}

/** Formato brasileiro para exibição no campo de valor (sem R$): ex. 1.500,50 */
fun BigDecimal.formatarParaInput(): String {
    val symbols = DecimalFormatSymbols(Locale("pt", "BR"))
    val formatter = DecimalFormat("#,##0.00", symbols)
    return formatter.format(this)
}