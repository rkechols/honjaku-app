package ss.virovitica.honjaku.di

import dagger.Provides
import ss.virovitica.honjaku.HonjakuApp
import javax.inject.Singleton

class AppModule(private val app: HonjakuApp) {
    @Provides @Singleton
    internal fun provideNewsApp(): HonjakuApp = app
    @Provides @Singleton
    internal fun provideMainModule(): MainModule = MainModule()
    //TODO: add other activity modules (and fragment modules?)
}