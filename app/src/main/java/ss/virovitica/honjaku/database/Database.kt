package ss.virovitica.honjaku.database

import ss.virovitica.honjaku.model.SentenceTranslation
import ss.virovitica.honjaku.model.WordTranslation

class Database {
    companion object {
        fun saveToDatabase(sentenceTranslation: SentenceTranslation) = saveToRealm(sentenceTranslation)
        fun saveToDatabase(wordTranslation: WordTranslation) = saveToRealm(wordTranslation)
        fun getSentenceTranslations() = getSentencesFromRealm()
        fun getSentenceByID(id: String) = getSentenceByIDFromRealm(id)
        fun getWordTranslations() = getWordsFromRealm()
        fun getWordByID(id: String) = getWordByIDFromRealm(id)
    }
}