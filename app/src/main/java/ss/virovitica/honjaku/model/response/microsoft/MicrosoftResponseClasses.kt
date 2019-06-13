package ss.virovitica.honjaku.model.response.microsoft

import ss.virovitica.honjaku.model.response.IResponse

class MicrosoftResponse: ArrayList<ResponseUnit>(), IResponse
data class ResponseUnit(val normalizedSource: String, val displaySource: String, val translations: Array<TranslationUnit>) {
    override fun equals(other: Any?): Boolean { //generated code
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        other as ResponseUnit
        if (normalizedSource != other.normalizedSource) return false
        if (displaySource != other.displaySource) return false
        if (!translations.contentEquals(other.translations)) return false
        return true
    }
    override fun hashCode(): Int { //generated code
        var result = normalizedSource.hashCode()
        result = 31 * result + displaySource.hashCode()
        result = 31 * result + translations.contentHashCode()
        return result
    }
}
data class TranslationUnit(val normalizedTarget: String, val displayTarget: String, val posTag: String,
                           val confidence: Float, val prefixWord: String, val backTranslations: Array<BackTranslation>) {
    override fun equals(other: Any?): Boolean { //generated code
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        other as TranslationUnit
        if (normalizedTarget != other.normalizedTarget) return false
        if (displayTarget != other.displayTarget) return false
        if (posTag != other.posTag) return false
        if (confidence != other.confidence) return false
        if (prefixWord != other.prefixWord) return false
        if (!backTranslations.contentEquals(other.backTranslations)) return false
        return true
    }
    override fun hashCode(): Int { //generated code
        var result = normalizedTarget.hashCode()
        result = 31 * result + displayTarget.hashCode()
        result = 31 * result + posTag.hashCode()
        result = 31 * result + confidence.hashCode()
        result = 31 * result + prefixWord.hashCode()
        result = 31 * result + backTranslations.contentHashCode()
        return result
    }
}
data class BackTranslation(val normalizedText: String, val displayText: String, val numExamples: Int, val frequencyCount: Int)