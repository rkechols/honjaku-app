package ss.virovitica.honjaku.model.response

data class GlosbeResponse(private val potato: String): IResponse {
    //TODO
    override fun toString(): String {
        return potato
    }
}