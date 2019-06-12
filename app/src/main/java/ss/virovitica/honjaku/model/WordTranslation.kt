package ss.virovitica.honjaku.model

import android.os.Parcel
import android.os.Parcelable
import io.realm.RealmObject
import java.util.*

open class WordTranslation(): RealmObject(), Parcelable {
    companion object {
        @JvmField
        internal val CREATOR: Parcelable.Creator<WordTranslation> = object: Parcelable.Creator<WordTranslation> { //for Parcelable
            override fun createFromParcel(parcel: Parcel): WordTranslation = WordTranslation(parcel)
            override fun newArray(size: Int): Array<WordTranslation?> = arrayOfNulls(size)
        }
    }

    //TODO: figure out what the response gives us
    var originalWord: String? = null //TODO: figure out if this should be mutable, private, etc
    var id: String? = UUID.randomUUID().toString()
        private set


    //***Parcelable***//

    protected constructor(parcel: Parcel): this() {
        originalWord = parcel.readString()
        id = parcel.readString()
    }
    override fun describeContents() = 0
    override fun writeToParcel(dest: Parcel, flags: Int) {
        dest.writeString(originalWord)
        dest.writeString(id)
    }
}