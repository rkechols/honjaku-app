package ss.virovitica.honjaku.model.response

import ss.virovitica.honjaku.model.SentenceTranslation

class GoogleResponseMapper {
    companion object {
        fun responseToModel(response: GoogleResponse): SentenceTranslation {
            //TODO: map from response to SentenceTranslation
            return SentenceTranslation(response.toString())
        }
    }
}