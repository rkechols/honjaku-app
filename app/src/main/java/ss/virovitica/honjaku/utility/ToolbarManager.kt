package ss.virovitica.honjaku.utility

import android.support.v7.graphics.drawable.DrawerArrowDrawable
import android.support.v7.widget.Toolbar
import org.jetbrains.anko.startActivity
import org.jetbrains.anko.toast
import ss.virovitica.honjaku.R
import ss.virovitica.honjaku.activity.save.view.SaveActivity

interface ToolbarManager {
    val toolbar: Toolbar

    var toolbarTitle: String
        get() = toolbar.title.toString()
        set(value){
            toolbar.title = value
        }

    fun initSaveToolbar(){
        toolbar.inflateMenu(R.menu.menu_save)
        toolbar.setOnMenuItemClickListener{
            when(it.itemId){
                R.id.action_save -> toolbar.ctx.startActivity<SaveActivity>()
                else -> toolbar.ctx.toast("Unknown option")
            }
            true
        }
    }

    fun initViewSavedToolbar(){
        toolbar.inflateMenu(R.menu.menu_view_saved)
        toolbar.setOnMenuItemClickListener{
            when(it.itemId){
                R.id.action_view_saved -> toolbar.ctx.startActivity<SaveActivity>()
                else -> toolbar.ctx.toast("Unknown option")
            }
            true
        }
    }

    fun enableHomeAsUp(up: () -> Unit) {
        toolbar.navigationIcon = createUpDrawable()
        toolbar.setNavigationOnClickListener { up() }
    }

    private fun createUpDrawable() = DrawerArrowDrawable(toolbar.ctx).apply { progress = 1f }
}