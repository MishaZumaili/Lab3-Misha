package com.example.lab3_misha;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ViewBiodataActivity extends AppCompatActivity {

    DataHelper dbHelper;
    TextView tvId, tvName, tvDob, tvGender, tvAddress;
    Button btnUpdate, btnDelete;

    String no;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_biodata);

        dbHelper = new DataHelper(this);

        tvId = findViewById(R.id.tvId);
        tvName = findViewById(R.id.tvName);
        tvDob = findViewById(R.id.tvDob);
        tvGender = findViewById(R.id.tvGender);
        tvAddress = findViewById(R.id.tvAddress);

        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        no = getIntent().getStringExtra("no");

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM biodata WHERE no='" + no + "'", null);

        if (cursor.moveToFirst()) {
            tvId.setText(cursor.getString(0));
            tvName.setText(cursor.getString(1));
            tvDob.setText(cursor.getString(2));
            tvGender.setText(cursor.getString(3));
            tvAddress.setText(cursor.getString(4));
        }
        cursor.close();

        // 👉 UPDATE
        btnUpdate.setOnClickListener(v -> {
            Intent i = new Intent(ViewBiodataActivity.this, CreateBiodataActivity.class);
            i.putExtra("no", no);
            startActivity(i);
            finish();
        });

        // 👉 DELETE
        btnDelete.setOnClickListener(v -> {
            SQLiteDatabase db1 = dbHelper.getWritableDatabase();
            db1.execSQL("DELETE FROM biodata WHERE no='" + no + "'");

            Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}