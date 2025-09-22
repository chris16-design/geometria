package com.example.taller1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnGeometry, btnVectors, btnStrings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnGeometry = findViewById(R.id.btnGeometry);
        btnVectors = findViewById(R.id.btnVectors);
        btnStrings = findViewById(R.id.btnStrings);

        btnGeometry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, GeometryActivity.class));
            }
        });

        btnVectors.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, VectorsActivity.class));
            }
        });

        btnStrings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, StringsActivity.class));
            }
        });
    }
}