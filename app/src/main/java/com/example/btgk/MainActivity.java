package com.example.btgk;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText edtHoten2224,edttuoi2224,edtlop2224;
    private Button button_2224;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        edtHoten2224 = findViewById(R.id.edthoten2224);
        edttuoi2224 = findViewById(R.id.edttuoi2224);
        edtlop2224 = findViewById(R.id.edtlop2224);

        button_2224.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String hoten = edtHoten2224.getText().toString();
                String tuoi = edttuoi2224.getText().toString();
                String lop = edtlop2224.getText().toString();

                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("hoten", hoten);
                intent.putExtra("tuoi", tuoi);
                intent.putExtra("lop", lop);
                startActivity(intent);

            }
        });
    }
}