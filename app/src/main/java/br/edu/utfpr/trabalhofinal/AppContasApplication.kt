package br.edu.utfpr.trabalhofinal

import android.app.Application
import br.edu.utfpr.trabalhofinal.data.ContaDatasource

class AppContasApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        ContaDatasource.init(applicationContext)
    }
}
