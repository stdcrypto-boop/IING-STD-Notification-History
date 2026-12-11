package com.iingstd.notif;
import android.content.*;import android.database.sqlite.*;import android.database.Cursor;
class Store extends SQLiteOpenHelper {
 Store(Context c){super(c,"history.db",null,1);}
 public void onCreate(SQLiteDatabase d){d.execSQL("CREATE TABLE history(id INTEGER PRIMARY KEY, pkg TEXT, app TEXT, title TEXT, body TEXT, time INTEGER)");}
 public void onUpgrade(SQLiteDatabase d,int a,int b){}
 void add(String p,String a,String t,String b,long time){SQLiteDatabase d=getWritableDatabase();ContentValues v=new ContentValues();v.put("pkg",p);v.put("app",a);v.put("title",t);v.put("body",b);v.put("time",time);d.insert("history",null,v);d.execSQL("DELETE FROM history WHERE id NOT IN (SELECT id FROM history ORDER BY id DESC LIMIT 5000)");}
 Cursor query(String q,String app){String s="%"+q+"%";return getReadableDatabase().rawQuery("SELECT * FROM history WHERE (title LIKE ? OR body LIKE ? OR app LIKE ?) AND (?='' OR pkg=?) ORDER BY id DESC LIMIT 300",new String[]{s,s,s,app,app});}
 Cursor apps(){return getReadableDatabase().rawQuery("SELECT pkg,MAX(app) FROM history GROUP BY pkg ORDER BY MAX(app)",null);}
 void clear(){getWritableDatabase().delete("history",null,null);}
}