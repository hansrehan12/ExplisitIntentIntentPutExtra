package com.example.explisitintentintentputextra;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_TEXT = "com.example.myapplication.EXTRA_TEXT";
    public static final String EXTRA_NUMBER = "com.example.myapplication.EXTRA_NUMBER";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button button = (Button) findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity2();
            }
        });
    }

    public void openActivity2() {
        EditText editText1 = (EditText) findViewById(R.id.edittext1);

        // --- Bagian di bawah ini dilengkapi secara logis karena gambar terpotong ---
        EditText editText2 = (EditText) findViewById(R.id.edittext2);

        String text = editText1.getText().toString();
        // Mengonversi nilai input teks menjadi angka bulat (integer)
        long number = Long.parseLong(editText2.getText().toString());

        Intent intent = new Intent(this, Activity2.class);
        intent.putExtra(EXTRA_TEXT, text);
        intent.putExtra(EXTRA_NUMBER, number);
        startActivity(intent);
    }
}