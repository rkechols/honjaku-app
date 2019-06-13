package ss.virovitica.honjaku.model.response.google

import ss.virovitica.honjaku.model.response.IResponse

data class GoogleResponse(val data: TranslationList): IResponse

data class TranslationList(val translations: Array<TranslationUnit>) {
    override fun equals(other: Any?): Boolean { //generated code
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        other as TranslationList
        if (!translations.contentEquals(other.translations)) return false
        return true
    }
    override fun hashCode(): Int {
        return translations.contentHashCode()
    }
}

data class TranslationUnit(val translatedText: String)