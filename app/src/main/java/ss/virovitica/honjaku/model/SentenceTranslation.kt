package ss.virovitica.honjaku.model

import io.realm.RealmList
import io.realm.RealmObject

open class SentenceTranslation: RealmObject() {
    val size
        get() = words.size
    private lateinit var words: RealmList<WordTranslation>
    operator fun get(index: Int) = words[index]
}