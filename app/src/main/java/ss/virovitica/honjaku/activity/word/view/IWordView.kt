package ss.virovitica.honjaku.activity.word.view

import ss.virovitica.honjaku.model.WordTranslation
import ss.virovitica.honjaku.utility.IView

interface IWordView: IView {
    fun setWords(words: Array<WordTranslation>)
}