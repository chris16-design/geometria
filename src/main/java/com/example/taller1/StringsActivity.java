package com.example.taller1;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class StringsActivity extends AppCompatActivity {
    EditText etString;
    Button btnToggleCase, btnCount, btnRemoveVowels, btnWordCount;
    TextView tvStringResult;
    boolean lastUpper = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_strings);

        etString = findViewById(R.id.etString);
        btnToggleCase = findViewById(R.id.btnToggleCase);
        btnCount = findViewById(R.id.btnCount);
        btnRemoveVowels = findViewById(R.id.btnRemoveVowels);
        btnWordCount = findViewById(R.id.btnWordCount);
        tvStringResult = findViewById(R.id.tvStringResult);

        btnToggleCase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String s = etString.getText().toString();
                if (s.isEmpty()) {
                    tvStringResult.setText("Ingrese una cadena");
                    return;
                }
                // Alterna entre mayúsculas y minúsculas cada vez que se pulsa
                if (!lastUpper) {
                    etString.setText(s.toUpperCase(Locale.getDefault()));
                    lastUpper = true;
                    tvStringResult.setText("Convertido a MAYÚSCULAS");
                } else {
                    etString.setText(s.toLowerCase(Locale.getDefault()));
                    lastUpper = false;
                    tvStringResult.setText("Convertido a minúsculas");
                }
            }
        });

        btnCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String s = etString.getText().toString();
                if (s.isEmpty()) {
                    tvStringResult.setText("Ingrese una cadena");
                    return;
                }
                int vowels = 0;
                int consonants = 0;
                String lower = s.toLowerCase(Locale.getDefault());
                for (int i = 0; i < lower.length(); i++) {
                    char c = lower.charAt(i);
                    if (c >= 'a' && c <= 'z') {
                        if ("aeiouáéíóúü".indexOf(c) >= 0) vowels++;
                        else consonants++;
                    }
                }
                tvStringResult.setText("Vocales: " + vowels + "  Consonantes: " + consonants);
            }
        });

        btnRemoveVowels.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String s = etString.getText().toString();
                if (s.isEmpty()) {
                    tvStringResult.setText("Ingrese una cadena");
                    return;
                }
                String result = s.replaceAll("(?i)[aeiouáéíóúü]", "");
                tvStringResult.setText(result);
            }
        });

        btnWordCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String s = etString.getText().toString().trim();
                if (s.isEmpty()) {
                    tvStringResult.setText("Número de palabras: 0");
                    return;
                }
                // Divide por espacios en blanco múltiples
                String[] words = s.split("\\s+");
                int count = 0;
                for (String w : words) {
                    if (!TextUtils.isEmpty(w)) count++;
                }
                tvStringResult.setText("Número de palabras: " + count);
            }
        });
    }
}