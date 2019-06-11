package ss.virovitica.honjaku.activity.main.presenter

import ss.virovitica.honjaku.activity.main.view.IMainView
import ss.virovitica.honjaku.interactor.ITranslationInteractor
import ss.virovitica.honjaku.model.Languages.Companion.spinnerIndexToLangCode
import ss.virovitica.honjaku.model.SentenceTranslation
import ss.virovitica.honjaku.utility.Listener
import javax.inject.Inject

class MainPresenter @Inject constructor(private val view: IMainView, private val translationInteractor: ITranslationInteractor): IMainPresenter, Listener<SentenceTranslation> {
    //members

    //functions

    //***IMainPresenter***//

    override fun fetchTranslation(toTranslate: String, fromLangIndex: Int, destLangIndex: Int) {
        translationInteractor.fetchTranslation(toTranslate, spinnerIndexToLangCode(fromLangIndex), spinnerIndexToLangCode(destLangIndex), this)
    }

    //***Listener***//

    override fun onSuccess(result: SentenceTranslation) {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun onError() {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }
}