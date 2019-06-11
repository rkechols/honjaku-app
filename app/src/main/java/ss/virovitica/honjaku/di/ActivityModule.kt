package ss.virovitica.honjaku.di

import dagger.Module
import dagger.android.ContributesAndroidInjector
import ss.virovitica.honjaku.activity.main.view.MainActivity
import ss.virovitica.honjaku.activity.sentence.view.SentenceActivity

@Module
abstract class ActivityModule {
    @PerActivity
    @ContributesAndroidInjector(modules = [MainModule::class])
    internal abstract fun contributeMainActivity(): MainActivity
    @PerActivity
    @ContributesAndroidInjector(modules = [SentenceModule::class])
    internal abstract fun contributeSentenceActivity(): SentenceActivity
    //TODO: add other activities
}