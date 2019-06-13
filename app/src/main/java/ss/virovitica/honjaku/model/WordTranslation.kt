package ss.virovitica.honjaku.model

import android.os.Parcel
import android.os.Parcelable
import io.realm.RealmList
import io.realm.RealmObject
import ss.virovitica.honjaku.model.response.microsoft.ResponseUnit
import ss.virovitica.honjaku.model.response.microsoft.TranslationUnit
import java.lang.StringBuilder
import java.util.*

open class WordTranslation(): RealmObject(), Parcelable {
    companion object {
        @JvmField
        internal val CREATOR: Parcelable.Creator<WordTranslation> = object: Parcelable.Creator<WordTranslation> { //for Parcelable
            override fun createFromParcel(parcel: Parcel): WordTranslation = WordTranslation(parcel)
            override fun newArray(size: Int): Array<WordTranslation?> = arrayOfNulls(size)
        }
    }

    var id: String? = UUID.randomUUID().toString()
        private set
    var normalizedSource: String? = null
        private set
    var displaySource: String? = null
        private set
    lateinit var translations: RealmList<TranslationUnit>
        private set

    constructor(responseUnit: ResponseUnit): this() {
        normalizedSource = responseUnit.normalizedSource
        displaySource = responseUnit.displaySource
        translations = RealmList()
        responseUnit.translations.toCollection(translations)
    }

    //functions

    fun prettyTranslationSummary(): String {
        val builder = StringBuilder()
        //TODO
        builder.append("THIS WILL BE A PRETTY SUMMARY\nYEP.\nBEAUTIFUL.")
        return builder.toString()
    }

    fun prettyTranslationDetail(): String {
        val builder = StringBuilder()
        //TODO
        builder.append("THIS WILL BE A PRETTY DETAIL\nGORGEOUS.")
        return builder.toString()
    }

    //***Parcelable***//

    protected constructor(parcel: Parcel): this() {
        id = parcel.readString()
        normalizedSource = parcel.readString()
        displaySource = parcel.readString()
        parcel.readTypedList(translations, TranslationUnit.CREATOR)
    }
    override fun describeContents() = 0
    override fun writeToParcel(dest: Parcel, flags: Int) {
        dest.writeString(id)
        dest.writeString(normalizedSource)
        dest.writeString(displaySource)
        dest.writeTypedList(translations)
    }
}