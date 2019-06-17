package ss.virovitica.honjaku.activity.save.view

import android.content.Context
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.support.v7.widget.DividerItemDecoration
import android.support.v7.widget.LinearLayoutManager
import android.support.v7.widget.Toolbar
import dagger.android.AndroidInjection
import org.jetbrains.anko.find
import ss.virovitica.honjaku.R
import ss.virovitica.honjaku.activity.save.presenter.ISavePresenter
import ss.virovitica.honjaku.adapter.SentenceRecyclerAdapter
import ss.virovitica.honjaku.utility.ToolbarManager
import javax.inject.Inject

class SaveActivity: AppCompatActivity(), ISaveView, ToolbarManager {
    //members
    override val ctx: Context
        get() = this
    override val toolbar: Toolbar by lazy { find<Toolbar>(R.id.toolbar) }
    private lateinit var presenter: ISavePresenter
    private lateinit var adapter: SentenceRecyclerAdapter

    @Inject
    internal fun inject(presenterIn: ISavePresenter, adapterIn: SentenceRecyclerAdapter) {
        presenter = presenterIn
        adapter = adapterIn
    }

    //***AppCompatActivity***//

    override fun onCreate(savedInstanceState: Bundle?) {
        AndroidInjection.inject(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_save)
        //set up the toolbar
        //initSaveToolbar() //what happens if I don't initialize the toolbar?
        enableHomeAsUp { onBackPressed() }
        toolbarTitle = getString(R.string.saved_title)
        //set up the RecyclerView
        /*sentenceRecycler.layoutManager = LinearLayoutManager(this)
        sentenceRecycler.addItemDecoration(DividerItemDecoration(sentenceRecycler.context, DividerItemDecoration.VERTICAL))
        sentenceRecycler.adapter = adapter*/
        //TODO: load the save translations
    }
}