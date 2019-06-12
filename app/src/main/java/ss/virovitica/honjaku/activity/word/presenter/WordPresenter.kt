package ss.virovitica.honjaku.activity.word.presenter

import ss.virovitica.honjaku.activity.word.view.IWordView
import ss.virovitica.honjaku.database.Database.Companion.getSentenceByID
import javax.inject.Inject

class WordPresenter @Inject constructor(private val view: IWordView): IWordPresenter {
    override fun fetchWords(sentenceID: String) {
        val sentence = getSentenceByID(sentenceID)
        if(sentence != null) view.setWords(sentence.toWordArray())
    }
}