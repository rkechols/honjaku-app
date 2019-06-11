package ss.virovitica.honjaku.di

import dagger.Module
import dagger.Provides
import ss.virovitica.honjaku.activity.sentence.presenter.ISentencePresenter
import ss.virovitica.honjaku.activity.sentence.presenter.SentencePresenter
import ss.virovitica.honjaku.activity.sentence.view.ISentenceView
import ss.virovitica.honjaku.activity.sentence.view.SentenceActivity

@Module
class SentenceModule {
    @Provides @PerActivity
    fun provideView(activity: SentenceActivity): ISentenceView = activity
    @Provides @PerActivity
    fun providePresenter(presenter: SentencePresenter): ISentencePresenter = presenter
}