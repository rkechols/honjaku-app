package ss.virovitica.honjaku.adapter

import android.content.Context
import android.support.v7.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import ss.virovitica.honjaku.R
import ss.virovitica.honjaku.di.PerActivity
import ss.virovitica.honjaku.model.WordTranslation
import javax.inject.Inject

@PerActivity
class SentenceRecyclerAdapter @Inject constructor(): RecyclerView.Adapter<SentenceRecyclerAdapter.WordHolder>() {
    var wordTranslationList = arrayOf<WordTranslation>()
        set(value) {
            field = value
            this.notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, index: Int): WordHolder =
        WordHolder(LayoutInflater.from(parent.context).inflate(R.layout.view_word_summary, parent, false))
    override fun getItemCount(): Int = wordTranslationList.size
    override fun onBindViewHolder(holder: WordHolder, index: Int) = holder.bind(index, wordTranslationList[index])

    class WordHolder(parent: View) : RecyclerView.ViewHolder(parent), View.OnClickListener {
        init { parent.setOnClickListener(this) }

        private lateinit var context: Context
        private var index: Int = -1

        internal fun bind(index: Int, wordTranslation: WordTranslation) {
            this.index = index
            context = itemView.context
            //TODO: fill views in the info from "wordTranslation"
        }

        override fun onClick(view: View) {
            //TODO
        }
    }
}