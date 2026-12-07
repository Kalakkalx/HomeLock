package com.homelock.app;
import android.accessibilityservice.AccessibilityService;import android.view.accessibility.AccessibilityEvent;import android.content.*;import android.os.SystemClock;import java.util.*;
public class Guard extends AccessibilityService {
 static final Map<String,Long> grants=new HashMap<>(); static String pending="",last=""; static long requested; BroadcastReceiver screen=new BroadcastReceiver(){public void onReceive(Context c,Intent i){grants.clear();pending="";last="";}};
 public void onServiceConnected(){registerReceiver(screen,new IntentFilter(Intent.ACTION_SCREEN_OFF));}
 public void onDestroy(){try{unregisterReceiver(screen);}catch(Exception e){}grants.clear();super.onDestroy();}
 public void onInterrupt(){}
 public void onAccessibilityEvent(AccessibilityEvent e){if(e.getPackageName()==null)return;String pkg=e.getPackageName().toString();if(pkg.equals(getPackageName())||pkg.equals("com.android.systemui"))return; android.content.SharedPreferences p=getSharedPreferences("lock",0);int delay=p.getInt("delay",-1);if(!pkg.equals(last)&&delay==0)grants.remove(last);last=pkg;if(!p.getBoolean("enabled",true)||!p.getStringSet("apps",Collections.emptySet()).contains(pkg))return;long now=SystemClock.elapsedRealtime();if(grants.getOrDefault(pkg,0L)>now)return;if(pkg.equals(pending)&&now-requested<1500)return;pending=pkg;requested=now;Intent i=new Intent(this,Gate.class).putExtra("pkg",pkg).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TOP);startActivity(i);}
}
