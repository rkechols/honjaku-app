package ss.virovitica.honjaku.activity.main.presenter

import org.jetbrains.anko.startActivity
import org.jetbrains.anko.toast
import ss.virovitica.honjaku.R
import ss.virovitica.honjaku.activity.main.view.IMainView
import ss.virovitica.honjaku.activity.sentence.view.SentenceActivity
import ss.virovitica.honjaku.activity.sentence.view.SentenceActivity.Companion.SENTENCE_FULL_ID_KEY
import ss.virovitica.honjaku.activity.sentence.view.SentenceActivity.Companion.SENTENCE_TOKENIZED_ID_KEY
import ss.virovitica.honjaku.interactor.ITranslationInteractor
import ss.virovitica.honjaku.model.SentenceTranslation
import ss.virovitica.honjaku.database.Database.Companion.saveToDatabase
import ss.virovitica.honjaku.utility.DelegatesExt
import ss.virovitica.honjaku.utility.Listener
import javax.inject.Inject

class MainPresenter @Inject constructor(private val view: IMainView, private val translationInteractor: ITranslationInteractor): IMainPresenter, Listener<SentenceTranslation> {
    companion object {
        internal const val LANGUAGE_INDEX_PREFERENCE = "ss.virovitica.honjaku.activity.main.LANGUAGE_INDEX_PREFERENCE"
    }

    //members
    override var languageIndex: Int by DelegatesExt.intPreference(view.ctx, LANGUAGE_INDEX_PREFERENCE, 1)
    private var tokenizedID: String = ""
    private var fullID: String = ""
    private var errorState = false

    //functions

    //***IMainPresenter***//

    override fun fetchTranslation(toTranslate: String, fromLangIndex: Int, destLangIndex: Int) {
        translationInteractor.fetchTokenTranslation(toTranslate, fromLangIndex, destLangIndex, this)
        translationInteractor.fetchFullTranslation(toTranslate, fromLangIndex, destLangIndex, this)
    }

    //***Listener***//

    override fun onSuccess(result: SentenceTranslation) {
        result.isCurrent = true
        result.isTokenized = true
        saveToDatabase(result)
        tokenizedID = result.id
        attemptStartActivity()
    }

    override fun onSecondarySuccess(result: SentenceTranslation) {
        result.isCurrent = true
        result.isTokenized = false
        saveToDatabase(result)
        fullID = result.id
        attemptStartActivity()
    }

    override fun onError() {
        view.ctx.toast(view.ctx.getString(R.string.translation_failed))
        if(errorState || tokenizedID != "" || fullID != "") resetState() //we received the first already
        else errorState = true //this is the first
    }

    //***private***//

    private fun attemptStartActivity() {
        if(errorState) resetState() //the first was an error, second was success
        else if(tokenizedID != "" && fullID != ""){ //both succeeded
            view.ctx.startActivity<SentenceActivity>(SENTENCE_TOKENIZED_ID_KEY to tokenizedID, SENTENCE_FULL_ID_KEY to fullID)
            resetState()
        } //else would be if we've only just received the first success
    }

    private fun resetState() {
        tokenizedID = ""
        fullID = ""
        errorState = false
    }
}