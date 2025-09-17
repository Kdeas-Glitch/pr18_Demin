package com.example.pr18_demin

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

    }

    fun onClick(view: View){

        val pref = getSharedPreferences("count", MODE_PRIVATE)
        var count =pref.getInt("counts",0)
        val ed = pref.edit()
        ed.putInt("counts",count+1)
        ed.apply()
            Snackbar.make(view,"Программирование на android studio",Snackbar.LENGTH_LONG).show()
    }
    fun onClickSec(view: View){
        val pref = getSharedPreferences("count", MODE_PRIVATE)
        var count =pref.getInt("counts",0)
        val ed = pref.edit()
        ed.putInt("counts",count+1)
        ed.apply()
        val snackbar = Snackbar.make(view,"Вы что-то изсенили",Snackbar.LENGTH_LONG);
        snackbar.setAction("Вернуть как было", View.OnClickListener(){

            Snackbar.make(view,"Все изменения были отменены!",Snackbar.LENGTH_LONG).show()
        })
        snackbar.show();

    }
    fun onClickTh(view: View){
        val pref = getSharedPreferences("count", MODE_PRIVATE)
        var count =pref.getInt("counts",0)
        val ed = pref.edit()
        ed.putInt("counts",count+1)
        ed.apply()
        val snackbar = Snackbar.make(view,"Хотите Узнать сколько раз вы клинкнули?",Snackbar.LENGTH_LONG);
        snackbar.setAction("ДА!", View.OnClickListener(){
            var count =pref.getInt("counts",0)
            Snackbar.make(view,"вы Кликнули: $count",Snackbar.LENGTH_LONG).show()
            val ed = pref.edit()
            ed.putInt("counts",count.toInt())
            ed.apply()
        })
        snackbar.show();

    }
}