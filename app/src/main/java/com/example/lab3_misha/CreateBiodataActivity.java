package com.example.lab3_misha;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CreateBiodataActivity extends AppCompatActivity {

    DataHelper dbHelper;
    EditText textId, textName, textDob, textGender, textAddress;
    Button btnSave;

    String no = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_biodata);

        dbHelper = new DataHelper(this);

        textId = findViewById(R.id.editTextId);
        textName = findViewById(R.id.editTextName);
        textDob = findViewById(R.id.editTextDob);
        textGender = findViewById(R.id.editTextGender);
        textAddress = findViewById(R.id.editTextAddress);
        btnSave = findViewById(R.id.buttonSave);

        // 👉 CHECK UPDATE MODE
        no = getIntent().getStringExtra("no");

        if (no != null) {
            SQLiteDatabase db = dbHelper.getReadableDatabase();
            Cursor cursor = db.rawQuery("SELECT * FROM biodata WHERE no='" + no + "'", null);

            if (cursor.moveToFirst()) {
                textId.setText(cursor.getString(0));
                textName.setText(cursor.getString(1));
                textDob.setText(cursor.getString(2));
                textGender.setText(cursor.getString(3));
                textAddress.setText(cursor.getString(4));
            }
            cursor.close();

            textId.setEnabled(false); // ID tak boleh ubah
            btnSave.setText("UPDATE");
        }

        btnSave.setOnClickListener(v -> {

            if (textId.getText().toString().isEmpty() ||
                    textName.getText().toString().isEmpty()) {

                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                SQLiteDatabase db = dbHelper.getWritableDatabase();

                if (no == null) {
                    db.execSQL("INSERT INTO biodata VALUES('" +
                            textId.getText().toString() + "','" +
                            textName.getText().toString() + "','" +
                            textDob.getText().toString() + "','" +
                            textGender.getText().toString() + "','" +
                            textAddress.getText().toString() + "')");

                    Toast.makeText(this, "Data Saved", Toast.LENGTH_SHORT).show();

                } else {
                    db.execSQL("UPDATE biodata SET " +
                            "name='" + textName.getText().toString() + "'," +
                            "dob='" + textDob.getText().toString() + "'," +
                            "gender='" + textGender.getText().toString() + "'," +
                            "address='" + textAddress.getText().toString() + "' " +
                            "WHERE no='" + no + "'");

                    Toast.makeText(this, "Data Updated", Toast.LENGTH_SHORT).show();
                }

                finish();

            } catch (Exception e) {
                Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}