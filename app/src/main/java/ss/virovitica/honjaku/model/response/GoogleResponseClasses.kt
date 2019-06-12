package ss.virovitica.honjaku.model.response

data class GoogleResponse(private val translatedText: String): IResponse { //TODO
    override fun toString(): String {
        return translatedText
    }
}