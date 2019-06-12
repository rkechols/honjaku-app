package ss.virovitica.honjaku.model

import io.realm.RealmList
import io.realm.RealmObject
import java.util.*

open class SentenceTranslation: RealmObject() {
    val size
        get() = words.size
    operator fun get(index: Int) = words[index]

    //members //TODO
    lateinit var words: RealmList<WordTranslation>
    var id = UUID.randomUUID().toString()
        private set
    var isCurrent: Boolean = false

    //functions

    fun toWordArray(): Array<WordTranslation> = words.toTypedArray()
}