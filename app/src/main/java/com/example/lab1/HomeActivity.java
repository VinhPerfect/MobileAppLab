package com.example.lab1;

import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

public class HomeActivity extends AppCompatActivity {

    TextView txtWelcome;
    Button btnLogout, btnNotify;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        txtWelcome = findViewById(R.id.txtWelcome);
        btnLogout = findViewById(R.id.btnLogout);
        btnNotify = findViewById(R.id.btnNotify);

        // Nhận username từ Login
        String username = getIntent().getStringExtra("USERNAME");
        txtWelcome.setText("Xin chào, " + username);

        // Xử lý đăng xuất
        btnLogout.setOnClickListener(v -> showLogoutDialog());

        // Xử lý thông báo
        btnNotify.setOnClickListener(v -> showNotification());
    }

    private void showLogoutDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Xác nhận");
        builder.setMessage("Bạn có chắc muốn thoát?");
        builder.setPositiveButton("Có", (dialog, which) -> {
            Toast.makeText(this, "Đã đăng xuất", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
            startActivity(intent);
            finish(); // đóng HomeActivity
        });
        builder.setNegativeButton("Không", null);
        builder.show();
    }

    private void showNotification() {
        String channelId = "notify_channel";
        String channelName = "Thông báo ứng dụng";

        NotificationManager notificationManager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

        // Android 8+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    channelId,
                    channelName,
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            notificationManager.createNotificationChannel(channel);
        }

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(this, channelId)
                        .setSmallIcon(android.R.drawable.ic_dialog_info)
                        .setContentTitle("Thông báo")
                        .setContentText("Đây là thông báo từ ứng dụng")
                        .setAutoCancel(true);

        notificationManager.notify(1, builder.build());
    }
}
