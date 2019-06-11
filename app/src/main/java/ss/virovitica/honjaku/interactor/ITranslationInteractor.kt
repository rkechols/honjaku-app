package ss.virovitica.honjaku.interactor

import ss.virovitica.honjaku.model.SentenceTranslation
import ss.virovitica.honjaku.utility.Listener

interface ITranslationInteractor {
    fun fetchTranslation(toTranslate: String, fromLangCode: String, destLangCode: String, listener: Listener<SentenceTranslation>)
    fun unsubscribe()
}