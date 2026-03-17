package br.edu.utfpr.trabalhofinal.data

import android.content.Context
import br.edu.utfpr.trabalhofinal.data.local.AppDatabase
import br.edu.utfpr.trabalhofinal.data.local.ContaEntity

class ContaDatasource private constructor(private val db: AppDatabase) {

    private val dao = db.contaDao()
    private val contasObservers: MutableList<ContasObserver> = mutableListOf()

    companion object {
        @Volatile
        private var INSTANCE: ContaDatasource? = null

        fun init(context: Context) {
            if (INSTANCE == null) {
                synchronized(ContaDatasource::class.java) {
                    if (INSTANCE == null) {
                        INSTANCE = ContaDatasource(AppDatabase.create(context))
                    }
                }
            }
        }

        val instance: ContaDatasource
            get() = INSTANCE ?: error("ContaDatasource não inicializado. Chame ContaDatasource.init(context) no Application.")
    }

    fun registrarObserver(contasObserver: ContasObserver) {
        contasObservers.add(contasObserver)
    }

    fun removerObserver(contasObserver: ContasObserver) {
        contasObservers.remove(contasObserver)
    }

    private fun notificarObservers() {
        val lista = findAll()
        contasObservers.forEach { it.onUpdate(lista) }
    }

    fun salvar(conta: Conta): Conta {
        val entity = ContaEntity.fromConta(conta)
        val resultado = if (conta.id > 0) {
            dao.update(entity)
            conta
        } else {
            val id = dao.insert(entity).toInt()
            conta.copy(id = id)
        }
        notificarObservers()
        return resultado
    }

    fun remover(conta: Conta) {
        if (conta.id > 0) {
            dao.delete(ContaEntity.fromConta(conta))
            notificarObservers()
        }
    }

    fun findAll(): List<Conta> = dao.findAll().map { it.toConta() }

    fun findOne(id: Int): Conta? = dao.findById(id)?.toConta()
}
