package com.example.taller1;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;

public class VectorsActivity extends AppCompatActivity {
    EditText etVector;
    Button btnSort, btnAverage, btnMinMax, btnReverse;
    TextView tvVectorResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vectors);

        etVector = findViewById(R.id.etVector);
        btnSort = findViewById(R.id.btnSort);
        btnAverage = findViewById(R.id.btnAverage);
        btnMinMax = findViewById(R.id.btnMinMax);
        btnReverse = findViewById(R.id.btnReverse);
        tvVectorResult = findViewById(R.id.tvVectorResult);

        btnSort.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ArrayList<Integer> list = parseNumbers();
                if (list == null) return;
                Collections.sort(list);
                tvVectorResult.setText("Vector ordenado: " + list.toString());
            }
        });

        btnAverage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ArrayList<Integer> list = parseNumbers();
                if (list == null) return;
                double sum = 0;
                for (int n : list) sum += n;
                double avg = list.size() > 0 ? sum / list.size() : 0;
                tvVectorResult.setText(String.format("Promedio: %.4f", avg));
            }
        });

        btnMinMax.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ArrayList<Integer> list = parseNumbers();
                if (list == null) return;
                int min = Collections.min(list);
                int max = Collections.max(list);
                tvVectorResult.setText("Mayor: " + max + "  Menor: " + min);
            }
        });

        btnReverse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ArrayList<Integer> list = parseNumbers();
                if (list == null) return;
                Collections.reverse(list);
                tvVectorResult.setText("Vector invertido: " + list.toString());
            }
        });
    }

    private ArrayList<Integer> parseNumbers() {
        String input = etVector.getText().toString().trim();
        if (TextUtils.isEmpty(input)) {
            tvVectorResult.setText("Ingrese números separados por comas");
            return null;
        }
        String[] parts = input.split(",");
        ArrayList<Integer> list = new ArrayList<>();
        try {
            for (String p : parts) {
                String t = p.trim();
                if (t.length() == 0) continue;
                list.add(Integer.parseInt(t));
            }
        } catch (NumberFormatException e) {
            tvVectorResult.setText("Entrada inválida. Asegúrese de usar enteros separados por comas");
            return null;
        }
        if (list.size() == 0) {
            tvVectorResult.setText("No se detectaron números válidos");
            return null;
        }
        return list;
    }
}