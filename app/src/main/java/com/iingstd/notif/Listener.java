package com.iingstd.notif;
import android.app.Notification;import android.os.Bundle;import android.service.notification.*;import android.content.pm.PackageManager;
public class Listener extends NotificationListenerService {
 Store store;
 public void onCreate(){super.onCreate();store=new Store(this);}
 public void onNotificationPosted(StatusBarNotification s){if(s==null||s.getPackageName().equals(getPackageName()))return;Notification n=s.getNotification();if(n==null||(n.flags&Notification.FLAG_GROUP_SUMMARY)!=0||(n.flags&Notification.FLAG_ONGOING_EVENT)!=0||n.visibility==Notification.VISIBILITY_SECRET)return;Bundle e=n.extras;if(e==null)return;String t=str(e.getCharSequence(Notification.EXTRA_TITLE)),b=str(e.getCharSequence(Notification.EXTRA_BIG_TEXT));if(b.isEmpty())b=str(e.getCharSequence(Notification.EXTRA_TEXT));if(t.isEmpty()&&b.isEmpty())return;String p=s.getPackageName(),a=p;try{PackageManager pm=getPackageManager();a=pm.getApplicationLabel(pm.getApplicationInfo(p,0)).toString();}catch(Exception ignored){}store.add(p,a,t,b,s.getPostTime());}
 String str(CharSequence s){return s==null?"":s.toString();}
 public void onDestroy(){if(store!=null)store.close();super.onDestroy();}
}