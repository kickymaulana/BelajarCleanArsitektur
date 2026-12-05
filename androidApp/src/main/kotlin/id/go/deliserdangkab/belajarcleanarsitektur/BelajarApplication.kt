package id.go.deliserdangkab.belajarcleanarsitektur

import android.app.Application
import id.go.deliserdangkab.belajarcleanarsitektur.di.initKoin

class BelajarApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin()
    }
}