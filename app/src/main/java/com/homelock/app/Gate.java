package com.homelock.app;
import android.os.*;import android.content.*;import android.widget.*;import android.view.*;import androidx.fragment.app.FragmentActivity;
public class Gate extends FragmentActivity {
 String pkg; boolean passed=false;
 public void onCreate(Bundle b){super.onCreate(b);getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);pkg=getIntent().getStringExtra("pkg");if(pkg==null){finish();return;}LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setGravity(Gravity.CENTER);l.setPadding(40,40,40,40);ImageView logo=new ImageView(this);logo.setImageResource(com.homelock.app.R.drawable.logo);l.addView(logo,new LinearLayout.LayoutParams(220,220));TextView t=new TextView(this);t.setText("Protected by HomeLock");t.setTextSize(24);l.addView(t);Button btn=new Button(this);btn.setText("Unlock");l.addView(btn);btn.setOnClickListener(v->verify());setContentView(l);if(b==null)l.post(()->verify());}
 void verify(){Auth.ask(this,getSharedPreferences("lock",0).getInt("mode",1),()->{int d=getSharedPreferences("lock",0).getInt("delay",-1);Guard.grants.put(pkg,d<=0?Long.MAX_VALUE:SystemClock.elapsedRealtime()+d*1000L);passed=true;Guard.pending="";finish();},()->{});}
 @Override public void onBackPressed(){Guard.pending="";startActivity(new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME).setFlags(Intent.FLAG_ACTIVITY_NEW_TASK));finish();}
}
