package ss.virovitica.honjaku.model.response.glosbe

import ss.virovitica.honjaku.model.response.IResponse

data class GlosbeResponse(private val potato: String): IResponse {
    //TODO
    override fun toString(): String {
        return potato
    }
}