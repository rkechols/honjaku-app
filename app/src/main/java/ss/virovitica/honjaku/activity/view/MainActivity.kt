package ss.virovitica.honjaku.activity.view

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import ss.virovitica.honjaku.R

class MainActivity : AppCompatActivity(), IMainActivity {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}
