package ss.virovitica.honjaku.di

import dagger.Module
import dagger.Provides
import ss.virovitica.honjaku.HonjakuApp
import ss.virovitica.honjaku.interactor.ITranslationInteractor
import ss.virovitica.honjaku.interactor.TranslationInteractor
import javax.inject.Singleton

@Module
class AppModule(private val app: HonjakuApp) {
    @Provides @Singleton
    internal fun provideNewsApp(): HonjakuApp = app
    @Provides @Singleton
    internal fun provideMainModule(): MainModule = MainModule()
    @Provides @Singleton
    internal fun provideSentenceModule(): SentenceModule = SentenceModule()
    //TODO: add other activity modules
    @Provides @Singleton
    fun provideInteractor(interactor: TranslationInteractor): ITranslationInteractor = interactor
}