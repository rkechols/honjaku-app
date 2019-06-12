package ss.virovitica.honjaku.activity.sentence.presenter

import ss.virovitica.honjaku.activity.sentence.view.ISentenceView
import ss.virovitica.honjaku.database.Database
import javax.inject.Inject

class SentencePresenter @Inject constructor(private val view: ISentenceView): ISentencePresenter {
    //functions

    //***ISentencePresenter***//

    override fun fetchSentence(id: String) {
        val sentence = Database.getSentenceByID(id)
        if(sentence != null) view.setSentence(sentence)
    }
}