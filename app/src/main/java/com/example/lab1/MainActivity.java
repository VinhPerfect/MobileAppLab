package com.example.lab1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtA, edtB;
    Button btnAdd, btnSub, btnMul, btnDiv;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtA = findViewById(R.id.edtA);
        edtB = findViewById(R.id.edtB);
        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul);
        btnDiv = findViewById(R.id.btnDiv);
        txtResult = findViewById(R.id.txtResult);

        btnAdd.setOnClickListener(v -> tinhToan("+"));
        btnSub.setOnClickListener(v -> tinhToan("-"));
        btnMul.setOnClickListener(v -> tinhToan("*"));
        btnDiv.setOnClickListener(v -> tinhToan("/"));
    }

    private void tinhToan(String phepToan) {
        if (edtA.getText().toString().isEmpty() ||
                edtB.getText().toString().isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đủ số", Toast.LENGTH_SHORT).show();
            return;
        }

        double a = Double.parseDouble(edtA.getText().toString());
        double b = Double.parseDouble(edtB.getText().toString());
        double result = 0;

        switch (phepToan) {
            case "+":
                result = a + b;
                break;
            case "-":
                result = a - b;
                break;
            case "*":
                result = a * b;
                break;
            case "/":
                if (b == 0) {
                    Toast.makeText(this, "Không thể chia cho 0", Toast.LENGTH_SHORT).show();
                    return;
                }
                result = a / b;
                break;
        }

        txtResult.setText("Kết quả: " + result);
    }
}
