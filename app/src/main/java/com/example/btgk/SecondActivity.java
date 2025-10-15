package com.example.btgk;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    private TextView hoten2224,tuoi_2224,lop_2224;
    private Button button_2224;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        hoten2224 = findViewById(R.id.hoten2224);
        tuoi_2224 = findViewById(R.id.tuoi_2224);
        lop_2224 = findViewById(R.id.lop_2224);
        button_2224 = findViewById(R.id.button_2224);

        Intent intent = getIntent();
        String hoten = intent.getStringExtra("hoten");
        String tuoi = intent.getStringExtra("tuoi");
        String lop = intent.getStringExtra("lop");

        hoten2224.setText("Họ và tên: " + hoten);
        lop_2224.setText("Lớp: " + lop);
        tuoi_2224.setText("Tuổi: " + tuoi);


    }
}