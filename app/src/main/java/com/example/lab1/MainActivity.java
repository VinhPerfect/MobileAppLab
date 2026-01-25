package com.example.lab1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;

public class MainActivity extends AppCompatActivity {

    ProgressBar progressBar;
    Button btnStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        progressBar = findViewById(R.id.progressBar);
        btnStart = findViewById(R.id.btnStart);

        btnStart.setOnClickListener(v -> startDownload());
    }

    private void startDownload() {
        progressBar.setProgress(0);

        new Thread(() -> {
            for (int i = 0; i <= 100; i++) {
                int progress = i;

                // Giả lập tải
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // Cập nhật UI
                runOnUiThread(() -> progressBar.setProgress(progress));
            }
        }).start();
    }

}
