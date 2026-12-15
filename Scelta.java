package it.marco.voceoho;
import android.app.*;
import android.appwidget.*;
import android.content.*;
import android.os.Bundle;
import android.widget.*;
import android.view.*;
import android.graphics.drawable.GradientDrawable;
public class Scelta extends Activity {
 static final String[] names={"ChatGPT Voice","Alexa","Gemini"};
 int dp(int n){return Math.round(n*getResources().getDisplayMetrics().density);}
 void label(LinearLayout l,String s,int size,int color){
 TextView v=new TextView(this);v.setText(s);v.setTextSize(size);v.setTextColor(color);v.setPadding(0,dp(8),0,dp(10));l.addView(v);}
 public void onCreate(Bundle b){super.onCreate(b);draw();}
 AppWidgetHost host;
 static ComponentName provider=new ComponentName("com.google.android.apps.bard","com.google.android.apps.bard.widget.RobinToolBarAppWidgetReceiver");
 void bindWidget(){
 SharedPreferences p=getSharedPreferences("voce",0);
 int id=host.allocateAppWidgetId();
 p.edit().putInt("pending",id).apply();
 Intent i=new Intent(AppWidgetManager.ACTION_APPWIDGET_BIND);
 i.putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID,id);
 i.putExtra(AppWidgetManager.EXTRA_APPWIDGET_PROVIDER,provider);
 startActivityForResult(i,71);
 }
 protected void onActivityResult(int request,int result,Intent data){
 super.onActivityResult(request,result,data);
 if(request!=71)return;
 SharedPreferences p=getSharedPreferences("voce",0);
 int id=p.getInt("pending",-1);
 if(result==RESULT_OK && id>0)p.edit().putInt("widget",id).apply();
 else if(id>0)host.deleteAppWidgetId(id);
 p.edit().remove("pending").apply();draw();
 }
 protected void onDestroy(){if(host!=null)host.stopListening();super.onDestroy();}
 void draw(){
 if(host==null){host=new AppWidgetHost(this,77);host.startListening();}
 SharedPreferences p=getSharedPreferences("voce",0);
 int sel=p.getInt("id",0);
 LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(dp(24),dp(40),dp(24),dp(28));l.setBackgroundColor(0xff101923);
 label(l,"OhO  /  SUNSHINE",14,0xff65e2ca);
 label(l,"Doppio clic",32,-1);
 label(l,"Scegli chi risponde dagli occhiali. La scelta resta salvata sul telefono.",17,0xffc1cfde);
 for(int i=0;i<3;i++){final int id=i;boolean on=i==sel;
 Button v=new Button(this);v.setAllCaps(false);v.setTextSize(18);v.setText((on?"\u2713   ":"")+names[i]);v.setTextColor(on?0xff101923:-1);
 GradientDrawable g=new GradientDrawable();g.setColor(on?0xff65e2ca:0xff253547);g.setCornerRadius(dp(18));v.setBackground(g);
 LinearLayout.LayoutParams a=new LinearLayout.LayoutParams(-1,dp(72));a.topMargin=dp(16);l.addView(v,a);
 v.setOnClickListener(x->{p.edit().putInt("id",id).apply();draw();});}
 label(l,"Attivo: "+names[sel],16,0xff65e2ca);
 if(sel==1){
 Switch sw=new Switch(this);sw.setText("Microfono Bluetooth per Alexa");sw.setTextColor(-1);sw.setTextSize(16);sw.setMinHeight(dp(56));sw.setChecked(p.getBoolean("sco",true));sw.setOnCheckedChangeListener((v,on)->p.edit().putBoolean("sco",on).apply());l.addView(sw);
 label(l,"Disattiva per tornare alla gestione audio di Alexa.",14,0xffc1cfde);
 }
 if(sel==2){
 Switch live=new Switch(this);live.setText("Usa Gemini Live");live.setTextColor(-1);live.setTextSize(16);live.setMinHeight(dp(52));live.setChecked(p.getBoolean("live",false));l.addView(live);
 Switch bt=new Switch(this);bt.setText("Collega prima il microfono Bluetooth");bt.setTextColor(-1);bt.setTextSize(15);bt.setMinHeight(dp(52));bt.setChecked(p.getBoolean("gemSco",true));bt.setVisibility(live.isChecked()?View.GONE:View.VISIBLE);l.addView(bt);
 live.setOnCheckedChangeListener((v,on)->{p.edit().putBoolean("live",on).apply();bt.setVisibility(on?View.GONE:View.VISIBLE);});
 bt.setOnCheckedChangeListener((v,on)->p.edit().putBoolean("gemSco",on).apply());
 
 int id=p.getInt("widget",-1);
 AppWidgetProviderInfo info=AppWidgetManager.getInstance(this).getAppWidgetInfo(id);
 if(info==null || !provider.equals(info.provider)){
 Button bind=new Button(this);bind.setText("Collega widget Gemini");bind.setOnClickListener(v->bindWidget());l.addView(bind);
 }else{
 AppWidgetHostView widget=host.createView(this,id,info);
 widget.updateAppWidgetSize(null,300,80,330,90);
 l.addView(widget,new LinearLayout.LayoutParams(-1,dp(100)));
 }}
 Switch wake=new Switch(this);wake.setText("Risveglia lo schermo se sbloccato");wake.setTextColor(-1);wake.setTextSize(15);wake.setMinHeight(dp(54));wake.setChecked(p.getBoolean("wake",true));wake.setOnCheckedChangeListener((v,on)->p.edit().putBoolean("wake",on).apply());l.addView(wake);
 ScrollView s=new ScrollView(this);s.setFillViewport(true);s.addView(l);setContentView(s);}
}




