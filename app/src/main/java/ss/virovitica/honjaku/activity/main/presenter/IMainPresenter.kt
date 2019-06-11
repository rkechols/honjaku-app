package ss.virovitica.honjaku.activity.main.presenter

interface IMainPresenter {
    fun fetchTranslation(toTranslate: String, fromLangIndex: Int, destLangIndex: Int)
}