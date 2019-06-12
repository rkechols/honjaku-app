package ss.virovitica.honjaku.database

import ss.virovitica.honjaku.model.SentenceTranslation

class Database {
    companion object {
        fun saveToDatabase(sentenceTranslation: SentenceTranslation) = saveToRealm(sentenceTranslation)
        fun getSentenceTranslations() = getSentencesFromRealm()
        fun getSentenceByID(id: String) = getSentenceByIDFromRealm(id)
        fun getWordTranslations() = getWordsFromRealm()
        fun getWordByID(id: String) = getWordByIDFromRealm(id)
    }
}