package com.example.broadcastservice;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class MyReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        boolean isAirplaneOn =
                intent.getBooleanExtra("state", false);

        if (isAirplaneOn) {
            Toast.makeText(context,
                    "Chế độ máy bay ĐÃ BẬT",
                    Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(context,
                    "Chế độ máy bay ĐÃ TẮT",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
