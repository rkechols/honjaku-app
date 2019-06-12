package ss.virovitica.honjaku.activity.main.presenter

import org.jetbrains.anko.startActivity
import org.jetbrains.anko.toast
import ss.virovitica.honjaku.R
import ss.virovitica.honjaku.activity.main.view.IMainView
import ss.virovitica.honjaku.activity.sentence.view.SentenceActivity
import ss.virovitica.honjaku.activity.sentence.view.SentenceActivity.Companion.SENTENCE_ID_KEY
import ss.virovitica.honjaku.interactor.ITranslationInteractor
import ss.virovitica.honjaku.model.Languages.Companion.spinnerIndexToLangCode
import ss.virovitica.honjaku.model.SentenceTranslation
import ss.virovitica.honjaku.database.Database.Companion.saveToDatabase
import ss.virovitica.honjaku.utility.Listener
import javax.inject.Inject

class MainPresenter @Inject constructor(private val view: IMainView, private val translationInteractor: ITranslationInteractor): IMainPresenter, Listener<SentenceTranslation> {
    //functions

    //***IMainPresenter***//

    override fun fetchTranslation(toTranslate: String, fromLangIndex: Int, destLangIndex: Int) {
        translationInteractor.fetchTranslation(toTranslate, spinnerIndexToLangCode(fromLangIndex), spinnerIndexToLangCode(destLangIndex), this)
    }

    //***Listener***//

    override fun onSuccess(result: SentenceTranslation) {
        result.isCurrent = true
        saveToDatabase(result)
        view.ctx.startActivity<SentenceActivity>(SENTENCE_ID_KEY to result.id)
    }

    override fun onError() {
        view.ctx.toast(view.ctx.getString(R.string.translation_failed))
    }
}