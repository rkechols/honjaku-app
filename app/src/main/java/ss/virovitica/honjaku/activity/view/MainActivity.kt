package ss.virovitica.honjaku.activity.view

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import kotlinx.android.synthetic.main.activity_main.*
import ss.virovitica.honjaku.R

class MainActivity : AppCompatActivity(), IMainActivity {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        //set up both spinners
        val inputSpinnerAdapter = ArrayAdapter.createFromResource(this, R.array.languagesArray, android.R.layout.simple_spinner_item)
        inputSpinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        inputLanguageSpinner.adapter = inputSpinnerAdapter
        val outputSpinnerAdapter = ArrayAdapter.createFromResource(this, R.array.languagesArray, android.R.layout.simple_spinner_item)
        outputSpinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        outputLanguageSpinner.adapter = outputSpinnerAdapter
        //set up listener for the imeOptions thing on the input EditText
        //TODO
    }
}
