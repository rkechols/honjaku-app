package ss.virovitica.honjaku.net

import io.reactivex.Observable
import okhttp3.MediaType
import okhttp3.RequestBody
import ss.virovitica.honjaku.model.response.google.GoogleResponse
import javax.inject.Inject
import javax.inject.Singleton
import retrofit2.Retrofit
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import ss.virovitica.honjaku.di.NetModule.Companion.GOOGLE_RETROFIT
import ss.virovitica.honjaku.utility.writeGoogleRequestJson
import javax.inject.Named

@Singleton
class GoogleClient @Inject constructor(@Named(GOOGLE_RETROFIT) private val retrofit: Retrofit): ApiClient<GoogleResponse> {
    companion object {
        const val TIMEOUT_SECONDS: Long = 10
        const val BASE_URL = "https://translation.googleapis.com/"
        private const val PATH = "language/translate/v2"
        private const val API_KEY = "key"
        private const val API_KEY_VAL = "AIzaSyABumQZateAbQcTswqbqozado0tUGRknWE"
    }

    override fun getSentenceTranslation(fromLangCode: String, destLangCode: String, phrase: String): Observable<GoogleResponse> {
        //build a client using retrofit, then get an Observable object from it
        return retrofit.create(RetrofitClient::class.java).getSentenceObservable(API_KEY_VAL, RequestBody.create(
            MediaType.parse("text/plain"), writeGoogleRequestJson(fromLangCode, destLangCode, phrase)))
    }

    private interface RetrofitClient {
        @POST(PATH)
        fun getSentenceObservable(@Query(API_KEY) apiKey: String, @Body jsonRequestBody: RequestBody): Observable<GoogleResponse>
    }
}