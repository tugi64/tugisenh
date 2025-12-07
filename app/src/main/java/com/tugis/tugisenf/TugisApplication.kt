package com.tugis.tugisenf

import android.app.Application

/**
 * tugisENH - Elektrik Hesaplama Programı
 * Ana uygulama sınıfı
 */
class TugisApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        instance = this
    }

    companion object {
        lateinit var instance: TugisApplication
            private set
    }
}

