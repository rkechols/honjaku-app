package ss.virovitica.honjaku.di

import dagger.Module
import dagger.Provides
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import ss.virovitica.honjaku.net.GlosbeClient
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton

@Module
class NetModule {
    companion object {
        private const val GLOSBE_OK_CLIENT = "glosbeOkClient"
        const val GLOSBE_RETROFIT = "glosbeRetrofit"
    }

    @Provides @Singleton
    internal fun provideInterceptor(): HttpLoggingInterceptor {
        val interceptor = HttpLoggingInterceptor()
        interceptor.level = HttpLoggingInterceptor.Level.BODY
        return interceptor
    }

    @Provides @Singleton @Named(GLOSBE_OK_CLIENT)
    internal fun provideGlosbeOkClient(interceptor: HttpLoggingInterceptor): OkHttpClient =
        OkHttpClient.Builder().addInterceptor(interceptor)
            .readTimeout(GlosbeClient.TIMEOUT_SECONDS, TimeUnit.SECONDS).connectTimeout(GlosbeClient.TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .build()

    @Provides @Singleton @Named(GLOSBE_RETROFIT)
    internal fun provideGlosbeRetrofit(@Named(GLOSBE_OK_CLIENT) okHttpClient: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl(GlosbeClient.BASE_URL)
            .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create()).build() //uses Gson to interpret the response
}