package com.example.utilityhub;
import android.app.*;import android.os.*;import android.content.*;import android.view.*;import android.widget.*;
public class MainActivity extends Activity{
 @Override public void onCreate(Bundle b){super.onCreate(b);LinearLayout r=Ui.root(this,"Utility Hub");r.addView(Ui.text(this,"Інструменти для щоденних завдань",15,false));Ui.space(r,this,26);Button currency=Ui.button(this,"◈   Конвертер валют\n     Демонстраційний модуль");currency.setEnabled(false);r.addView(currency,Ui.matchWrap());Ui.space(r,this,14);Button passwords=Ui.button(this,"▣   Паролі\n     Захищене локальне сховище");r.addView(passwords,Ui.matchWrap());passwords.setOnClickListener(v->startActivity(new Intent(this,UnlockActivity.class)));Ui.space(r,this,22);TextView foot=Ui.text(this,"Модуль №2 · Працює офлайн",13,false);foot.setTextColor(Ui.MUTED);r.addView(foot);setContentView(r);}
}
