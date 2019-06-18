package ss.virovitica.honjaku.adapter

import android.content.Context
import android.support.annotation.StringRes
import android.support.v7.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import org.jetbrains.anko.startActivity
import ss.virovitica.honjaku.R
import ss.virovitica.honjaku.database.Database
import ss.virovitica.honjaku.model.SentenceTranslation
import ss.virovitica.honjaku.model.WordTranslation
import kotlinx.android.synthetic.main.view_section_header.view.*
import kotlinx.android.synthetic.main.view_sentence_summary.view.*
import kotlinx.android.synthetic.main.view_word_summary.view.*
import org.jetbrains.anko.toast
import ss.virovitica.honjaku.activity.sentence.view.SentenceActivity
import ss.virovitica.honjaku.activity.sentence.view.SentenceActivity.Companion.SENTENCE_SAVED_BOOL_KEY
import ss.virovitica.honjaku.activity.singleWord.view.SingleWordActivity

class SaveRecyclerAdapter(private val context: Context): RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    //members
    private lateinit var inflater: LayoutInflater
    private var savedSentences: List<SentenceTranslation> = ArrayList()
    private var savedWords: List<WordTranslation> = ArrayList()

    //constructor
    init {
        loadData()
    }

    //functions

    fun loadData() {
        savedSentences = Database.getSentenceTranslations()
        savedWords = Database.getWordTranslations()
        notifyItemRangeChanged(0, 2 + savedSentences.size + savedWords.size)
    }

    //***RecyclerView.Adapter***//

    override fun getItemViewType(index: Int) = index
    override fun onCreateViewHolder(parent: ViewGroup, index: Int): RecyclerView.ViewHolder {
        inflater = LayoutInflater.from(context)
        return if(index == 0 || index == savedSentences.size + 1) { //section title
            val view = inflater.inflate(R.layout.view_section_header, parent, false)
            TextViewHolder(view)
        } else if(index <= savedSentences.size) { //sentence
            val view = inflater.inflate(R.layout.view_sentence_summary, parent, false)
            SentenceViewHolder(view)
        } else { //word
            val view = inflater.inflate(R.layout.view_word_summary, parent, false)
            //view.headerText.textSize = context.resources.getDimension(R.dimen.normal_text)
            //view.summaryText.textSize = context.resources.getDimension(R.dimen.small_text) //TODO
            WordViewHolder(view)
        }
    }
    override fun getItemCount() = 2 + savedSentences.size + savedWords.size
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, index: Int) {
        if(holder is TextViewHolder) {
            if(index == 0) { //sentence section title
                holder.bind(R.string.saved_sentences)
            }
            else { //word section title
                holder.bind(R.string.saved_words)
            }
        }
        else if(holder is SentenceViewHolder) {
            if(index - 1 in 0 until savedSentences.size)
                holder.bind(savedSentences[index - 1])
        }
        else if(holder is WordViewHolder) {
            if(index - (2 + savedSentences.size) in 0 until savedWords.size)
                holder.bind(savedWords[index - (2 + savedSentences.size)])
        }
    }

    //ViewHolder child classes

    internal inner class TextViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        internal fun bind(@StringRes stringID: Int) {
            itemView.textView.text = context.getString(stringID)
        }
    }

    internal inner class SentenceViewHolder(itemView: View): RecyclerView.ViewHolder(itemView), View.OnClickListener {
        init { itemView.setOnClickListener(this) }
        private lateinit var sentence: SentenceTranslation
        internal fun bind(sentenceIn: SentenceTranslation) {
            sentence = sentenceIn
            itemView.originalSentence.text = sentenceIn.printOriginal()
            itemView.translatedSentence.text = sentenceIn.printSimple()
        }
        override fun onClick(v: View) {
            context.toast("CLICK ON SENTENCE")
            v.context.startActivity<SentenceActivity>(
                SentenceActivity.SENTENCE_ID_KEY to sentence.id, SENTENCE_SAVED_BOOL_KEY to true)
        }
    }

    internal inner class WordViewHolder(itemView: View): RecyclerView.ViewHolder(itemView), View.OnClickListener {
        init { itemView.setOnClickListener(this) }
        private lateinit var word: WordTranslation
        internal fun bind(wordIn: WordTranslation) {
            word = wordIn
            itemView.headerText.text = word.displaySource
            var summary = word.prettyTranslationSummary()
            if(summary.isEmpty()) {
                summary = context.getString(R.string.no_translation)
            }
            itemView.summaryText.text = summary
        }
        override fun onClick(v: View) {
            context.toast("CLICK ON WORD")
            v.context.startActivity<SingleWordActivity>(SingleWordActivity.KEY_WORD_ID to word.id)
        }
    }
}