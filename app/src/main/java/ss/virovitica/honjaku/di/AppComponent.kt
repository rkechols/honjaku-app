package ss.virovitica.honjaku.di

import dagger.Component
import ss.virovitica.honjaku.HonjakuApp
import javax.inject.Singleton

@Singleton
@Component //TODO: modules
interface AppComponent {
    fun inject(app: HonjakuApp)
}