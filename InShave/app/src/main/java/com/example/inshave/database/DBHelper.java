package com.example.inshave.database;


import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.example.inshave.entities.AppService;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    private Context context;
    private final static String   ServiceTable = "ServiceTable";
    private final static String   FavoriteServicesTable = "FavoriteServicesTable";



    public DBHelper(@Nullable Context context) {
        super(context, "inshave.db",null ,1);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase DB) {
        Log.i("DATABASE", "onCreate: ");
        DB.execSQL("Create Table "+ServiceTable+
                " (id INTEGER primary key AUTOINCREMENT , " +
                "title TEXT ," +
                "description TEXT," +
                "imageRes TEXT," +
                "price TEXT)");

                DB.execSQL("insert into "+ServiceTable+" values (null , 'test' , 'this is the first test', 'ic_service1' ,'15' )");
                DB.execSQL("insert into "+ServiceTable+" values (null , 'testyh' , 'this is the first test', 'ic_service2' ,'15' )");
                DB.execSQL("insert into "+ServiceTable+" values (null , 'testytoutttt' , 'this is the first test', 'ic_service3' ,'15' )");


        DB.execSQL("Create Table "+FavoriteServicesTable+
                " (id INTEGER  , " +
                "id_service INTEGER ," +
                "id_user INTEGER , " +
                " PRIMARY KEY (  id_service , id_user))");

    }

    @Override
    public void onUpgrade(SQLiteDatabase DB, int i, int i1) {
     }

     public List<AppService> getAllServices(){
         SQLiteDatabase DB = this.getWritableDatabase();
         List<AppService> services = new ArrayList<>();
         Cursor cursor =  DB.rawQuery ("select * from "+ServiceTable , null );
        if (cursor.getCount() == 0 ) {
            Toast.makeText(context, "no services available", Toast.LENGTH_SHORT).show();
        }else {

            while (cursor.moveToNext()){
                @SuppressLint("Range") AppService service = new AppService(
                        cursor.getInt(cursor.getColumnIndex("id")),
                        cursor.getString(cursor.getColumnIndex("title")),
                        cursor.getString(cursor.getColumnIndex("description")),
                        cursor.getString(cursor.getColumnIndex("imageRes")),
                        cursor.getString(cursor.getColumnIndex("price"))
                );
                Log.i("DATABASE", "getAllServices: "+services.size());
                services.add(service);
            }
        }
        cursor.close();
         return services;
     }

     @SuppressLint("Range")
     public AppService getServiceById(int id){
         SQLiteDatabase DB = this.getWritableDatabase();
         AppService service = null ;
         Cursor cursor = DB.rawQuery("SELECT * FROM " + ServiceTable + " WHERE id = ?", new String[]{String.valueOf(id)});
         if (cursor.getCount() == 0 ) {
             Toast.makeText(context, "no services available", Toast.LENGTH_SHORT).show();
         }else {
                cursor.moveToFirst();
                  service = new AppService(
                         cursor.getInt(cursor.getColumnIndex("id")),
                         cursor.getString(cursor.getColumnIndex("title")),
                         cursor.getString(cursor.getColumnIndex("description")),
                         cursor.getString(cursor.getColumnIndex("imageRes")),
                         cursor.getString(cursor.getColumnIndex("price"))
                 );

         }
         cursor.close();
         return service;
     }
public void  addToFav(int userId , int ServiceId){
        SQLiteDatabase DB =this.getWritableDatabase();
        DB.execSQL("insert  or ignore into "+FavoriteServicesTable+
                " values(null ," +
                ServiceId+","+userId+") ");
}
    public List<AppService> getUserFavorites(int userId){
        SQLiteDatabase DB = this.getWritableDatabase();
        List<AppService> services = new ArrayList<>();
        Cursor cursor =  DB.rawQuery ("select * from "+FavoriteServicesTable +" where id_user ="+userId  , null );
        if (cursor.getCount() == 0 ) {
            Toast.makeText(context, "no services available", Toast.LENGTH_SHORT).show();
        }else {

            while (cursor.moveToNext()){
                @SuppressLint("Range") int serviceId = cursor.getInt(cursor.getColumnIndex("id_service")) ;
                services.add(this.getServiceById(

                        serviceId
                ));
            }
        }
        cursor.close();
        return services;
    }

    public void removeFav(int id){
        SQLiteDatabase DB =this.getWritableDatabase();
        DB.execSQL("delete from "+FavoriteServicesTable+
                " where id =" + id);
    }
}
