package com.iingstd.notif;
import android.app.Notification;import android.os.Bundle;import android.service.notification.*;import android.content.pm.PackageManager;import android.os.Build;import android.os.Parcelable;
public class Listener extends NotificationListenerService {
 Store store;
 public void onCreate(){super.onCreate();store=new Store(this);}
 public void onNotificationPosted(StatusBarNotification s){if(s==null||s.getPackageName().equals(getPackageName()))return;Notification n=s.getNotification();if(n==null||(n.flags&Notification.FLAG_GROUP_SUMMARY)!=0||(n.flags&Notification.FLAG_ONGOING_EVENT)!=0||n.visibility==Notification.VISIBILITY_SECRET)return;Bundle e=n.extras;if(e==null)return;String t=str(e.getCharSequence(Notification.EXTRA_TITLE)),b=str(e.getCharSequence(Notification.EXTRA_BIG_TEXT));if(b.isEmpty())b=str(e.getCharSequence(Notification.EXTRA_TEXT));String p=s.getPackageName(),a=p.equals("com.whatsapp")?"WhatsApp":p.equals("com.whatsapp.w4b")?"WhatsApp Business":p;try{PackageManager pm=getPackageManager();a=pm.getApplicationLabel(pm.getApplicationInfo(p,0)).toString();}catch(Exception ignored){}
 if(Build.VERSION.SDK_INT>=24){try{Parcelable[] raw=e.getParcelableArray(Notification.EXTRA_MESSAGES);if(raw!=null&&raw.length>0){java.util.List<Notification.MessagingStyle.Message> messages=Notification.MessagingStyle.Message.getMessagesFromBundleArray(raw);if(!messages.isEmpty()){Notification.MessagingStyle.Message m=messages.get(messages.size()-1);String body=str(m.getText());String sender="";if(Build.VERSION.SDK_INT>=28&&m.getSenderPerson()!=null)sender=str(m.getSenderPerson().getName());else sender=str(m.getSender());if(!body.isEmpty()){b=body;if(!sender.isEmpty())t=sender;}}}}catch(Exception ignored){}}
 if(b.isEmpty()){CharSequence[] lines=e.getCharSequenceArray(Notification.EXTRA_TEXT_LINES);if(lines!=null&&lines.length>0)b=android.text.TextUtils.join("\n",lines);}
 if(t.isEmpty()&&b.isEmpty())return;store.add(p,a,t,b,s.getPostTime());}
 String str(CharSequence s){return s==null?"":s.toString();}
 public void onDestroy(){if(store!=null)store.close();super.onDestroy();}
}