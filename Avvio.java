package it.marco.voceoho;
import android.app.*;
import android.content.*;
import android.os.Bundle;
import android.net.Uri;
public class Avvio extends Activity {
 private android.appwidget.AppWidgetHost host;
 private android.appwidget.AppWidgetHostView widget;
 private int attempts;
 private boolean done;
 private static int routeSequence;
 private static android.media.AudioManager requested;
 private static void releaseRoute(){
 ++routeSequence;
 if(requested!=null){requested.clearCommunicationDevice();requested=null;
 android.util.Log.i("VoceOhO","SCO released");}
 }
 private static void monitor(android.os.Handler h,int token,int elapsed,int quiet,boolean heard,int source){
 if(token!=routeSequence || requested==null)return;
 boolean mic=false;
 for(android.media.AudioRecordingConfiguration c:requested.getActiveRecordingConfigurations()){
 if(c.getClientAudioSource()==source)mic=true;
 }
 if(elapsed>=15000 || (heard && quiet>=250 && !mic)){releaseRoute();return;}
 if(mic && !heard)android.util.Log.i("VoceOhO","MIC active");
 boolean next=heard||mic;
 int silence=mic?0:quiet+100;
 h.postDelayed(()->monitor(h,token,elapsed+100,silence,next,source),100);
 }
 private void awaitRoute(android.os.Handler h,int token,Intent i,int elapsed){
 if(token!=routeSequence || requested==null)return;
 if(isFinishing() || isDestroyed()){releaseRoute();return;}
 android.media.AudioDeviceInfo d=requested.getCommunicationDevice();
 if((d!=null && d.getType()==android.media.AudioDeviceInfo.TYPE_BLUETOOTH_SCO && elapsed>=300)||elapsed>=1300){
 android.util.Log.i("VoceOhO","Alexa delay="+elapsed);
 launch(i);monitor(h,token,0,0,false,android.media.MediaRecorder.AudioSource.MIC);return;}
 h.postDelayed(()->awaitRoute(h,token,i,elapsed+100),100);
 }
 private void routeAlexa(Intent i){
 android.media.AudioManager audio=getSystemService(android.media.AudioManager.class);
 int token=++routeSequence;
 android.os.Handler h=new android.os.Handler(getMainLooper());
 for(android.media.AudioDeviceInfo d:audio.getAvailableCommunicationDevices()){
 if(d.getType()!=android.media.AudioDeviceInfo.TYPE_BLUETOOTH_SCO)continue;
 if(audio.setCommunicationDevice(d)){
 android.util.Log.i("VoceOhO","SCO requested");
 requested=audio;
 awaitRoute(h,token,i,0);
 return;
 }
 }
 launch(i);
 }
 private void launch(Intent i){
 try{startActivity(i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));}
 catch(ActivityNotFoundException|SecurityException e){android.widget.Toast.makeText(this,"Avvio non disponibile",1).show();}
 finish();
 }
 private boolean live;
 private void prepareGemini(int elapsed,int token){
 if(token!=routeSequence || requested==null)return;
 if(isFinishing() || isDestroyed()){releaseRoute();return;}
 android.media.AudioDeviceInfo d=requested.getCommunicationDevice();
 if((d!=null && d.getType()==android.media.AudioDeviceInfo.TYPE_BLUETOOTH_SCO && elapsed>=400)||elapsed>=1500){
 android.util.Log.i("VoceOhO","Gemini delay="+elapsed);
 clickGemini();
 monitor(new android.os.Handler(getMainLooper()),token,0,0,false,android.media.MediaRecorder.AudioSource.VOICE_RECOGNITION);
 return;}
 widget.postDelayed(()->prepareGemini(elapsed+100,token),100);
 }
 private void clickGemini(){
 android.view.View target=talk(widget);
 boolean ok=target!=null && hasWindowFocus() && target.isShown() && target.performClick();
 android.util.Log.i("VoceOhO","Gemini widget="+ok+" live="+live);
 if(!ok && requested!=null)releaseRoute();
 finish();
 }
 private android.view.View talk(android.view.View v){
 String label=String.valueOf(v.getContentDescription());
 if(live?("Parla con Gemini Live".equals(label)||"Talk to Gemini Live".equals(label)):("Apri microfono con Gemini".equals(label)||"Open mic with Gemini".equals(label))){
 android.view.View target=v;
 while(target!=widget && target.isEnabled()){
 if(target.isClickable())return target;
 if(!(target.getParent() instanceof android.view.View))break;
 target=(android.view.View)target.getParent();
 }
 }
 if(v instanceof android.view.ViewGroup){
 android.view.ViewGroup g=(android.view.ViewGroup)v;
 for(int k=0;k<g.getChildCount();k++){
 android.view.View r=talk(g.getChildAt(k));if(r!=null)return r;
 }}
 return null;
 }
 private void goLive(){
 if(done || isFinishing() || isDestroyed())return;
 android.view.View button=talk(widget);
 if(hasWindowFocus() && button!=null && button.isShown()){
 done=true;
 if(!live && android.os.Build.VERSION.SDK_INT>=31 && getSharedPreferences("voce",0).getBoolean("gemSco",true)){
 android.media.AudioManager audio=getSystemService(android.media.AudioManager.class);
 for(android.media.AudioDeviceInfo d:audio.getAvailableCommunicationDevices()){
 if(d.getType()==android.media.AudioDeviceInfo.TYPE_BLUETOOTH_SCO && audio.setCommunicationDevice(d)){
 requested=audio;prepareGemini(0,++routeSequence);return;
 }}
 }
 clickGemini();return;}
 if(++attempts<30)widget.postDelayed(this::goLive,100);
 else{android.widget.Toast.makeText(this,"Controlla il widget Gemini in ioVM - SwitchAI",1).show();finish();}
 }
 private void geminiLive(){
 int id=getSharedPreferences("voce",0).getInt("widget",-1);
 android.appwidget.AppWidgetProviderInfo info=android.appwidget.AppWidgetManager.getInstance(this).getAppWidgetInfo(id);
 if(info==null || !Scelta.provider.equals(info.provider)){
 startActivity(new Intent(this,Scelta.class));finish();return;}
 host=new android.appwidget.AppWidgetHost(this,77);
 host.startListening();
 widget=host.createView(this,id,info);
 android.widget.FrameLayout layout=new android.widget.FrameLayout(this);
 layout.setBackgroundColor(0xff101923);
 int dp=(int)getResources().getDisplayMetrics().density;
 layout.addView(widget,new android.widget.FrameLayout.LayoutParams(-1,100*dp,android.view.Gravity.CENTER));
 setContentView(layout);
 widget.post(this::goLive);
 }
 protected void onDestroy(){if(host!=null)host.stopListening();super.onDestroy();} public void onCreate(Bundle b){super.onCreate(b);
 if(b==null && Intent.ACTION_VOICE_COMMAND.equals(getIntent().getAction())){
 KeyguardManager key=getSystemService(KeyguardManager.class);
 if((!getSystemService(android.os.PowerManager.class).isInteractive() || key.isKeyguardLocked())
 && getSharedPreferences("voce",0).getBoolean("wake",true)){
 if(key.isDeviceLocked()){finish();return;}
 android.widget.TextView notice=new android.widget.TextView(this);
 notice.setBackgroundColor(0xff101923);
 notice.setGravity(android.view.Gravity.CENTER);
 notice.setTextColor(0xff65e2ca);
 notice.setTextSize(21);
 notice.setText(getApplicationInfo().loadLabel(getPackageManager()));
 setContentView(notice);
 setShowWhenLocked(true);
 setTurnScreenOn(true);
 waitDisplay(0);
 return;
 }
 dispatchChoice();return;
 }finish();}
 private void waitDisplay(int attempt){
 if(isFinishing() || isDestroyed())return;
 if(getSystemService(KeyguardManager.class).isDeviceLocked() || attempt>=35){finish();return;}
 android.view.View v=getWindow().getDecorView();
 if((hasWindowFocus() || (attempt>=6 && v.isShown() && getSharedPreferences("voce",0).getInt("id",0)!=1)) && v.getDisplay()!=null && v.getDisplay().getState()==android.view.Display.STATE_ON && getSystemService(android.os.PowerManager.class).isInteractive()){
 KeyguardManager key=getSystemService(KeyguardManager.class);
 if(key.isKeyguardLocked() && getSharedPreferences("voce",0).getInt("id",0)!=1){
 if(key.isDeviceLocked()){finish();return;}
 android.util.Log.i("VoceOhO","Requesting keyguard dismissal for unlocked user");
 key.requestDismissKeyguard(this,new KeyguardManager.KeyguardDismissCallback(){
 @Override public void onDismissSucceeded(){waitForHome(0);}
 @Override public void onDismissCancelled(){finish();}
 @Override public void onDismissError(){android.util.Log.i("VoceOhO","Request refused");finish();}
 });
 return;
 }
 android.util.Log.i("VoceOhO","Display on, unlocked");
 dispatchChoice();return;
 }
 v.postDelayed(()->waitDisplay(attempt+1),80);
 }
 private void waitForHome(int n){
 if(isFinishing() || isDestroyed())return;
 KeyguardManager key=getSystemService(KeyguardManager.class);
 if(key.isDeviceLocked() || n>=30 || !getSystemService(android.os.PowerManager.class).isInteractive()){finish();return;}
 if(key.isKeyguardLocked() || (!hasWindowFocus() && n<6)){
 getWindow().getDecorView().postDelayed(()->waitForHome(n+1),80);return;
 }
 android.util.Log.i("VoceOhO","Keyguard dismissed by Android");
 dispatchChoice();
 }
 private void dispatchChoice(){
 int id=getSharedPreferences("voce",0).getInt("id",0);
 if(android.os.Build.VERSION.SDK_INT>=31)releaseRoute();
 if(id==2){live=getSharedPreferences("voce",0).getBoolean("live",false);geminiLive();return;}
 Intent i=id==0?new Intent(Intent.ACTION_VIEW,Uri.parse("https://chatgpt.com/voice")).addCategory(Intent.CATEGORY_BROWSABLE).setPackage("com.openai.chatgpt"):
 new Intent(Intent.ACTION_VOICE_COMMAND).setPackage("com.amazon.dee.app");
 if(id==1 && android.os.Build.VERSION.SDK_INT>=31 && getSharedPreferences("voce",0).getBoolean("sco",true)){routeAlexa(i);return;}
 launch(i);}
}





