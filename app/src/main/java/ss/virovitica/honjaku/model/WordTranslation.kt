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

    var translatedValue: String? = null
    var id: String? = UUID.randomUUID().toString()
        private set

    //***Parcelable***//

    protected constructor(parcel: Parcel): this() {
        translatedValue = parcel.readString()
        id = parcel.readString()
    }
    override fun describeContents() = 0
    override fun writeToParcel(dest: Parcel, flags: Int) {
        dest.writeString(translatedValue)
        dest.writeString(id)
    }
}