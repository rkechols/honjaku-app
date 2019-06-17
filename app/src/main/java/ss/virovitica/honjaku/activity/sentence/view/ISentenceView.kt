package ss.virovitica.honjaku.activity.sentence.view

import ss.virovitica.honjaku.model.SentenceTranslation
import ss.virovitica.honjaku.utility.IView

interface ISentenceView: IView {
    fun setSentenceList(sentence: SentenceTranslation)
}