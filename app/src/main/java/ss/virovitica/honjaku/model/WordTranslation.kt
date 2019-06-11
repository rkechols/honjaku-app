package ss.virovitica.honjaku.model

import android.os.Parcel
import android.os.Parcelable
import io.realm.RealmObject

open class WordTranslation(): RealmObject(), Parcelable {
    companion object {
        @JvmField //for Parcelable
        internal val CREATOR: Parcelable.Creator<WordTranslation> = object: Parcelable.Creator<WordTranslation> {
            override fun createFromParcel(parcel: Parcel): WordTranslation = WordTranslation(parcel)
            override fun newArray(size: Int): Array<WordTranslation?> = arrayOfNulls(size)
        }
    }

    //members
    //TODO
    var originalWord: String? = null
        private set

    //functions

    //***Parcelable***//

    protected constructor(parcel: Parcel): this() {
        originalWord = parcel.readString()
        /*title = parcel.readString()
        description = parcel.readString()
        url = parcel.readString()
        urlToImage = parcel.readString()
        publishedAt = parcel.readString()*/
    }

    override fun writeToParcel(dest: Parcel, flags: Int) {
        dest.writeString(originalWord)
        /*dest.writeString(title)
        dest.writeString(description)
        dest.writeString(url)
        dest.writeString(urlToImage)
        dest.writeString(publishedAt)*/
    }

    override fun describeContents() = 0
}