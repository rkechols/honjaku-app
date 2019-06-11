package ss.virovitica.honjaku.di

import dagger.Module
import dagger.android.ContributesAndroidInjector
import ss.virovitica.honjaku.activity.main.view.MainActivity

@Module
abstract class ActivityModule {
    @PerActivity
    @ContributesAndroidInjector(modules = [MainModule::class])
    internal abstract fun contributeMainActivity(): MainActivity
    //TODO: add other activities
}