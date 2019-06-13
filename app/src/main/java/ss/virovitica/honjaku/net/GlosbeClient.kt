package ss.virovitica.honjaku.net

import io.reactivex.Observable
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Query
import ss.virovitica.honjaku.di.NetModule.Companion.GLOSBE_RETROFIT
import ss.virovitica.honjaku.model.response.glosbe.GlosbeResponse
import javax.inject.Inject
import javax.inject.Named
import javax.inject.Singleton

@Singleton
class GlosbeClient @Inject constructor(@Named(GLOSBE_RETROFIT) private val retrofit: Retrofit): ApiClient<GlosbeResponse> {
    companion object {
        const val TIMEOUT_SECONDS: Long = 10
        const val BASE_URL = "https://glosbe.com/"
        private const val PATH = "gapi/translate"

        const val FROM = "from"
        const val DEST = "dest"
        const val PHRASE = "phrase"
        const val TM = "tm"
        const val FORMAT = "format"
        const val PRETTY = "pretty"

        const val TM_VAL = "true"
        const val FORMAT_VAL = "json"
        const val PRETTY_VAL = "true"
    }

    override fun getSentenceTranslation(fromLangCode: String, destLangCode: String, phrase: String): Observable<GlosbeResponse> {
        //build a client using retrofit, then get an Observable object from it
        return retrofit.create(RetrofitClient::class.java).getSentenceObservable(fromLangCode, destLangCode, phrase, TM_VAL, FORMAT_VAL, PRETTY_VAL)
    }

    private interface RetrofitClient {
        @GET(PATH)
        fun getSentenceObservable(@Query(FROM) from: String, @Query(DEST) dest: String, @Query(PHRASE) phrase: String, @Query(TM) tm: String, @Query(
            FORMAT) format: String, @Query(PRETTY) pretty: String): Observable<GlosbeResponse>
    }
}