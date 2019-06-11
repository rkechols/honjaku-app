package ss.virovitica.honjaku.model

import io.realm.RealmList
import io.realm.RealmObject

open class SentenceTranslation: RealmObject() {
    val size
        get() = words.size
    operator fun get(index: Int) = words[index]

    //members
    private lateinit var words: RealmList<WordTranslation>
    lateinit var id: String
        private set
    var isCurrent: Boolean = false
}