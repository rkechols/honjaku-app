package ss.virovitica.honjaku.di

import dagger.Module
import dagger.Provides
import ss.virovitica.honjaku.HonjakuApp
import ss.virovitica.honjaku.interactor.ITranslationInteractor
import ss.virovitica.honjaku.interactor.GlosbeInteractor
import ss.virovitica.honjaku.interactor.SpoofInteractor
import javax.inject.Singleton

@Module
class AppModule(private val app: HonjakuApp) {
    @Provides @Singleton
    internal fun provideNewsApp(): HonjakuApp = app
    @Provides @Singleton
    internal fun provideMainModule(): MainModule = MainModule()
    @Provides @Singleton
    internal fun provideSentenceModule(): SentenceModule = SentenceModule()
    @Provides @Singleton
    internal fun provideWordModule(): WordModule = WordModule()
    //TODO: add other activity/fragment modules
    //@Provides @Singleton
    //fun provideInteractor(interactor: GlosbeInteractor): ITranslationInteractor = interactor
    @Provides @Singleton
    fun provideInteractor(): ITranslationInteractor = SpoofInteractor() //TODO: return this to whichever interactor we need
}