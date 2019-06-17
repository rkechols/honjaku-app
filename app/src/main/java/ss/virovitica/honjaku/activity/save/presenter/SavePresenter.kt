package ss.virovitica.honjaku.activity.save.presenter

import ss.virovitica.honjaku.database.Database
import ss.virovitica.honjaku.model.SentenceTranslation
import ss.virovitica.honjaku.model.WordTranslation
import javax.inject.Inject

class SavePresenter @Inject constructor(): ISavePresenter {
    override fun getSentence(sentenceID: String): SentenceTranslation? {
        return Database.getSentenceByID(sentenceID)
    }

    override fun save(sentenceToSave: SentenceTranslation) {
        sentenceToSave.isCurrent = false
        Database.saveToDatabase(sentenceToSave)
    }

    override fun save(wordTranslation: WordTranslation) {
        Database.saveToDatabase(wordTranslation)
    }
}