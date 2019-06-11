package ss.virovitica.honjaku.utility

import ss.virovitica.honjaku.model.SentenceTranslation

class Database {
    companion object {
        fun saveToDatabase(sentenceTranslation: SentenceTranslation) {
            saveToRealm(sentenceTranslation)
        }
        fun getSentenceTranslations() = getSentencesFromRealm()
        fun getWordTranslations() = getWordsFromRealm()
    }
}