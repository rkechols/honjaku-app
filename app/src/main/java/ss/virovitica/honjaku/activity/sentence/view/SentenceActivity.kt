package ss.virovitica.honjaku.activity.sentence.view

import android.content.Context
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.support.v7.widget.DividerItemDecoration
import android.support.v7.widget.LinearLayoutManager
import android.support.v7.widget.Toolbar
import dagger.android.AndroidInjection
import kotlinx.android.synthetic.main.activity_sentence.*
import org.jetbrains.anko.find
import ss.virovitica.honjaku.R
import ss.virovitica.honjaku.activity.sentence.presenter.ISentencePresenter
import ss.virovitica.honjaku.adapter.SentenceRecyclerAdapter
import ss.virovitica.honjaku.model.SentenceTranslation
import ss.virovitica.honjaku.utility.ToolbarManager
import javax.inject.Inject

class SentenceActivity: AppCompatActivity(), ISentenceView, ToolbarManager {
    companion object {
        const val SENTENCE_TOKENIZED_ID_KEY = "ss.virovitica.honjaku.activity.sentence.view.SentenceActivity.SENTENCE_TOKENIZED_ID_KEY"
        const val SENTENCE_FULL_ID_KEY = "ss.virovitica.honjaku.activity.sentence.view.SentenceActivity.SENTENCE_FULL_ID_KEY"
    }
    //members
    override val ctx: Context
        get() = this
    override val toolbar: Toolbar by lazy { find<Toolbar>(R.id.toolbar) }
    private lateinit var presenter: ISentencePresenter
    private lateinit var adapter: SentenceRecyclerAdapter

    //functions

    @Inject
    fun inject(presenter: ISentencePresenter, adapter: SentenceRecyclerAdapter) {
        this.presenter = presenter
        this.adapter = adapter
    }

    //***AppCompatActivity***//

    override fun onCreate(savedInstanceState: Bundle?) {
        AndroidInjection.inject(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sentence)
        //set up the toolbar
        initSaveToolbar()
        enableHomeAsUp { onBackPressed() }
        toolbarTitle = resources.getStringArray(R.array.languagesArray)[presenter.languageIndex]
        //set up the RecyclerView
        sentenceRecycler.layoutManager = LinearLayoutManager(this)
        sentenceRecycler.addItemDecoration(DividerItemDecoration(sentenceRecycler.context, DividerItemDecoration.VERTICAL))
        sentenceRecycler.adapter = adapter
        //pull the SentenceTranslation id from the Intent
        val sentenceID = intent.getStringExtra(SENTENCE_TOKENIZED_ID_KEY)
        //send a request to database to pull the appropriate sentence
        if(sentenceID != null) presenter.fetchSentence(sentenceID)
    }

    //***ISentenceView***//

    override fun setSentence(sentence: SentenceTranslation) {
        adapter.sentence = sentence
    }
}