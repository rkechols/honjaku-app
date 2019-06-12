package ss.virovitica.honjaku.interactor

import android.util.Log
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.observers.DisposableObserver
import io.reactivex.schedulers.Schedulers
import ss.virovitica.honjaku.model.Languages
import ss.virovitica.honjaku.model.Languages.Companion.spinnerIndexToLangCode3
import ss.virovitica.honjaku.model.SentenceTranslation
import ss.virovitica.honjaku.model.response.GlosbeResponse
import ss.virovitica.honjaku.model.response.GlosbeResponseMapper.Companion.responseToModel
import ss.virovitica.honjaku.net.GlosbeClient
import ss.virovitica.honjaku.utility.Listener
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GlosbeInteractor @Inject constructor(private val client: GlosbeClient): ITranslationInteractor {
    //members
    private var disposable: CompositeDisposable? = null

    //functions

    //***ITranslationInteractor***//

    override fun fetchTranslation(toTranslate: String, fromLangIndex: Int, destLangIndex: Int, listener: Listener<SentenceTranslation>) {
        disposable = CompositeDisposable()
        disposable?.add(
            client.getSentenceTranslation(spinnerIndexToLangCode3(fromLangIndex), spinnerIndexToLangCode3(destLangIndex), toTranslate)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribeWith(object : DisposableObserver<GlosbeResponse>() {
                    override fun onNext(response: GlosbeResponse) {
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