package com.example.petkommobilapp.LOCALDATABASE;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

public class DbConnection {
    private static Database db;
    private static SQLiteDatabase helper;
    private Context context;


    public DbConnection(Context context) {
        this.context = context;
    }

    public SQLiteDatabase baglantiyiAc() throws SQLException {

        db = new Database(context);

        helper = db.getWritableDatabase();

        return helper;

    }

    public SQLiteDatabase baglantiyiAcRead() throws SQLException {

        db = new Database(context);

        helper = db.getReadableDatabase();

        return helper;

    }
}
