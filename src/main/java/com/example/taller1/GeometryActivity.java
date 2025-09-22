package com.example.taller1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class GeometryActivity extends AppCompatActivity {
    EditText etX1, etY1, etX2, etY2;
    Button btnSlope, btnMidpoint, btnQuadrants, btnDistanceOrigin;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_geometry);

        etX1 = findViewById(R.id.etX1);
        etY1 = findViewById(R.id.etY1);
        etX2 = findViewById(R.id.etX2);
        etY2 = findViewById(R.id.etY2);
        btnSlope = findViewById(R.id.btnSlope);
        btnMidpoint = findViewById(R.id.btnMidpoint);
        btnQuadrants = findViewById(R.id.btnQuadrants);
        btnDistanceOrigin = findViewById(R.id.btnDistanceOrigin);
        tvResult = findViewById(R.id.tvResult);

        btnSlope.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!readPoints()) return;
                double x1 = Double.parseDouble(etX1.getText().toString());
                double y1 = Double.parseDouble(etY1.getText().toString());
                double x2 = Double.parseDouble(etX2.getText().toString());
                double y2 = Double.parseDouble(etY2.getText().toString());
                if (x1 == x2) {
                    tvResult.setText("Pendiente: indefinida (recta vertical)");
                } else {
                    double m = (y2 - y1) / (x2 - x1);
                    tvResult.setText("Pendiente: " + m);
                }
            }
        });

        btnMidpoint.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!readPoints()) return;
                double x1 = Double.parseDouble(etX1.getText().toString());
                double y1 = Double.parseDouble(etY1.getText().toString());
                double x2 = Double.parseDouble(etX2.getText().toString());
                double y2 = Double.parseDouble(etY2.getText().toString());
                double mx = (x1 + x2) / 2.0;
                double my = (y1 + y2) / 2.0;
                tvResult.setText("Punto medio: (" + mx + ", " + my + ")");
            }
        });

        btnQuadrants.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!readPoints()) return;
                int q1 = quadrant(parseDouble(etX1), parseDouble(etY1));
                int q2 = quadrant(parseDouble(etX2), parseDouble(etY2));
                String s1 = quadrantText(q1);
                String s2 = quadrantText(q2);
                tvResult.setText("Punto 1: " + s1 + "\nPunto 2: " + s2);
            }
        });

        btnDistanceOrigin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!readPoints()) return;
                double d1 = Math.hypot(parseDouble(etX1), parseDouble(etY1));
                double d2 = Math.hypot(parseDouble(etX2), parseDouble(etY2));
                tvResult.setText(String.format("Distancia punto 1 al origen: %.4f\nDistancia punto 2 al origen: %.4f", d1, d2));
            }
        });
    }

    private boolean readPoints() {
        if (etX1.getText().toString().isEmpty() || etY1.getText().toString().isEmpty()
                || etX2.getText().toString().isEmpty() || etY2.getText().toString().isEmpty()) {
            tvResult.setText("Complete los cuatro valores numéricos");
            return false;
        }
        return true;
    }

    private double parseDouble(EditText et) {
        try {
            return Double.parseDouble(et.getText().toString());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private int quadrant(double x, double y) {
        if (x == 0 && y == 0) return 0;
        if (x == 0) return 5; // sobre eje Y
        if (y == 0) return 6; // sobre eje X
        if (x > 0 && y > 0) return 1;
        if (x < 0 && y > 0) return 2;
        if (x < 0 && y < 0) return 3;
        return 4;
    }

    private String quadrantText(int q) {
        switch (q) {
            case 0: return "Origen";
            case 1: return "Cuadrante 1";
            case 2: return "Cuadrante 2";
            case 3: return "Cuadrante 3";
            case 4: return "Cuadrante 4";
            case 5: return "Sobre eje Y";
            case 6: return "Sobre eje X";
            default: return "Desconocido";
        }
    }
}