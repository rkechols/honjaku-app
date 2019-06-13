package ss.virovitica.honjaku.model.response.google

import io.realm.RealmList
import ss.virovitica.honjaku.model.SentenceTranslation
import ss.virovitica.honjaku.model.WordTranslation
import java.util.*

class GoogleResponseMapper {
    companion object {
        fun responseToModel(response: GoogleResponse): SentenceTranslation {
            val list = RealmList<WordTranslation>()
            response.data.translations.filter { it.translatedText != "" }.forEach {
                val word = WordTranslation()
                word.translatedValue = it.translatedText.toLowerCase()
                list.add(word)
            }
            val sentence = SentenceTranslation(UUID.randomUUID().toString())
            sentence.words = list
            return sentence
        }
    }
}