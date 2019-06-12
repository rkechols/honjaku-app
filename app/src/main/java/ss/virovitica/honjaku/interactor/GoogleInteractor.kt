package ss.virovitica.honjaku.interactor

import android.util.Log
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.observers.DisposableObserver
import io.reactivex.schedulers.Schedulers
import ss.virovitica.honjaku.model.Languages
import ss.virovitica.honjaku.model.Languages.Companion.spinnerIndexToLangCode1
import ss.virovitica.honjaku.model.SentenceTranslation
import ss.virovitica.honjaku.model.response.GoogleResponse
import ss.virovitica.honjaku.model.response.GoogleResponseMapper.Companion.responseToModel
import ss.virovitica.honjaku.net.GoogleClient
import ss.virovitica.honjaku.utility.Listener
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GoogleInteractor @Inject constructor(private val client: GoogleClient): ITranslationInteractor {
    //members
    private var disposable: CompositeDisposable? = null

    //functions

    //***ITranslationInteractor***//

    override fun fetchTranslation(toTranslate: String, fromLangIndex: Int, destLangIndex: Int, listener: Listener<SentenceTranslation>) {
        disposable = CompositeDisposable()
        disposable?.add(
            client.getSentenceTranslation(spinnerIndexToLangCode1(fromLangIndex), spinnerIndexToLangCode1(destLangIndex), toTranslate)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribeWith(object : DisposableObserver<GoogleResponse>() {
                    override fun onNext(response: GoogleResponse) {
                        Log.i("TranslationInteractor", "translation successful")
                        listener.onSuccess(responseToModel(response))
                        //listener.onSuccess(SentenceTranslation(response.toString()))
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