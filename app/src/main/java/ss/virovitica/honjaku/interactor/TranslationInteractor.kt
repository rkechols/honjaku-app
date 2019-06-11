package ss.virovitica.honjaku.interactor

import android.util.Log
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.observers.DisposableObserver
import io.reactivex.schedulers.Schedulers
import ss.virovitica.honjaku.di.NetModule.Companion.GLOSBE_RETROFIT
import ss.virovitica.honjaku.model.GlosbeResponse
import ss.virovitica.honjaku.model.GlosbeResponseMapper.Companion.responseToModel
import ss.virovitica.honjaku.model.SentenceTranslation
import ss.virovitica.honjaku.net.GlosbeClient
import ss.virovitica.honjaku.utility.Listener
import javax.inject.Inject
import javax.inject.Named

class TranslationInteractor @Inject constructor(@Named(GLOSBE_RETROFIT) private val client: GlosbeClient): ITranslationInteractor {
    //members
    private var disposable: CompositeDisposable? = null

    //functions

    //***ITranslationInteractor***//

    override fun fetchTranslation(toTranslate: String, fromLangCode: String, destLangCode: String, listener: Listener<SentenceTranslation>) {
        disposable = CompositeDisposable()
        disposable?.add(
            client.getSentenceTranslation(fromLangCode, destLangCode, toTranslate)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribeWith(object : DisposableObserver<GlosbeResponse>() {
                    override fun onNext(response: GlosbeResponse) {
                        Log.i("TranslationInteractor", "translation successful")
                        listener.onSuccess(responseToModel(response))
                    }
                    override fun onError(e: Throwable) {
                        Log.e("TranslationInteractor", e.toString())
                        listener.onError()
                    }
                    override fun onComplete() {}
                })
        )
    }

    override fun unsubscribe() {
        if(disposable?.isDisposed == false) disposable?.dispose()
    }
}