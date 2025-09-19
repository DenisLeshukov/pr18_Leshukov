package com.bignerdranch.android.prakt18_leshukov

import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.google.android.material.snackbar.Snackbar
import androidx.core.content.edit


class MainActivity : AppCompatActivity() {

    public var PREFS_FILE = "Users"
    public var PREF_NAME_COUNTER = "Count"
    private val counter: SharedPreferences by lazy{
        getSharedPreferences(PREFS_FILE, MODE_PRIVATE)
    }

    private var count = 0;
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        count = counter.getInt(PREF_NAME_COUNTER,0)
    }

    fun ClickFirst(view: View) {
        Snackbar.make(view,"Вы нажали кнопку",Snackbar.LENGTH_LONG).show()
    }
    fun ClickSecond(view: View) {
        var second = Snackbar.make(view,"Вы нажали кнопку, вернитесь",Snackbar.LENGTH_SHORT)

        second.setAction("Вернуться", View.OnClickListener {

            Snackbar.make(view,"Вы вернулись" ,Snackbar.LENGTH_LONG).show()
        })
        second.show()
    }

    fun ClickThird(view: View) {
        count++
        saveData()
        


        Snackbar.make(view,"Вы нажали кнопку $count раз",Snackbar.LENGTH_LONG).show()

    }



    fun saveData()
    {
        counter.edit(){
            putInt(PREF_NAME_COUNTER,count)
        }
    }
}




