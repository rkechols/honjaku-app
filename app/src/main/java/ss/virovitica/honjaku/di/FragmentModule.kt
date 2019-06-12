package ss.virovitica.honjaku.di

import dagger.Module
import dagger.android.ContributesAndroidInjector
import ss.virovitica.honjaku.fragment.WordFragment

@Module
abstract class FragmentModule {
    @PerFragment
    @ContributesAndroidInjector(modules = [WordFragmentModule::class])
    internal abstract fun contributeArticleFragment(): WordFragment
}
