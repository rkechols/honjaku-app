package ss.virovitica.honjaku.interactor

import io.realm.RealmList
import ss.virovitica.honjaku.model.Languages.Companion.spinnerIndexToLangCode3
import ss.virovitica.honjaku.model.SentenceTranslation
import ss.virovitica.honjaku.model.WordTranslation
import ss.virovitica.honjaku.utility.Listener
import java.util.*
import javax.inject.Singleton

@Singleton
class SpoofInteractor: ITranslationInteractor {
    override fun fetchTranslation(toTranslate: String, fromLangIndex: Int, destLangIndex: Int, listener: Listener<SentenceTranslation>) {
        val scanner = Scanner(toTranslate)
        val list: RealmList<WordTranslation> = RealmList()
        var count = 0
        while(scanner.hasNext()) {
            val word = WordTranslation()
            word.translatedValue = scanner.next() + count++.toString() + spinnerIndexToLangCode3(destLangIndex)
            list.add(word)
        }
        val sentence = SentenceTranslation(UUID.randomUUID().toString())
        sentence.words = list
        listener.onSuccess(sentence)
    }

    override fun unsubscribe() {}
}