package com.example.lab3_misha;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    DataHelper dbHelper;
    ListView listView;
    ArrayList<String> list;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DataHelper(this);
        listView = findViewById(R.id.listView1);

        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CreateBiodataActivity.class))
        );

        tampilData();

        // 👉 VIEW / UPDATE (click)
        listView.setOnItemClickListener((parent, view, position, id) -> {
            String data = list.get(position);
            String no = data.split(" - ")[0];

            Intent i = new Intent(MainActivity.this, ViewBiodataActivity.class);
            i.putExtra("no", no);
            startActivity(i);
        });

        // 👉 DELETE (long click)
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            SQLiteDatabase db = dbHelper.getWritableDatabase();

            String data = list.get(position);
            String no = data.split(" - ")[0];

            db.execSQL("DELETE FROM biodata WHERE no='" + no + "'");

            Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
            tampilData();

            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        tampilData();
    }

    private void tampilData() {
        try {
            SQLiteDatabase db = dbHelper.getReadableDatabase();
            Cursor cursor = db.rawQuery("SELECT * FROM biodata", null);

            list = new ArrayList<>();

            if (cursor.moveToFirst()) {
                do {
                    String no = cursor.getString(0);
                    String name = cursor.getString(1);

                    list.add(no + " - " + name);

                } while (cursor.moveToNext());
            }

            cursor.close();

            adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, list);
            listView.setAdapter(adapter);

        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}