package com.knoux.artstudio

import android.app.Application
import com.knoux.artstudio.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class KnouxApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@KnouxApplication)
            modules(appModule)
        }
    }
}
